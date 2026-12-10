package com.google.android.exoplayer2.upstream.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class CacheFileMetadataIndex {

    /* JADX INFO: renamed from: c */
    private static final String[] f80276c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a */
    private final DatabaseProvider f80277a;

    /* JADX INFO: renamed from: b */
    private String f80278b;

    /* JADX INFO: renamed from: a */
    private static void m73444a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    /* JADX INFO: renamed from: c */
    private Cursor m73445c() {
        Assertions.m73586e(this.f80278b);
        return this.f80277a.getReadableDatabase().query(this.f80278b, f80276c, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: d */
    private static String m73446d(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    /* JADX INFO: renamed from: b */
    public Map m73447b() throws DatabaseIOException {
        try {
            Cursor cursorM73445c = m73445c();
            try {
                HashMap map = new HashMap(cursorM73445c.getCount());
                while (cursorM73445c.moveToNext()) {
                    map.put((String) Assertions.m73586e(cursorM73445c.getString(0)), new CacheFileMetadata(cursorM73445c.getLong(1), cursorM73445c.getLong(2)));
                }
                cursorM73445c.close();
                return map;
            } catch (Throwable th) {
                if (cursorM73445c != null) {
                    try {
                        cursorM73445c.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m73448e(long j3) throws DatabaseIOException {
        try {
            String hexString = Long.toHexString(j3);
            this.f80278b = m73446d(hexString);
            if (VersionTable.m69039b(this.f80277a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f80277a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.m69041d(writableDatabase, 2, hexString, 1);
                    m73444a(writableDatabase, this.f80278b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f80278b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m73449f(String str) throws DatabaseIOException {
        Assertions.m73586e(this.f80278b);
        try {
            this.f80277a.getWritableDatabase().delete(this.f80278b, "name = ?", new String[]{str});
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m73450g(Set set) throws DatabaseIOException {
        Assertions.m73586e(this.f80278b);
        try {
            SQLiteDatabase writableDatabase = this.f80277a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f80278b, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m73451h(String str, long j3, long j4) throws DatabaseIOException {
        Assertions.m73586e(this.f80278b);
        try {
            SQLiteDatabase writableDatabase = this.f80277a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j3));
            contentValues.put("last_touch_timestamp", Long.valueOf(j4));
            writableDatabase.replaceOrThrow(this.f80278b, null, contentValues);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }
}
