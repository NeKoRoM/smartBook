package com.dynatrace.android.agent.p191db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import com.kursx.smartbook.p211db.model.BaseEntity;

/* JADX INFO: loaded from: classes6.dex */
public class ParmDbHelper extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b */
    private static final String f68808b = Global.f68522a + "ParmDbHelper";

    /* JADX INFO: renamed from: c */
    private static final String f68809c = String.format("create table %s (%s integer primary key autoincrement,%s integer not null,%s integer not null);", "parm", BaseEntity.f107935ID, "visitorid", "sessionid");

    public ParmDbHelper(Context context) {
        super(context, "DTXDbP", (SQLiteDatabase.CursorFactory) null, 1);
    }

    /* JADX INFO: renamed from: b */
    private void m61368b(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61512u(f68808b, "could not delete table " + str, e3);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private Long m61369c(String str) {
        Cursor cursorQuery = getReadableDatabase().query(true, "parm", new String[]{str}, "_id=1", null, null, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        Long lValueOf = cursorQuery.moveToFirst() ? Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(str))) : null;
        cursorQuery.close();
        return lValueOf;
    }

    /* JADX INFO: renamed from: g */
    private void m61370g(SQLiteDatabase sQLiteDatabase, int i3, int i4, String str) {
        if (Global.f68523b) {
            Utility.m61509r(f68808b, String.format("%s Db.Table(%s.%s) from version %s to %s.", str, "DTXDbP", "parm", Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        m61368b(sQLiteDatabase, "parm");
        onCreate(sQLiteDatabase);
    }

    /* JADX INFO: renamed from: a */
    public long m61371a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("visitorid", (Integer) 0);
        contentValues.put("sessionid", (Integer) 0);
        return getWritableDatabase().insert("parm", null, contentValues);
    }

    /* JADX INFO: renamed from: d */
    public Long m61372d() {
        return m61369c("sessionid");
    }

    /* JADX INFO: renamed from: e */
    public Long m61373e() {
        return m61369c("visitorid");
    }

    /* JADX INFO: renamed from: h */
    public boolean m61374h() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("visitorid", (Integer) 0);
        contentValues.put("sessionid", (Integer) 0);
        return getWritableDatabase().update("parm", contentValues, "_id=1", null) > 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m61375i(long j3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("sessionid", Long.valueOf(j3));
        return getWritableDatabase().update("parm", contentValues, "_id=1", null) > 0;
    }

    /* JADX INFO: renamed from: j */
    public boolean m61376j(long j3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("visitorid", Long.valueOf(j3));
        return getWritableDatabase().update("parm", contentValues, "_id=1", null) > 0;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (Global.f68523b) {
            Utility.m61509r(f68808b, String.format("Creating Db.Table(%s.%s)", "DTXDbP", "parm"));
        }
        sQLiteDatabase.execSQL(f68809c);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        m61370g(sQLiteDatabase, i3, i4, "Downgrading");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        m61370g(sQLiteDatabase, i3, i4, "Upgrading");
    }
}
