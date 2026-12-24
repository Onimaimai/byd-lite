package com.byd.lite.trip;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class BatteryHistory extends SQLiteOpenHelper {
    private static final String DB = "trip_battery_history.db";

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public BatteryHistory(Context context) {
        super(context.getApplicationContext(), DB, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE samples (vin TEXT NOT NULL, t INTEGER NOT NULL, soc INTEGER NOT NULL, charging INTEGER NOT NULL, trusted INTEGER NOT NULL, PRIMARY KEY(vin,t))");
    }

    public void recordObservation(String str, long j, int i, boolean z) {
        if (str == null || str.trim().length() != 17 || j <= 0 || i < 0 || i > 100) {
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.execSQL("INSERT OR IGNORE INTO samples VALUES(?,?,?,?,0)", new Object[]{str, Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(z ? 1 : 0)});
        writableDatabase.execSQL("DELETE FROM samples WHERE t < ?", new Object[]{Long.valueOf(System.currentTimeMillis() - 7776000000L)});
    }

    public void recordCloudObservation(String str, long j, int i, boolean z, boolean z2) {
        if (str == null || !str.matches("[A-HJ-NPR-Z0-9]{17}") || j <= 0 || i < 0 || i > 100) {
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.execSQL("INSERT OR REPLACE INTO samples VALUES(?,?,?,?,?)", new Object[]{str, Long.valueOf(j), Integer.valueOf(i), Integer.valueOf(z ? 1 : 0), Integer.valueOf(z2 ? 1 : 0)});
        writableDatabase.execSQL("DELETE FROM samples WHERE t < ?", new Object[]{Long.valueOf(System.currentTimeMillis() - 7776000000L)});
    }

    public String recentCurve(String str) {
        if (str == null || !str.matches("[A-HJ-NPR-Z0-9]{17}")) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT t,soc FROM (SELECT t,soc FROM samples WHERE vin=? AND trusted=1 AND t>=? ORDER BY t DESC LIMIT 36) ORDER BY t", new String[]{str, Long.toString(System.currentTimeMillis() - 172800000)});
        int iMax = -1;
        int i = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        int iMin = 101;
        while (cursorRawQuery.moveToNext()) {
            try {
                long j4 = cursorRawQuery.getLong(0);
                int i2 = cursorRawQuery.getInt(1);
                if (i2 >= 0 && i2 <= 100) {
                    if (i == 0) {
                        j = j4;
                    }
                    if (j3 != 0 && j4 - j3 > RangeEstimator.MAX_GAP_MS) {
                        sb.append(' ');
                    }
                    sb.append("▁▂▃▄▅▆▇█".charAt(Math.min(7, (i2 * 8) / 101)));
                    iMin = Math.min(iMin, i2);
                    iMax = Math.max(iMax, i2);
                    i++;
                    j2 = j4;
                    j3 = j2;
                }
            } catch (Throwable th) {
                if (cursorRawQuery == null) {
                    throw th;
                }
                try {
                    cursorRawQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        if (i == 0) {
            return null;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault());
        return sb.toString() + "  " + iMin + "–" + iMax + "%\n" + simpleDateFormat.format(new Date(j)) + " 至 " + simpleDateFormat.format(new Date(j2)) + "（" + i + "次云端返回；空格表示间隔超过15分钟）";
    }

    public RangeEstimator.Result estimate(String str, long j, long j2, double d) {
        if (str == null || str.length() != 17 || j <= 0 || j2 <= j) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = getReadableDatabase().rawQuery("SELECT t,soc,charging,trusted FROM samples WHERE vin=? AND t>=? AND t<=? ORDER BY t", new String[]{str, Long.toString(Math.max(0L, j - RangeEstimator.MAX_EDGE_MS)), Long.toString(RangeEstimator.MAX_EDGE_MS + j2)});
        while (cursorRawQuery.moveToNext()) {
            try {
                long j3 = cursorRawQuery.getLong(0);
                boolean z = true;
                int i = cursorRawQuery.getInt(1);
                if (cursorRawQuery.getInt(2) == 0) {
                    z = false;
                }
                if (cursorRawQuery.getInt(3) == 0) {
                    z = false;
                }
                arrayList.add(new RangeEstimator.Sample(j3, i, z, z));
            } catch (Throwable th) {
                if (cursorRawQuery == null) {
                    throw th;
                }
                try {
                    cursorRawQuery.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return RangeEstimator.estimate(j, j2, d, arrayList);
    }
}
