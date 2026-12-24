package com.byd.lite.data.cloud;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;

public final class Wbsk {
    public static final int $stable = 0;
    private static final int[] E;
    public static final Wbsk INSTANCE;
    private static final int[] L;
    private static final int[] Z;
    private static final int[] be;
    private static final int[] beInit;
    private static final int[] de;
    private static final int[] ee;
    private static final int[] ge;
    private static final int[] he;
    private static final int[] ie;
    private static final int[] kRound;
    private static final int[] me;
    private static final int[] ne;
    private static final int[] se;
    private static final int[] te;
    private static final int[] ve;
    private static final int[] we;
    private static final int[] xRound;
    private static final int[] ye;

    private Wbsk() {
    }

    private static final /* data */ class Key {
        private final int blockSize;
        private final boolean isDecrypt;
        private final byte[] keyData;
        private final int mode;
        private final int numRounds;

        public static /* synthetic */ Key copy$default(Key key, byte[] bArr, int i, boolean z, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                bArr = key.keyData;
            }
            if ((i4 & 2) != 0) {
                i = key.numRounds;
            }
            if ((i4 & 4) != 0) {
                z = key.isDecrypt;
            }
            if ((i4 & 8) != 0) {
                i2 = key.blockSize;
            }
            if ((i4 & 16) != 0) {
                i3 = key.mode;
            }
            int i5 = i3;
            boolean z2 = z;
            return key.copy(bArr, i, z2, i2, i5);
        }

        public final byte[] getKeyData() {
            return this.keyData;
        }

        public final int getNumRounds() {
            return this.numRounds;
        }

        public final boolean getIsDecrypt() {
            return this.isDecrypt;
        }

        public final int getBlockSize() {
            return this.blockSize;
        }

        public final int getMode() {
            return this.mode;
        }

        public final Key copy(byte[] keyData, int numRounds, boolean isDecrypt, int blockSize, int mode) {
            Intrinsics.checkNotNullParameter(keyData, "keyData");
            return new Key(keyData, numRounds, isDecrypt, blockSize, mode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return Intrinsics.areEqual(this.keyData, key.keyData) && this.numRounds == key.numRounds && this.isDecrypt == key.isDecrypt && this.blockSize == key.blockSize && this.mode == key.mode;
        }

        public int hashCode() {
            return (((((((Arrays.hashCode(this.keyData) * 31) + Integer.hashCode(this.numRounds)) * 31) + Boolean.hashCode(this.isDecrypt)) * 31) + Integer.hashCode(this.blockSize)) * 31) + Integer.hashCode(this.mode);
        }

        public String toString() {
            return "Key(keyData=" + Arrays.toString(this.keyData) + ", numRounds=" + this.numRounds + ", isDecrypt=" + this.isDecrypt + ", blockSize=" + this.blockSize + ", mode=" + this.mode + ")";
        }

        public Key(byte[] keyData, int i, boolean z, int i2, int i3) {
            Intrinsics.checkNotNullParameter(keyData, "keyData");
            this.keyData = keyData;
            this.numRounds = i;
            this.isDecrypt = z;
            this.blockSize = i2;
            this.mode = i3;
        }
    }

    private final int[] t256(String b64) {
        byte[] bArrDecode = Base64.getDecoder().decode(b64);
        if (bArrDecode.length != 256) {
            throw new IllegalArgumentException(("table size " + bArrDecode.length + " != 256").toString());
        }
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            iArr[i] = bArrDecode[i] & UByte.MAX_VALUE;
        }
        return iArr;
    }

    private final int[] t1024(String b64) {
        byte[] bArrDecode = Base64.getDecoder().decode(b64);
        if (bArrDecode.length != 1024) {
            throw new IllegalArgumentException(("table size " + bArrDecode.length + " != 1024").toString());
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrDecode).order(ByteOrder.LITTLE_ENDIAN);
        int[] iArr = new int[256];
        for (int i = 0; i < 256; i++) {
            iArr[i] = byteBufferOrder.getInt();
        }
        return iArr;
    }

    static {
        Wbsk wbsk = new Wbsk();
        INSTANCE = wbsk;
        ge = wbsk.t256(WbskTables.ENC_INIT_XOR);
        kRound = wbsk.t256(WbskTables.ENC_ROUND_XOR);
        ye = wbsk.t256(WbskTables.ENC_SBOX);
        be = wbsk.t256(WbskTables.ENC_FINAL_XOR);
        me = wbsk.t1024(WbskTables.ENC_TE0);
        he = wbsk.t1024(WbskTables.ENC_TE1);
        te = wbsk.t1024(WbskTables.ENC_TE2);
        se = wbsk.t1024(WbskTables.ENC_TE3);
        beInit = wbsk.t256(WbskTables.DEC_INIT_XOR);
        xRound = wbsk.t256(WbskTables.DEC_ROUND_XOR);
        ee = wbsk.t256(WbskTables.DEC_INV_SBOX);
        de = wbsk.t256(WbskTables.DEC_FINAL_XOR);
        ve = wbsk.t1024(WbskTables.DEC_TD0);
        we = wbsk.t1024(WbskTables.DEC_TD1);
        ie = wbsk.t1024(WbskTables.DEC_TD2);
        ne = wbsk.t1024(WbskTables.DEC_TD3);
        E = new int[]{0, 8, 4, 12, 1, 9, 5, 13, 2, 10, 6, 14, 3, 11, 7, 15};
        Z = new int[]{0, 4, 8, 12, 2, 6, 10, 14, 1, 5, 9, 13, 3, 7, 11, 15};
        int[] iArr = new int[16];
        for (int i = 0; i < 16; i++) {
            int[] iArr2 = E;
            iArr[i] = iArr2[iArr2[i ^ 8]];
        }
        L = iArr;
    }

    private final int sFn(int[] tbl, int n, int o) {
        return (tbl[((n >> 4) << 4) ^ (o >> 4)] & 240) | ((tbl[((n & 15) << 4) ^ (o & 15)] >> 4) & 15);
    }

    private final Key parseKey(String hex) {
        int i;
        byte[] bArrHexToBytes = BydCloudCrypto.INSTANCE.hexToBytes(hex);
        if (bArrHexToBytes.length < 5) {
            throw new IllegalArgumentException(("WBC key blob too short: " + bArrHexToBytes.length).toString());
        }
        int i2 = (bArrHexToBytes[0] & UByte.MAX_VALUE) ^ (bArrHexToBytes[3] & UByte.MAX_VALUE);
        byte[] bArr = new byte[bArrHexToBytes.length - 4];
        int length = bArrHexToBytes.length;
        for (int i3 = 4; i3 < length; i3++) {
            bArr[i3 - 4] = (byte) (bArrHexToBytes[i3] ^ bArrHexToBytes[i3 % 3]);
        }
        switch (i2) {
            case 0:
            case 1:
            case 4:
            case 5:
            case 10:
            case 11:
            case 12:
            case 13:
            case 22:
            case 23:
                i = 128;
                break;
            case 2:
            case 3:
            case 8:
            case 9:
            case 14:
            case 15:
            case 20:
            case 21:
                i = 192;
                break;
            case 6:
            case 7:
            case 18:
            case 19:
                i = 64;
                break;
            case 16:
            case 17:
            case 24:
            case 25:
                i = 256;
                break;
            default:
                String string = Integer.toString(i2, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                throw new IllegalArgumentException("Unknown WBC mode: 0x" + string);
        }
        return new Key(bArr, (i >> 5) + 6, (i2 & 1) == 1, (i2 == 6 || i2 == 7 || i2 == 18 || i2 == 19) ? 8 : 16, i2);
    }

    private final byte[] encBlock(byte[] data, byte[] key, int rounds) {
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) sFn(ge, data[i] & UByte.MAX_VALUE, key[i] & UByte.MAX_VALUE);
        }
        for (int i2 = 1; i2 < rounds; i2++) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = i3 * 4;
                int i5 = me[bArr[i4] & UByte.MAX_VALUE];
                bArr2[i4] = (byte) (i5 >>> 24);
                bArr2[i4 + 1] = (byte) (i5 >>> 16);
                bArr2[i4 + 2] = (byte) (i5 >>> 8);
                bArr2[i4 + 3] = (byte) i5;
            }
            int[] iArr = {5, 9, 13, 1};
            for (int i6 = 0; i6 < 4; i6++) {
                int i7 = he[bArr[iArr[i6]] & UByte.MAX_VALUE];
                int i8 = i6 * 4;
                bArr3[i8] = (byte) (i7 >>> 24);
                bArr3[i8 + 1] = (byte) (i7 >>> 16);
                bArr3[i8 + 2] = (byte) (i7 >>> 8);
                bArr3[i8 + 3] = (byte) i7;
            }
            for (int i9 = 0; i9 < 16; i9++) {
                bArr2[i9] = (byte) sFn(kRound, bArr2[i9] & UByte.MAX_VALUE, bArr3[i9] & UByte.MAX_VALUE);
            }
            int[] iArr2 = {10, 14, 2, 6};
            for (int i10 = 0; i10 < 4; i10++) {
                int i11 = te[bArr[iArr2[i10]] & UByte.MAX_VALUE];
                int i12 = i10 * 4;
                bArr3[i12] = (byte) (i11 >>> 24);
                bArr3[i12 + 1] = (byte) (i11 >>> 16);
                bArr3[i12 + 2] = (byte) (i11 >>> 8);
                bArr3[i12 + 3] = (byte) i11;
            }
            for (int i13 = 0; i13 < 16; i13++) {
                bArr2[i13] = (byte) sFn(kRound, bArr2[i13] & UByte.MAX_VALUE, bArr3[i13] & UByte.MAX_VALUE);
            }
            int[] iArr3 = {15, 3, 7, 11};
            for (int i14 = 0; i14 < 4; i14++) {
                int i15 = se[bArr[iArr3[i14]] & UByte.MAX_VALUE];
                int i16 = i14 * 4;
                bArr3[i16] = (byte) (i15 >>> 24);
                bArr3[i16 + 1] = (byte) (i15 >>> 16);
                bArr3[i16 + 2] = (byte) (i15 >>> 8);
                bArr3[i16 + 3] = (byte) i15;
            }
            for (int i17 = 0; i17 < 16; i17++) {
                bArr2[i17] = (byte) sFn(kRound, bArr2[i17] & UByte.MAX_VALUE, bArr3[i17] & UByte.MAX_VALUE);
            }
            int i18 = i2 * 16;
            for (int i19 = 0; i19 < 16; i19++) {
                bArr[i19] = (byte) sFn(kRound, bArr2[i19] & UByte.MAX_VALUE, key[i18 + i19] & UByte.MAX_VALUE);
            }
        }
        int[] iArr4 = {0, 5, 10, 15, 4, 9, 14, 3, 8, 13, 2, 7, 12, 1, 6, 11};
        for (int i20 = 0; i20 < 16; i20++) {
            bArr2[i20] = (byte) ye[bArr[iArr4[i20]] & UByte.MAX_VALUE];
        }
        byte[] bArr4 = new byte[16];
        int i21 = rounds * 16;
        for (int i22 = 0; i22 < 16; i22++) {
            bArr4[i22] = (byte) sFn(be, bArr2[i22] & UByte.MAX_VALUE, key[i21 + i22] & UByte.MAX_VALUE);
        }
        return bArr4;
    }

    private final byte[] decBlock(byte[] data, byte[] key, int rounds) {
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[16];
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) sFn(beInit, data[i] & UByte.MAX_VALUE, key[i] & UByte.MAX_VALUE);
        }
        for (int i2 = 1; i2 < rounds; i2++) {
            for (int i3 = 0; i3 < 4; i3++) {
                int i4 = i3 * 4;
                int i5 = ve[bArr[i4] & UByte.MAX_VALUE];
                bArr2[i4] = (byte) (i5 >>> 24);
                bArr2[i4 + 1] = (byte) (i5 >>> 16);
                bArr2[i4 + 2] = (byte) (i5 >>> 8);
                bArr2[i4 + 3] = (byte) i5;
            }
            int[] iArr = {13, 1, 5, 9};
            for (int i6 = 0; i6 < 4; i6++) {
                int i7 = we[bArr[iArr[i6]] & UByte.MAX_VALUE];
                int i8 = i6 * 4;
                bArr3[i8] = (byte) (i7 >>> 24);
                bArr3[i8 + 1] = (byte) (i7 >>> 16);
                bArr3[i8 + 2] = (byte) (i7 >>> 8);
                bArr3[i8 + 3] = (byte) i7;
            }
            for (int i9 = 0; i9 < 16; i9++) {
                bArr2[i9] = (byte) sFn(xRound, bArr2[i9] & UByte.MAX_VALUE, bArr3[i9] & UByte.MAX_VALUE);
            }
            int[] iArr2 = {10, 14, 2, 6};
            for (int i10 = 0; i10 < 4; i10++) {
                int i11 = ie[bArr[iArr2[i10]] & UByte.MAX_VALUE];
                int i12 = i10 * 4;
                bArr3[i12] = (byte) (i11 >>> 24);
                bArr3[i12 + 1] = (byte) (i11 >>> 16);
                bArr3[i12 + 2] = (byte) (i11 >>> 8);
                bArr3[i12 + 3] = (byte) i11;
            }
            for (int i13 = 0; i13 < 16; i13++) {
                bArr2[i13] = (byte) sFn(xRound, bArr2[i13] & UByte.MAX_VALUE, bArr3[i13] & UByte.MAX_VALUE);
            }
            int[] iArr3 = {7, 11, 15, 3};
            for (int i14 = 0; i14 < 4; i14++) {
                int i15 = ne[bArr[iArr3[i14]] & UByte.MAX_VALUE];
                int i16 = i14 * 4;
                bArr3[i16] = (byte) (i15 >>> 24);
                bArr3[i16 + 1] = (byte) (i15 >>> 16);
                bArr3[i16 + 2] = (byte) (i15 >>> 8);
                bArr3[i16 + 3] = (byte) i15;
            }
            for (int i17 = 0; i17 < 16; i17++) {
                bArr2[i17] = (byte) sFn(xRound, bArr2[i17] & UByte.MAX_VALUE, bArr3[i17] & UByte.MAX_VALUE);
            }
            int i18 = i2 * 16;
            for (int i19 = 0; i19 < 16; i19++) {
                bArr[i19] = (byte) sFn(xRound, bArr2[i19] & UByte.MAX_VALUE, key[i18 + i19] & UByte.MAX_VALUE);
            }
        }
        int[] iArr4 = {0, 13, 10, 7, 4, 1, 14, 11, 8, 5, 2, 15, 12, 9, 6, 3};
        for (int i20 = 0; i20 < 16; i20++) {
            bArr2[i20] = (byte) ee[bArr[iArr4[i20]] & UByte.MAX_VALUE];
        }
        byte[] bArr4 = new byte[16];
        int i21 = rounds * 16;
        for (int i22 = 0; i22 < 16; i22++) {
            bArr4[i22] = (byte) sFn(de, bArr2[i22] & UByte.MAX_VALUE, key[i21 + i22] & UByte.MAX_VALUE);
        }
        return bArr4;
    }

    private final byte[] cbcEncrypt(byte[] data, Key key, byte[] iv) {
        int length = data.length / 16;
        byte[] bArr = new byte[data.length];
        byte[] bArrCopyOf = Arrays.copyOf(iv, iv.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        for (int i = 0; i < length; i++) {
            byte[] bArr2 = new byte[16];
            for (int i2 = 0; i2 < 16; i2++) {
                bArr2[i2] = (byte) (data[(i * 16) + i2] ^ (bArrCopyOf[i2] & UByte.MAX_VALUE));
            }
            bArrCopyOf = encBlock(bArr2, key.getKeyData(), key.getNumRounds());
            System.arraycopy(bArrCopyOf, 0, bArr, i * 16, 16);
        }
        return bArr;
    }

    private final byte[] cbcDecrypt(byte[] data, Key key, byte[] iv) {
        int length = data.length / 16;
        byte[] bArr = new byte[data.length];
        byte[] bArrCopyOf = Arrays.copyOf(iv, iv.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        int i = 0;
        while (i < length) {
            int i2 = i * 16;
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(data, i2, i2 + 16);
            byte[] bArrDecBlock = decBlock(bArrCopyOfRange, key.getKeyData(), key.getNumRounds());
            for (int i3 = 0; i3 < 16; i3++) {
                bArr[i2 + i3] = (byte) (bArrDecBlock[i3] ^ (bArrCopyOf[i3] & UByte.MAX_VALUE));
            }
            i++;
            bArrCopyOf = bArrCopyOfRange;
        }
        return bArr;
    }

    private final byte[] nibbleEncode(byte[] data) {
        int length = data.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            byte b = data[i];
            int i2 = b & UByte.MAX_VALUE;
            int[] iArr = E;
            bArr[i] = (byte) (iArr[b & 15] | (iArr[i2 >> 4] << 4));
        }
        return bArr;
    }

    private final byte[] nibbleDecode(byte[] data) {
        int length = data.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            byte b = data[i];
            int i2 = b & UByte.MAX_VALUE;
            int[] iArr = Z;
            bArr[i] = (byte) (iArr[b & 15] | (iArr[i2 >> 4] << 4));
        }
        return bArr;
    }

    private final byte[] dollarEncode(byte[] data) {
        int length = data.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            byte b = data[i];
            int i2 = b & UByte.MAX_VALUE;
            int[] iArr = L;
            bArr[i] = (byte) (iArr[b & 15] | (iArr[i2 >> 4] << 4));
        }
        return bArr;
    }

    private final byte[] jEncode(byte[] data) {
        int length = data.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            byte b = data[i];
            int i2 = b & UByte.MAX_VALUE;
            int[] iArr = E;
            bArr[i] = (byte) (iArr[iArr[b & 15]] | (iArr[iArr[i2 >> 4]] << 4));
        }
        return bArr;
    }

    private final byte[] pad(byte[] data, int block) {
        int length = data.length % block;
        if (length != 0) {
            block -= length;
        }
        int[] iArr = L;
        int i = iArr[block & 15] | (iArr[block >> 4] << 4);
        byte[] bArr = new byte[block];
        for (int i2 = 0; i2 < block; i2++) {
            bArr[i2] = (byte) i;
        }
        return ArraysKt.plus(data, bArr);
    }

    private final byte[] unpad(byte[] data) {
        int i;
        if (data.length != 0 && (i = data[data.length - 1] & UByte.MAX_VALUE) >= 1 && i <= 16) {
            boolean allMatch = true;
            for (int length2 = data.length - i; length2 < data.length; length2++) {
                if ((data[length2] & UByte.MAX_VALUE) != i) {
                    allMatch = false;
                    break;
                }
            }
            if (allMatch) {
                return ArraysKt.copyOfRange(data, 0, data.length - i);
            }
        }
        return data;
    }

    private final String envelopeEncrypt(String plain, String innerEncKey, String innerEncIv, String outerEncKey, String outerEncIv) {
        byte[] bytes = plain.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrPad$default = pad(dollarEncode(bytes), 16);
        Key key = parseKey(innerEncKey);
        byte[] bArrHexToBytes = BydCloudCrypto.INSTANCE.hexToBytes(innerEncIv);
        String strEncodeToString = Base64.getEncoder().encodeToString(jEncode(cbcEncrypt(bArrPad$default, key, bArrHexToBytes)));
        Intrinsics.checkNotNull(strEncodeToString);
        byte[] bytes2 = strEncodeToString.getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String strEncodeToString2 = Base64.getEncoder().encodeToString(jEncode(cbcEncrypt(pad(dollarEncode(ArraysKt.plus(bytes2, jEncode(bArrHexToBytes))), 16), parseKey(outerEncKey), BydCloudCrypto.INSTANCE.hexToBytes(outerEncIv))));
        Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(...)");
        return strEncodeToString2;
    }

    private final String envelopeDecrypt(String cipher, String outerDecKey, String innerDecKey, String outerDecIv) {
        byte[] bArrDecode = Base64.getDecoder().decode(cipher);
        Intrinsics.checkNotNull(bArrDecode);
        byte[] bArrCbcDecrypt = cbcDecrypt(ArraysKt.plus(nibbleEncode(bArrDecode), new byte[256]), parseKey(outerDecKey), BydCloudCrypto.INSTANCE.hexToBytes(outerDecIv));
        byte[] bArrUnpad = unpad(nibbleDecode(ArraysKt.copyOfRange(bArrCbcDecrypt, 0, bArrDecode.length)));
        int length = bArrUnpad.length;
        int i = length - 16;
        String str = new String(ArraysKt.copyOfRange(bArrUnpad, 0, i), Charsets.ISO_8859_1);
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArrCbcDecrypt, i, length);
        byte[] bArrDecode2 = Base64.getDecoder().decode(str);
        Intrinsics.checkNotNull(bArrDecode2);
        return new String(unpad(nibbleDecode(ArraysKt.copyOfRange(cbcDecrypt(ArraysKt.plus(nibbleEncode(bArrDecode2), new byte[256]), parseKey(innerDecKey), bArrCopyOfRange), 0, bArrDecode2.length))), Charsets.UTF_8);
    }

    public final String encryptEnvelope(String plain) {
        Intrinsics.checkNotNullParameter(plain, "plain");
        return envelopeEncrypt(plain, WbskTables.INNER_ENCRYPT_KEY, WbskTables.INNER_ENCRYPT_IV, WbskTables.OUTER_ENCRYPT_KEY, WbskTables.OUTER_ENCRYPT_IV);
    }

    public final String decryptEnvelope(String cipher) {
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        return envelopeDecrypt(cipher, WbskTables.OUTER_DECRYPT_KEY, WbskTables.INNER_DECRYPT_KEY, WbskTables.OUTER_DECRYPT_IV);
    }
}
