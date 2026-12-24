package com.byd.lite.trip;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.AtomicFile;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SessionVault.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tJ\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\tJ\u0006\u0010\u0013\u001a\u00020\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/byd/lite/trip/SessionVault;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "file", "Landroid/util/AtomicFile;", "alias", "", "key", "Ljavax/crypto/SecretKey;", "create", "", "save", "", "session", "exists", "load", "clear"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SessionVault {
    public static final int $stable = 8;
    private final String alias;
    private final AtomicFile file;

    public SessionVault(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.file = new AtomicFile(new File(context.getNoBackupFilesDir(), "trip_session_v1"));
        this.alias = "byd_trip_session_v1";
    }

    private final SecretKey key(boolean create) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey(this.alias, null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        if (create) {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(this.alias, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
            SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
            Intrinsics.checkNotNullExpressionValue(secretKeyGenerateKey, "run(...)");
            return secretKeyGenerateKey;
        }
        throw new IllegalStateException("session key missing".toString());
    }

    public final void save(String session) throws Exception {
        Intrinsics.checkNotNullParameter(session, "session");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, key(true));
        byte[] bArr = {1, (byte) cipher.getIV().length};
        byte[] iv = cipher.getIV();
        Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
        byte[] bArrPlus = ArraysKt.plus(bArr, iv);
        byte[] bytes = session.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        byte[] bArrPlus2 = ArraysKt.plus(bArrPlus, bArrDoFinal);
        FileOutputStream fileOutputStreamStartWrite = this.file.startWrite();
        try {
            fileOutputStreamStartWrite.write(bArrPlus2);
            this.file.finishWrite(fileOutputStreamStartWrite);
        } catch (Exception e) {
            this.file.failWrite(fileOutputStreamStartWrite);
            throw e;
        }
    }

    public final boolean exists() {
        return this.file.getBaseFile().exists();
    }

    public final String load() {
        int length;
        byte[] fully = this.file.readFully();
        int length2 = fully.length;
        if (30 <= length2 && length2 < 8193) {
            if (fully[0] == 1 && fully[1] == 12) {
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                SecretKey secretKeyKey = key(false);
                Intrinsics.checkNotNull(fully);
                cipher.init(2, secretKeyKey, new GCMParameterSpec(128, ArraysKt.copyOfRange(fully, 2, 14)));
                byte[] bArrDoFinal = cipher.doFinal(ArraysKt.copyOfRange(fully, 14, fully.length));
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                String str = new String(bArrDoFinal, Charsets.UTF_8);
                if (StringsKt.startsWith$default(str, "byd_token=", false, 2, (Object) null) && 11 <= (length = str.length()) && length < 4097) {
                    String str2 = str;
                    for (int i = 0; i < str2.length(); i++) {
                        char cCharAt = str2.charAt(i);
                        if (cCharAt != '\r' && cCharAt != '\n') {
                        }
                    }
                    return str;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final void clear() {
        this.file.delete();
    }
}
