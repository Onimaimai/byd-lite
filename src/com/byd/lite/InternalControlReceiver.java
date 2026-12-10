package com.byd.lite;

import android.content.Context;
import android.content.Intent;
import com.byd.lite.widget.BaseVehicleWidgetProvider;
import com.byd.lite.widget.WidgetContract;

/* JADX INFO: compiled from: InternalControlReceiver.smali */
/* JADX INFO: loaded from: classes2.dex */
public final class InternalControlReceiver extends BaseVehicleWidgetProvider {
    @Override // com.byd.lite.widget.BaseVehicleWidgetProvider, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        RcLog.log("receiver onReceive");
        String stringExtra = intent.getStringExtra(WidgetContract.EXTRA_COMMAND);
        Intent intent2 = new Intent(WidgetContract.ACTION_CONTROL);
        intent2.putExtra(WidgetContract.EXTRA_COMMAND, stringExtra);
        super.onReceive(context, intent2);
    }
}
