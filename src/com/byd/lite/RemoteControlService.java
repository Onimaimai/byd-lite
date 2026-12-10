package com.byd.lite;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import com.byd.lite.widget.WidgetContract;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: RemoteControlService.smali */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteControlService extends Service {

    /* JADX INFO: compiled from: RemoteControlService.smali */
    final class run extends Thread {
        final /* synthetic */ String $command;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        run(String str) {
            super("byd-remote");
            this.$command = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                ControlCommand controlCommandFromId = ControlCommand.INSTANCE.fromId(this.$command);
                if (controlCommandFromId == null) {
                    RcLog.log("unknown command");
                    return;
                }
                RcContinuation rcContinuation = new RcContinuation();
                Object objSend$default = CarController.send$default(CarController.INSTANCE, controlCommandFromId, null, rcContinuation, 2, null);
                if (objSend$default == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objSend$default = rcContinuation.await();
                }
                RcLog.log("send result: " + String.valueOf(objSend$default));
            } catch (Throwable th) {
                RcLog.log(th.toString());
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        RcLog.log("svc onStartCommand");
        String stringExtra = intent.getStringExtra(WidgetContract.EXTRA_COMMAND);
        if (stringExtra != null) {
            new run(stringExtra).start();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byd.lite.RemoteControlService.1
            @Override // java.lang.Runnable
            public void run() {
                RemoteControlService.this.stopSelf();
            }
        }, 15000L);
        return 2;
    }
}
