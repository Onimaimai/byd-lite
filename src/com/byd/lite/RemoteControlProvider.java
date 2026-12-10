package com.byd.lite;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: RemoteControlProvider.smali */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteControlProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        String strValueOf;
        try {
            Context context = getContext();
            if (context == null) {
                return null;
            }
            CarController.INSTANCE.ensureInit(context);
            ControlCommand controlCommandFromId = ControlCommand.INSTANCE.fromId(str2);
            if (controlCommandFromId == null) {
                strValueOf = "unknown command";
            } else {
                RcContinuation rcContinuation = new RcContinuation();
                Object objSend = CarController.INSTANCE.send(controlCommandFromId, null, rcContinuation);
                if (objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objSend = rcContinuation.await();
                }
                strValueOf = String.valueOf(objSend);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("result", strValueOf);
            return bundle2;
        } catch (Throwable th) {
            Bundle bundle3 = new Bundle();
            bundle3.putString("result", th.toString());
            return bundle3;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
