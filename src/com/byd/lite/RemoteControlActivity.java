package com.byd.lite;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.byd.lite.data.CarController;
import com.byd.lite.data.ControlCommand;
import com.byd.lite.widget.WidgetContract;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: RemoteControlActivity.smali */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteControlActivity extends Activity {

    /* JADX INFO: compiled from: RemoteControlActivity.smali */
    final class run extends Thread {
        final /* synthetic */ String $command;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        run(String str) {
            super("byd-remote");
            this.$command = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ControlCommand controlCommandFromId;
            try {
                Context applicationContext = RemoteControlActivity.this.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = RemoteControlActivity.this;
                }
                CarController.INSTANCE.ensureInit(applicationContext);
                int i = 0;
                while (i < 30 && (controlCommandFromId = ControlCommand.INSTANCE.fromId(this.$command)) == null) {
                    RcContinuation rcContinuation = new RcContinuation();
                    Object objSend = CarController.INSTANCE.send(controlCommandFromId, null, rcContinuation);
                    if (objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objSend = rcContinuation.await();
                    }
                    String strValueOf = String.valueOf(objSend);
                    RcLog.log(strValueOf);
                    if (!strValueOf.contains("控制器未初始化")) {
                        break;
                    }
                    i++;
                    Thread.sleep(300L);
                }
                RemoteControlActivity.this.finishAndRemoveTask();
            } catch (Throwable th) {
                RcLog.log(th.toString());
                RemoteControlActivity.this.finishAndRemoveTask();
            }
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra(WidgetContract.EXTRA_COMMAND);
        if (stringExtra != null) {
            new run(stringExtra).start();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byd.lite.RemoteControlActivity.1
            @Override // java.lang.Runnable
            public void run() {
                RemoteControlActivity.this.finishAndRemoveTask();
            }
        }, 25000L);
    }
}
