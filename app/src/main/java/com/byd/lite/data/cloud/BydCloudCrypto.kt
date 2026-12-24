package com.byd.lite.data.cloud

import java.security.MessageDigest
import java.util.Locale
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * BYD 云端通信的哈希 / AES / 签名工具。算法细节与云端协议强耦合，勿改动。
 */
object BydCloudCrypto {
    private const val HEX = "0123456789abcdef"
    private const val TRANSFORMATION = "AES/CBC/PKCS5Padding"

    fun bytesToHex(bytes: ByteArray): String {
        val sb = StringBuilder(bytes.size * 2)
        for (b in bytes) {
            sb.append(HEX[(b.toInt() and 0xFF) ushr 4]).append(HEX[b.toInt() and 0x0F])
        }
        return sb.toString()
    }

    fun hexToBytes(hex: String): ByteArray {
        val s = hex.trim()
        require(s.length % 2 == 0) { "hex 长度必须为偶数" }
        val out = ByteArray(s.length / 2)
        for (i in out.indices) {
            val hi = Character.digit(s[i * 2], 16)
            val lo = Character.digit(s[i * 2 + 1], 16)
            if (hi < 0 || lo < 0) throw IllegalArgumentException("非法 hex 字符: $s")
            out[i] = ((hi shl 4) or lo).toByte()
        }
        return out
    }

    fun md5Hex(text: String): String = digestHex("MD5", text.toByteArray(Charsets.UTF_8))

    fun sha1Hex(text: String): String = digestHex("SHA-1", text.toByteArray(Charsets.UTF_8))

    /** SHA-1 后做混合大小写并去除每字节前导 0 的变体。 */
    fun sha1Mixed(text: String): String {
        val digest = MessageDigest.getInstance("SHA-1").digest(text.toByteArray(Charsets.UTF_8))
        val hex = bytesToHex(digest)
        val sb = StringBuilder(hex.length)
        for (i in hex.indices) {
            val c = if ((i / 2) % 2 == 0) hex[i].uppercaseChar() else hex[i].lowercaseChar()
            if (i % 2 != 0 || hex[i] != '0') sb.append(c)
        }
        return sb.toString()
    }

    private fun digestHex(algorithm: String, data: ByteArray): String =
        bytesToHex(MessageDigest.getInstance(algorithm).digest(data))

    fun aesEncryptHex(keyHex: String, plaintext: String): String {
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, SecretKeySpec(hexToBytes(keyHex), "AES"), IvParameterSpec(ByteArray(16)))
        return bytesToHex(cipher.doFinal(plaintext.toByteArray(Charsets.UTF_8)))
    }

    fun aesDecryptHex(keyHex: String, cipherHex: String): String {
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.DECRYPT_MODE, SecretKeySpec(hexToBytes(keyHex), "AES"), IvParameterSpec(ByteArray(16)))
        return String(cipher.doFinal(hexToBytes(cipherHex)), Charsets.UTF_8)
    }

    /**
     * 请求签名：过滤空键 / sign 键 / null 值，按 key 排序拼 k=v&…&password=signKey，再 sha1Mixed。
     */
    fun sign(params: Map<String, Any?>, signKey: String): String {
        val joined = params.entries.asSequence()
            .filter { it.key.isNotEmpty() && it.key != "sign" && it.value != null }
            .sortedBy { it.key }
            .joinToString("&") { "${it.key}=${valueToString(it.value)}" }
        return sha1Mixed(joined + "&password=" + signKey)
    }

    private fun valueToString(value: Any?): String {
        if (value == null) return ""
        if (value is String) return value
        if (value is Double) {
            return if (value == value.toLong().toDouble()) {
                value.toLong().toString()
            } else {
                value.toString()
            }
        }
        return value.toString()
    }
}
