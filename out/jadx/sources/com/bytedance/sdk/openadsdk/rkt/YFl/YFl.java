package com.bytedance.sdk.openadsdk.rkt.YFl;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.bytedance.sdk.component.utils.YoT;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public class YFl extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: Sg */
    private static volatile YFl f67381Sg;
    final Context YFl;

    private YFl(Context context) {
        super(context, "pag_monitor.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.YFl = context;
    }

    /* JADX INFO: renamed from: Sg */
    public static SQLiteDatabase m60007Sg() {
        try {
            YFl yFlM60009tN = m60009tN();
            if (yFlM60009tN == null) {
                return null;
            }
            SQLiteDatabase readableDatabase = yFlM60009tN.getReadableDatabase();
            if (readableDatabase.isOpen()) {
                return readableDatabase;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private ArrayList<String> m60008Sg(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                cursorRawQuery.close();
            }
        } catch (Exception e3) {
            YoT.YFl("MonitorSQLiteOpenHelper", e3.getMessage());
        }
        return arrayList;
    }

    public static SQLiteDatabase YFl() {
        try {
            YFl yFlM60009tN = m60009tN();
            if (yFlM60009tN == null) {
                return null;
            }
            SQLiteDatabase writableDatabase = yFlM60009tN.getWritableDatabase();
            if (writableDatabase.isOpen()) {
                return writableDatabase;
            }
            return null;
        } catch (Throwable th) {
            Log.i("MonitorSQLiteOpenHelper", th.getMessage());
            return null;
        }
    }

    private void YFl(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayListM60008Sg = m60008Sg(sQLiteDatabase);
        if (arrayListM60008Sg == null || arrayListM60008Sg.size() <= 0) {
            return;
        }
        Iterator<String> it = arrayListM60008Sg.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    /* JADX INFO: renamed from: tN */
    private static YFl m60009tN() {
        if (f67381Sg == null) {
            synchronized (YFl.class) {
                try {
                    if (f67381Sg == null) {
                        f67381Sg = new YFl(com.bytedance.sdk.openadsdk.rkt.YFl.YFl());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f67381Sg;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(new StringBuilder("CREATE TABLE IF NOT EXISTS monitor_table (_id INTEGER PRIMARY KEY AUTOINCREMENT,sdk_version TEXT ,scene TEXT ,start_count INTEGER default 0 , success_count INTEGER default 0  , fail_count INTEGER default 0  , rit TEXT  , tag TEXT  , label TEXT  , timestamp INTEGER default 0 ,mediation TEXT  , is_init INTEGER , extra TEXT )").toString());
        } catch (Throwable th) {
            Log.e("MonitorSQLiteOpenHelper", th.getMessage());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        try {
            if (i3 <= i4) {
                onCreate(sQLiteDatabase);
            } else {
                YFl(sQLiteDatabase);
                onCreate(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
    }
}
