package com.byd.lite.data.cloud;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Comparator;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BydCloudCrypto.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0002J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J$\u0010\u0017\u001a\u00020\u00052\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0005J\u0012\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001f\u0012\b\b \u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001e"}, d2 = {"Lcom/byd/lite/data/cloud/BydCloudCrypto;", "", "<init>", "()V", "TRANSFORMATION", "", "bytesToHex", "bytes", "", "hexToBytes", "hex", "md5Hex", "text", "sha1Hex", "sha1Mixed", "digestHex", "algorithm", "data", "aesEncryptHex", "keyHex", "plaintext", "aesDecryptHex", "cipherHex", "sign", "params", "", "signKey", "valueToString", "value", "HEX", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class BydCloudCrypto {
    public static final int $stable = 0;
    private static final String HEX = "0123456789abcdef";
    public static final BydCloudCrypto INSTANCE = new BydCloudCrypto();
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";

    private BydCloudCrypto() {
    }

    public final String bytesToHex(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(HEX.charAt((b & UByte.MAX_VALUE) >>> 4)).append(HEX.charAt(b & 15));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final byte[] hexToBytes(String hex) {
        Intrinsics.checkNotNullParameter(hex, "hex");
        String string = StringsKt.trim((CharSequence) hex).toString();
        if (string.length() % 2 != 0) {
            throw new IllegalArgumentException("hex 长度必须为偶数".toString());
        }
        int length = string.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int iDigit = Character.digit(string.charAt(i2), 16);
            int iDigit2 = Character.digit(string.charAt(i2 + 1), 16);
            if (iDigit < 0 || iDigit2 < 0) {
                throw new IllegalArgumentException(("非法 hex 字符: " + string).toString());
            }
            bArr[i] = (byte) (iDigit2 | (iDigit << 4));
        }
        return bArr;
    }

    public final String md5Hex(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return digestHex("MD5", bytes);
    }

    public final String sha1Hex(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return digestHex("SHA-1", bytes);
    }

    public final String sha1Mixed(String text) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(text, "text");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        String strBytesToHex = bytesToHex(bArrDigest);
        StringBuilder sb = new StringBuilder(strBytesToHex.length());
        int length = strBytesToHex.length();
        for (int i = 0; i < length; i++) {
            char upperCase = (i / 2) % 2 == 0 ? Character.toUpperCase(strBytesToHex.charAt(i)) : Character.toLowerCase(strBytesToHex.charAt(i));
            if (i % 2 != 0 || strBytesToHex.charAt(i) != '0') {
                sb.append(upperCase);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String digestHex(String algorithm, byte[] data) {
        byte[] bArrDigest = MessageDigest.getInstance(algorithm).digest(data);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return bytesToHex(bArrDigest);
    }

    public final String aesEncryptHex(String keyHex, String plaintext) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(keyHex, "keyHex");
        Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(1, new SecretKeySpec(hexToBytes(keyHex), "AES"), new IvParameterSpec(new byte[16]));
        byte[] bytes = plaintext.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bytesToHex(bArrDoFinal);
    }

    public final String aesDecryptHex(String keyHex, String cipherHex) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(keyHex, "keyHex");
        Intrinsics.checkNotNullParameter(cipherHex, "cipherHex");
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(2, new SecretKeySpec(hexToBytes(keyHex), "AES"), new IvParameterSpec(new byte[16]));
        byte[] bArrDoFinal = cipher.doFinal(hexToBytes(cipherHex));
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return new String(bArrDoFinal, Charsets.UTF_8);
    }

    public final String sign(Map<String, ? extends Object> params, String signKey) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(signKey, "signKey");
        return sha1Mixed(SequencesKt.joinToString$default(SequencesKt.sortedWith(SequencesKt.filter(CollectionsKt.asSequence(params.entrySet()), new Function1() { // from class: com.byd.lite.data.cloud.BydCloudCrypto$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BydCloudCrypto.sign$lambda$0((Map.Entry) obj));
            }
        }), new Comparator() { // from class: com.byd.lite.data.cloud.BydCloudCrypto$sign$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((String) ((Map.Entry) t).getKey(), (String) ((Map.Entry) t2).getKey());
            }
        }), "&", null, null, 0, null, new Function1() { // from class: com.byd.lite.data.cloud.BydCloudCrypto$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BydCloudCrypto.sign$lambda$2((Map.Entry) obj);
            }
        }, 30, null) + "&password=" + signKey);
    }

    static final boolean sign$lambda$0(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (((CharSequence) it.getKey()).length() <= 0 || Intrinsics.areEqual(it.getKey(), "sign") || it.getValue() == null) ? false : true;
    }

    static final CharSequence sign$lambda$2(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + INSTANCE.valueToString(it.getValue());
    }

    private final String valueToString(Object value) {
        if (value == null) {
            return "";
        }
        if (value instanceof String) {
            return (String) value;
        }
        if (!(value instanceof Double)) {
            return value.toString();
        }
        Double d = (Double) value;
        Number number = (Number) value;
        return Intrinsics.areEqual(d, (double) ((long) number.doubleValue())) ? String.valueOf((long) number.doubleValue()) : String.valueOf(number.doubleValue());
    }
}
