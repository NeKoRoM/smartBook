package com.google.android.exoplayer2.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class VersionTable {
    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.database");
    }

    /* JADX INFO: renamed from: a */
    private static String[] m69038a(int i3, String str) {
        return new String[]{Integer.toString(i3), str};
    }

    /* JADX INFO: renamed from: b */
    public static int m69039b(SQLiteDatabase sQLiteDatabase, int i3, String str) throws DatabaseIOException {
        try {
            if (!Util.m74008Z0(sQLiteDatabase, "ExoPlayerVersions")) {
                return -1;
            }
            Cursor cursorQuery = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", m69038a(i3, str), null, null, null);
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
            throw new DatabaseIOException(e);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m69040c(SQLiteDatabase sQLiteDatabase, int i3, String str) throws DatabaseIOException {
        try {
            if (Util.m74008Z0(sQLiteDatabase, "ExoPlayerVersions")) {
                sQLiteDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", m69038a(i3, str));
            }
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m69041d(SQLiteDatabase sQLiteDatabase, int i3, String str, int i4) throws DatabaseIOException {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i3));
            contentValues.put("instance_uid", str);
            contentValues.put("version", Integer.valueOf(i4));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }
}
