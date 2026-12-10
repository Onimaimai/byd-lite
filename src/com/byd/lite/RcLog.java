package com.byd.lite;

import java.io.FileOutputStream;

/* JADX INFO: compiled from: RcLog.smali */
/* JADX INFO: loaded from: classes2.dex */
public final class RcLog {
    public static void log(String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream("/sdcard/Android/data/com.byd.lite/files/rc.log", true);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.write("\n".getBytes());
            fileOutputStream.close();
        } catch (Throwable th) {
        }
    }
}
