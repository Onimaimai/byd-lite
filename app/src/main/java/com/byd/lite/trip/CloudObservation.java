package com.byd.lite.trip;

import android.content.Context;
import org.json.JSONObject;
import java.util.Iterator;

/** Raw, bounded cloud response observations. Time is device receipt time, not vehicle sample time. */
public final class CloudObservation {
    private CloudObservation() {}
    private static Context app;
    public static void init(Context c) { app=c.getApplicationContext(); }
    private static final class Found { Object value; int count; }
    private static void scan(JSONObject o, String key, Found f, int depth) {
        if (depth>12) { f.count=2; return; }
        Iterator<String> keys=o.keys();
        while (keys.hasNext()) {
            String k=keys.next(); Object v=o.opt(k);
            if (key.equals(k)) { f.count++; f.value=v; }
            if (v instanceof JSONObject) scan((JSONObject)v,key,f,depth+1);
            if (f.count>1) return;
        }
    }
    private static Found find(JSONObject o,String k) {
        Found f=new Found(); scan(o,k,f,0); return f;
    }
    private static Integer integer(JSONObject o,String k) {
        Found f=find(o,k);
        if(f.count!=1 || f.value==null || f.value==JSONObject.NULL) return null;
        try { String s=f.value.toString().trim(); if(!s.matches("-?\\d{1,3}")) return null; return Integer.valueOf(s); }
        catch(Exception e) { return null; }
    }
    private static Double number(JSONObject o,String k) {
        Found f=find(o,k);
        if(f.count!=1 || f.value==null || f.value==JSONObject.NULL) return null;
        try {
            double d=Double.parseDouble(f.value.toString().trim());
            return Double.isFinite(d) ? d : null;
        } catch(Exception e) { return null; }
    }
    /** Called only at completion of getFullStatus for its captured request VIN. */
    public static void record(JSONObject response,String requestVin) {
        try {
            Context c=app;
            if(c==null || response==null || requestVin==null || !requestVin.matches("[A-HJ-NPR-Z0-9]{17}")) return;
            Integer soc=integer(response,"elecPercent");
            if(soc==null || soc<0 || soc>100) return;
            Integer charge=integer(response,"chargeState");
            Integer chargingState=integer(response,"chargingState");
            // Official app payloads use chargeState=15 while chargingState=0 when not charging.
            // Any explicit "charging" signal wins; only treat the interval as non-charging when
            // every known charging flag is a clear non-charging value.
            boolean anyKnown=false, anyCharging=false;
            if (charge!=null && (charge==0 || charge==1)) { anyKnown=true; if (charge==1) anyCharging=true; }
            else if (charge!=null && charge==15) { anyKnown=true; }
            if (chargingState!=null && (chargingState==0 || chargingState==1)) { anyKnown=true; if (chargingState==1) anyCharging=true; }
            boolean known=anyKnown;
            boolean charging=!known || anyCharging;
            try(BatteryHistory h=new BatteryHistory(c)) {
                long received=System.currentTimeMillis();
                h.recordCloudObservation(requestVin,received,soc,charging,known);
                // 必须在 observation() 覆盖 _soc 之前读取上次电量
                int prevSoc = com.byd.lite.range.RangeDisplay.socFor(requestVin);
                com.byd.lite.range.RangeDisplay.observation(requestVin,received,soc,known && !charging);
                // 真实充电（充电中且电量较上次上升/无上次记录）：清空充电前的行程累积，
                // 充电后动态续航只通过充电后的行程计算。
                if (charging && (prevSoc < 0 || soc > prevSoc))
                    com.byd.lite.range.RangeDisplay.chargeEvent(requestVin, received);
            }
            Double avg=number(response,"energyConsumption");
            if (avg!=null && avg>=1 && avg<=100)
                com.byd.lite.range.RangeDisplay.consumption(requestVin,System.currentTimeMillis(),avg);
        } catch(Exception ignored) { /* never affect vehicle refresh */ }
    }
}
