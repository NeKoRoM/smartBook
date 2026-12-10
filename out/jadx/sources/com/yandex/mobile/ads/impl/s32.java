package com.yandex.mobile.ads.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes14.dex */
public final class s32 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f158188a = 0;

    static {
        b30.m134178a("goog.exo.database");
    }

    /* JADX INFO: renamed from: a */
    public static int m140609a(SQLiteDatabase sQLiteDatabase, int i3, String str) throws C21954kt {
        try {
            if (!u12.m141299a(sQLiteDatabase, "ExoPlayerVersions")) {
                return -1;
            }
            Cursor cursorQuery = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", new String[]{Integer.toString(i3), str}, null, null, null);
            try {
                if (cursorQuery.getCount() == 0) {
                    cursorQuery.close();
                    return -1;
                }
                cursorQuery.moveToNext();
                int i4 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i4;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
            throw new C21954kt(e);
        } catch (SQLException e3) {
            throw new C21954kt(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m140610a(SQLiteDatabase sQLiteDatabase, int i3, String str, int i4) throws C21954kt {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i3));
            contentValues.put("instance_uid", str);
            contentValues.put("version", Integer.valueOf(i4));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e3) {
            throw new C21954kt(e3);
        }
    }
}
