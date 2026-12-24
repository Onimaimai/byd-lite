package com.byd.lite.trip;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/** Local observations, keyed by full VIN. Client receive times are NOT vehicle measurement times. */
public final class BatteryHistory extends SQLiteOpenHelper {
    private static final String DB="trip_battery_history.db";
    public BatteryHistory(Context c) { super(c.getApplicationContext(), DB, null, 1); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE samples (vin TEXT NOT NULL, t INTEGER NOT NULL, soc INTEGER NOT NULL, charging INTEGER NOT NULL, trusted INTEGER NOT NULL, PRIMARY KEY(vin,t))");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int a,int b) { }
    public void recordObservation(String vin,long t,int soc,boolean charging) {
        if (vin==null || vin.trim().length()!=17 || t<=0 || soc<0 || soc>100) return;
        SQLiteDatabase db=getWritableDatabase();
        db.execSQL("INSERT OR IGNORE INTO samples VALUES(?,?,?,?,0)",new Object[]{vin,t,soc,charging?1:0});
        db.execSQL("DELETE FROM samples WHERE t < ?",new Object[]{System.currentTimeMillis()-90L*24*60*60*1000});
    }
    /** Explicit cloud response SOC; receipt time only, never a claim of fresh vehicle measurement. */
    public void recordCloudObservation(String vin,long t,int soc,boolean charging,boolean known) {
        if (vin==null || !vin.matches("[A-HJ-NPR-Z0-9]{17}") || t<=0 || soc<0 || soc>100) return;
        SQLiteDatabase db=getWritableDatabase();
        db.execSQL("INSERT OR REPLACE INTO samples VALUES(?,?,?,?,?)",new Object[]{vin,t,soc,charging?1:0,known?1:0});
        db.execSQL("DELETE FROM samples WHERE t < ?",new Object[]{System.currentTimeMillis()-90L*24*60*60*1000});
    }
    /** Text sparkline of local response receipts (up to 36); gaps are not interpolated. */
    public String recentCurve(String vin) {
        if (vin==null || !vin.matches("[A-HJ-NPR-Z0-9]{17}")) return null;
        StringBuilder b=new StringBuilder(); long previous=0, first=0, last=0; int count=0, lo=101,hi=-1;
        try (Cursor c=getReadableDatabase().rawQuery("SELECT t,soc FROM (SELECT t,soc FROM samples WHERE vin=? AND trusted=1 AND t>=? ORDER BY t DESC LIMIT 36) ORDER BY t",new String[]{vin,Long.toString(System.currentTimeMillis()-48L*60*60*1000)})) {
            while(c.moveToNext()) {
                long t=c.getLong(0); int soc=c.getInt(1);
                if (soc<0 || soc>100) continue;
                if(count==0) first=t;
                if(previous!=0 && t-previous>RangeEstimator.MAX_GAP_MS) b.append(' ');
                b.append("▁▂▃▄▅▆▇█".charAt(Math.min(7,soc*8/101)));
                lo=Math.min(lo,soc); hi=Math.max(hi,soc); previous=t; last=t; count++;
            }
        }
        if(count==0) return null;
        java.text.SimpleDateFormat f=new java.text.SimpleDateFormat("MM-dd HH:mm",java.util.Locale.getDefault());
        return b.toString()+"  "+lo+"–"+hi+"%\n"+f.format(new java.util.Date(first))+" 至 "+f.format(new java.util.Date(last))+"（"+count+"次云端返回；空格表示间隔超过15分钟）";
    }
    public RangeEstimator.Result estimate(String vin,long start,long end,double km) {
        if (vin==null || vin.length()!=17 || start<=0 || end<=start) return null;
        List<RangeEstimator.Sample> a=new ArrayList<>();
        try(Cursor c=getReadableDatabase().rawQuery("SELECT t,soc,charging,trusted FROM samples WHERE vin=? AND t>=? AND t<=? ORDER BY t", new String[]{vin,Long.toString(Math.max(0,start-RangeEstimator.MAX_EDGE_MS)),Long.toString(end+RangeEstimator.MAX_EDGE_MS)})) {
            while(c.moveToNext()) a.add(new RangeEstimator.Sample(c.getLong(0),c.getInt(1),c.getInt(2)!=0,c.getInt(3)!=0));
        }
        return RangeEstimator.estimate(start,end,km,a);
    }
}
