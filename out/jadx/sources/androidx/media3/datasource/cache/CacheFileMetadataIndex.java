package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.media3.common.util.Assertions;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.VersionTable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
final class CacheFileMetadataIndex {

    /* JADX INFO: renamed from: c */
    private static final String[] f40239c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a */
    private final DatabaseProvider f40240a;

    /* JADX INFO: renamed from: b */
    private String f40241b;

    /* JADX INFO: renamed from: a */
    private static void m33232a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    /* JADX INFO: renamed from: c */
    private Cursor m33233c() {
        Assertions.m32644e(this.f40241b);
        return this.f40240a.getReadableDatabase().query(this.f40241b, f40239c, null, null, null, null, null);
    }

    /* JADX INFO: renamed from: d */
    private static String m33234d(String str) {
        return "ExoPlayerCacheFileMetadata" + str;
    }

    /* JADX INFO: renamed from: b */
    public Map m33235b() throws DatabaseIOException {
        try {
            Cursor cursorM33233c = m33233c();
            try {
                HashMap map = new HashMap(cursorM33233c.getCount());
                while (cursorM33233c.moveToNext()) {
                    map.put((String) Assertions.m32644e(cursorM33233c.getString(0)), new CacheFileMetadata(cursorM33233c.getLong(1), cursorM33233c.getLong(2)));
                }
                cursorM33233c.close();
                return map;
            } catch (Throwable th) {
                if (cursorM33233c != null) {
                    try {
                        cursorM33233c.close();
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
    public void m33236e(long j3) throws DatabaseIOException {
        try {
            String hexString = Long.toHexString(j3);
            this.f40241b = m33234d(hexString);
            if (VersionTable.m33102b(this.f40240a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f40240a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.m33104d(writableDatabase, 2, hexString, 1);
                    m33232a(writableDatabase, this.f40241b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f40241b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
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
    public void m33237f(String str) throws DatabaseIOException {
        Assertions.m32644e(this.f40241b);
        try {
            this.f40240a.getWritableDatabase().delete(this.f40241b, "name = ?", new String[]{str});
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m33238g(Set set) throws DatabaseIOException {
        Assertions.m32644e(this.f40241b);
        try {
            SQLiteDatabase writableDatabase = this.f40240a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f40241b, "name = ?", new String[]{(String) it.next()});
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
    public void m33239h(String str, long j3, long j4) throws DatabaseIOException {
        Assertions.m32644e(this.f40241b);
        try {
            SQLiteDatabase writableDatabase = this.f40240a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j3));
            contentValues.put("last_touch_timestamp", Long.valueOf(j4));
            writableDatabase.replaceOrThrow(this.f40241b, null, contentValues);
        } catch (SQLException e3) {
            throw new DatabaseIOException(e3);
        }
    }
}
