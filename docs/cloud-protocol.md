# 云端协议与加密

本文记录 `BydGeekApi` / `BydCloudCrypto` / `Wbsk` 三个模块的实现细节，对应代码见 `src/com/byd/lite/data/cloud/`。标注「待实测」的条目尚未在真实车辆上验证。

## 端点

Base URL 默认 `https://dilinksuperappserver-cn.byd.auto`，全部 `POST`，路径固定：

| 路径 | 方法 | 用途 |
| --- | --- | --- |
| `/app/auth/login` | `login()` | 账号密码登录，返回 `userId`/`superId`/`signToken`/`encryToken` |
| `/app/auth/getAllListByUserId` | `vehicleList()` | 拉取账号下的车辆列表（`diLinkAutoInfoList`） |
| `/control/rc/getStatusNow` | `getStatus()` | 立即读取车辆状态 |
| `/control/rc/remoteControl` | `control()` | 下发控制命令 |
| `/vehicleInfo/gps/locationRequestService` | `getGps()` | 定位 |
| `/vehicleInfo/vehicle/vehicleRealTimeRequest`（+ `.../vehicleRealTimeResult`） | `getRealtime()` | 实时数据（该方法反编译不完整，路径取自 smali 常量） |

## 请求头

```
content-type: application/json; charset=UTF-8
user-agent: okhttp/4.12.0
version: <innerVersion>        # 默认 502
platform: ANDROID
BrandFlag: <品牌标识>
accept-encoding: identity
cookie: k=v; k=v              # 服务端 Set-Cookie 自动回填
```

`BrandFlag` 由 `targetBrand` 映射：`1 dynasty`、`2 sea`、`3 denza`、`4 yangwang`、`5 fangchengbao`，其他值一律 `dynasty`。

## 传输信封（两层）

### 1. 外层：`Wbsk` 白盒信封

```java
Wbsk.encryptEnvelope(plainJson)   // 请求体 → 字符串
Wbsk.decryptEnvelope(responseStr) // 响应 response 字段 → 明文 JSON
```

实现要点（`Wbsk.kt` + `WbskTables.kt`）：

- 表驱动白盒 AES：`ENC_SBOX` / `ENC_TE0..TE3` / `ENC_INIT_XOR` / `ENC_ROUND_XOR` / `ENC_FINAL_XOR` 及对应解密表，全部以 Base64 长字符串硬编码在 `WbskTables` 中，运行时解码成 int 表（`E`、`L`、`Z`、`be`、`de`、`ee`、`ge`、`he`、`ie`、`me`、`ne`、`se`、`te`、`ve`、`we`、`kRound`、`xRound`、`beInit`）。
- 双层信封 `envelopeEncrypt(plain, innerKey, innerIv, outerKey, outerIv)`：
  1. `dollarEncode(plain)` → `pad` → 内层 CBC 加密 → `jEncode` → Base64
  2. 把上一步的 Base64 文本与 `jEncode(innerIv)` 拼接 → `dollarEncode` → `pad` → 外层 CBC 加密 → `jEncode` → Base64
- 密钥/IV 常量（`WbskTables`）：`OUTER_ENCRYPT_KEY`、`OUTER_DECRYPT_KEY`、`INNER_ENCRYPT_KEY`、`INNER_DECRYPT_KEY`、`OUTER_ENCRYPT_IV`、`OUTER_DECRYPT_IV`、`INNER_ENCRYPT_IV`。
- 请求实际发送体：`{"request": "<encryptEnvelope 结果>"}`；响应取 `response` 字段再 `decryptEnvelope`。

### 2. 内层：业务字段 `encryData`

`AES/CBC/PKCS5Padding`，IV 固定全 0（`BydCloudCrypto.aesEncryptHex` / `aesDecryptHex`），输出大写十六进制。

密钥来源：

| 场景 | encKey | signKey |
| --- | --- | --- |
| 登录 | `MD5(MD5(密码))` 大写 | `MD5(密码)` 大写 |
| 车辆列表 | `MD5(encryToken)` | `MD5(signToken)` |
| 状态 / 控制 / GPS / 实时 | `MD5(encryToken)` | `MD5(signToken)` |

响应里的 `respondData` 用同一把 encKey 解密。

## 签名

```java
sign = sha1Mixed( sortedKeys.joinToString("&") { "$k=${jsString(v)}" } + "&password=" + signKey )
```

- 参与签名的 map = 内层业务字段（解密后那份 JSON 的全部 key）+ 外层公共字段：`appChannel`、`identifier`、`identifierType`、`imeiMD5`、`reqTimestamp`、`targetBrand`、`vehicleBrand`、`objective`。
- `jsString`：`null`/`JSONObject.NULL` → `"null"`；布尔 → `true`/`false`；整数值的 Double 去掉小数部分。
- `sha1Mixed` 是变体：先取 SHA-1 的十六进制串，逐字符处理 —— 索引 `i` 满足 `(i/2)%2==0` 转大写、否则转小写；并且**偶数索引上的字符 `'0'` 会被丢弃**（等价于去掉每字节高半位为 0 的填充位）。

## 请求体公共字段

### `postSecure` 统一附加（所有接口）

```
ostype = "and"
imei   = <配置里的 imei>
mac    = "00:00:00:00:00:00"
model  = <mobileModel>
sdk    = "35"
serviceTime = <毫秒时间戳>
mod    = <mobileBrand>
checkcode = SHA256(除 checkcode 外的 body JSON 字符串)
```

### 登录 `/app/auth/login`

内层明文：`appInnerVersion`、`appVersion`、`bluetoothMac=""`、`city=""`、`configVersion="10000"`、`deviceType="0"`、`devicename`、`imeiMD5`、`isAuto="0"`、`latitude=""`、`longitude=""`、`mobileBrand`、`mobileModel`、`networkOperator="无"`、`networkType="wifi"`、`osType="Android"`、`osVersion="15"`、`random`(16 字节随机 hex 大写)、`softType="0"`、`timeStamp`。

外层：`appChannel`、`encryData`、`identifier`(账号)、`imeiMD5`、`isAuto="0"`、`loginType=0`、`reqTimestamp`、`sign`、`targetBrand`。

响应：`code=="0"` 才算成功；`respondData` 用 `MD5(MD5(密码))` 解密，取 `token.userId / superId / signToken / encryToken`（`encryToken` 兼容 `encryptToken` 写法）。

### 车辆列表 `/app/auth/getAllListByUserId`

外层多一个 `identifierType=2`、`objective=null`、`outModelTypes=null`、`version=null`、`softType=null`。响应解密后取 `diLinkAutoInfoList`。

`identifierType` 判定（`Companion.identifierTypeOf`）：车辆 JSON 里 `empowerMobile` 非空，或 `authName` 数组非空 → `1`（授权车辆），否则 `0`（车主）。

### 状态 `/control/rc/getStatusNow`

内层：`deviceType`、`imeiMD5`、`networkType`、`random`、`timeStamp`、`version`、`vin`。

### 控制 `/control/rc/remoteControl`

内层：

```
commandType     = ControlCommand.type（如 LOCKDOOR）
commandPwd      = 控制密码，可为空串
controlParamsMap= 额外参数的 JSON 字符串（可为空）
autoType        = 可选
deviceName/deviceType/imeiMD5/mobileBrand/mobileModel/networkOperator/networkType/osType/osVersion
random、softType="0"、tboxVersion="3"、timeStamp、version、vin
requestSerial   = (currentTimeMillis % 100000) + random(1000)
```

外层与状态接口一致，`objective=vin`。响应里 `code` 非 0 或 `result` 异常都算失败。

### GPS `/vehicleInfo/gps/locationRequestService`

内层在公共字段基础上加 `vin`；响应取 `latitude`、`longitude`、`gpsTimeStamp`。

## 默认配置（`CloudConfig` 构造默认值）

| 字段 | 默认 |
| --- | --- |
| `baseUrl` | `https://dilinksuperappserver-cn.byd.auto` |
| `appChannel` | `99` |
| `innerVersion` | `502` |
| `appVersion` | `9.10.2`（伪装官方 App 版本） |
| `mobileBrand` / `mobileModel` | `HUAWEI` / `Mate 70` |
| `osType` / `osVersion` | `Android` / `15` |
| `controlOsVersion` | `11` |
| `targetBrand` / `vehicleBrand` | `1` / `1` |
| `identifierType` | `0` |
| `pollEnabled` / `pollIntervalSec` | `true` / `1` |

## 待实测项

- 服务端对 `appVersion` / `innerVersion` / `checkcode` 的一致性校验强度，以及是否存在设备指纹与频控。
- `Wbsk` 白盒表实际使用的轮数，以及 `dollarEncode` / `jEncode` 的置换顺序在端到端回环中的表现。
- `getRealtime` 的完整请求体（当前实现为「多次尝试 + 新鲜度判断」，字段仍需按实际响应补齐）。
