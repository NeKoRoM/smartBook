package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.i0 */
/* JADX INFO: loaded from: classes5.dex */
final class C18192i0 {

    /* JADX INFO: renamed from: x */
    static long f129880x = -1;

    /* JADX INFO: renamed from: b */
    private final SQLiteDatabase f129882b;

    /* JADX INFO: renamed from: d */
    private final SQLiteStatement f129884d;

    /* JADX INFO: renamed from: e */
    private final SQLiteStatement f129885e;

    /* JADX INFO: renamed from: f */
    private final SQLiteStatement f129886f;

    /* JADX INFO: renamed from: g */
    private final SQLiteStatement f129887g;

    /* JADX INFO: renamed from: h */
    private final SQLiteStatement f129888h;

    /* JADX INFO: renamed from: i */
    private final SQLiteStatement f129889i;

    /* JADX INFO: renamed from: j */
    private final SQLiteStatement f129890j;

    /* JADX INFO: renamed from: k */
    private final SQLiteStatement f129891k;

    /* JADX INFO: renamed from: l */
    private final SQLiteStatement f129892l;

    /* JADX INFO: renamed from: m */
    private final SQLiteStatement f129893m;

    /* JADX INFO: renamed from: n */
    private final SQLiteStatement f129894n;

    /* JADX INFO: renamed from: o */
    private final SQLiteStatement f129895o;

    /* JADX INFO: renamed from: p */
    private final SQLiteStatement f129896p;

    /* JADX INFO: renamed from: q */
    private final SQLiteStatement f129897q;

    /* JADX INFO: renamed from: r */
    private final SQLiteStatement f129898r;

    /* JADX INFO: renamed from: s */
    private final SQLiteStatement f129899s;

    /* JADX INFO: renamed from: t */
    private final SQLiteStatement f129900t;

    /* JADX INFO: renamed from: u */
    private final SQLiteStatement f129901u;

    /* JADX INFO: renamed from: v */
    private final SQLiteStatement f129902v;

    /* JADX INFO: renamed from: w */
    private final SQLiteStatement f129903w;

    /* JADX INFO: renamed from: a */
    private final String[] f129881a = new String[1];

    /* JADX INFO: renamed from: c */
    private final h f129883c = new h();

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.i0$a */
    static abstract class a implements Closeable {

        /* JADX INFO: renamed from: a */
        final Cursor f129904a;

        a(Cursor cursor) {
            this.f129904a = cursor;
        }

        /* JADX INFO: renamed from: a */
        final boolean m118644a() {
            return this.f129904a.moveToNext();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            try {
                this.f129904a.close();
            } catch (Throwable th) {
                C18276z0.m119119b("AbstractReader error: error while closing cursor", th);
            }
        }

        protected void finalize() throws Throwable {
            super.finalize();
            close();
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.i0$b */
    /* JADX INFO: loaded from: classes6.dex */
    static final class b extends a {
        b(Cursor cursor) {
            super(cursor);
        }

        /* JADX INFO: renamed from: b */
        String m118645b() {
            return this.f129904a.getString(1);
        }

        /* JADX INFO: renamed from: c */
        long m118646c() {
            return this.f129904a.getLong(0);
        }

        /* JADX INFO: renamed from: d */
        String m118647d() {
            return this.f129904a.getString(2);
        }

        /* JADX INFO: renamed from: e */
        String m118648e() {
            return this.f129904a.getString(3);
        }

        /* JADX INFO: renamed from: f */
        int m118649f() {
            return this.f129904a.getInt(4);
        }

        /* JADX INFO: renamed from: g */
        long m118650g() {
            return this.f129904a.getLong(5);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.i0$c */
    /* JADX INFO: loaded from: classes8.dex */
    static final class c extends a {
        c(Cursor cursor) {
            super(cursor);
        }

        /* JADX INFO: renamed from: b */
        byte[] m118651b() {
            return this.f129904a.getBlob(3);
        }

        /* JADX INFO: renamed from: c */
        long m118652c() {
            return this.f129904a.getLong(0);
        }

        /* JADX INFO: renamed from: d */
        long m118653d() {
            return this.f129904a.getLong(4);
        }

        /* JADX INFO: renamed from: e */
        long m118654e() {
            return this.f129904a.getLong(1);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.i0$d */
    /* JADX INFO: loaded from: classes10.dex */
    static final class d extends a {
        d(Cursor cursor) {
            super(cursor);
        }

        /* JADX INFO: renamed from: b */
        long m118655b() {
            return this.f129904a.getLong(1);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.i0$e */
    /* JADX INFO: loaded from: classes14.dex */
    static final class e extends a {
        e(Cursor cursor) {
            super(cursor);
        }

        /* JADX INFO: renamed from: b */
        String m118656b() {
            return this.f129904a.getString(1);
        }

        /* JADX INFO: renamed from: c */
        long m118657c() {
            return this.f129904a.getLong(0);
        }

        /* JADX INFO: renamed from: d */
        String m118658d() {
            return this.f129904a.getString(2);
        }

        /* JADX INFO: renamed from: e */
        long m118659e() {
            return this.f129904a.getLong(3);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.i0$f */
    /* JADX INFO: loaded from: classes2.dex */
    static final class f extends a {
        f(Cursor cursor) {
            super(cursor);
        }

        /* JADX INFO: renamed from: b */
        long m118660b() {
            return this.f129904a.getLong(0);
        }

        /* JADX INFO: renamed from: c */
        String m118661c() {
            return this.f129904a.getString(1);
        }

        /* JADX INFO: renamed from: d */
        long m118662d() {
            return this.f129904a.isNull(2) ? C18192i0.f129880x : this.f129904a.getLong(2);
        }

        /* JADX INFO: renamed from: e */
        long m118663e() {
            return this.f129904a.getLong(3);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.i0$g */
    static final class g extends a {
        g(Cursor cursor) {
            super(cursor);
        }

        /* JADX INFO: renamed from: b */
        long m118664b() {
            return this.f129904a.getLong(2);
        }

        /* JADX INFO: renamed from: c */
        long m118665c() {
            return this.f129904a.getLong(1);
        }

        /* JADX INFO: renamed from: d */
        boolean m118666d() {
            return this.f129904a.isNull(2);
        }
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.i0$h */
    /* JADX INFO: loaded from: classes.dex */
    static final class h implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a */
        long f129905a;

        /* JADX INFO: renamed from: b */
        byte[] f129906b;

        h() {
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            sQLiteQuery.bindLong(1, this.f129905a);
            sQLiteQuery.bindBlob(2, this.f129906b);
            return new SQLiteCursor(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    private C18192i0(SQLiteDatabase sQLiteDatabase) {
        this.f129882b = sQLiteDatabase;
        this.f129884d = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_events(type, major, body) VALUES (?, ?, ?)");
        this.f129885e = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_events_timestamps(eid, ts) VALUES (?, ?)");
        this.f129886f = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_sessions(name, ts_start) VALUES (?, ?)");
        this.f129887g = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_sessions_timestamps(sid, ts_start, ts_end) VALUES (?, ?, ?)");
        this.f129888h = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_params(key, value) VALUES (?, ?)");
        this.f129889i = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_raw_purchases(data, signature, ts) VALUES (?, ?, ?)");
        this.f129890j = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_huawei_appgallery_raw_purchases(data, signature, signature_algorithm, source, ts) VALUES (?, ?, ?, ?, ?)");
        this.f129891k = sQLiteDatabase.compileStatement("UPDATE table_events SET ts_skipped=?  WHERE id=?");
        this.f129892l = sQLiteDatabase.compileStatement("UPDATE table_sessions SET ts_start=?, ts_skipped=?  WHERE id=?");
        this.f129893m = sQLiteDatabase.compileStatement("UPDATE table_params SET value=?  WHERE key=?");
        this.f129894n = sQLiteDatabase.compileStatement("UPDATE table_sessions SET ts_skipped=0");
        this.f129895o = sQLiteDatabase.compileStatement("DELETE FROM table_events");
        this.f129899s = sQLiteDatabase.compileStatement("DELETE FROM table_events_timestamps WHERE rowid IN (SELECT rowid FROM table_events_timestamps WHERE eid=?  ORDER BY ts LIMIT ?)");
        this.f129896p = sQLiteDatabase.compileStatement("DELETE FROM table_events_timestamps");
        this.f129897q = sQLiteDatabase.compileStatement("DELETE FROM table_sessions WHERE ts_start IS NULL");
        this.f129900t = sQLiteDatabase.compileStatement("DELETE FROM table_sessions_timestamps WHERE rowid IN (SELECT rowid FROM table_sessions_timestamps WHERE sid=?  ORDER BY ts_start LIMIT ?)");
        this.f129898r = sQLiteDatabase.compileStatement("DELETE FROM table_sessions_timestamps");
        this.f129901u = sQLiteDatabase.compileStatement("DELETE FROM table_params WHERE key=?");
        this.f129902v = sQLiteDatabase.compileStatement("DELETE FROM table_raw_purchases WHERE id=?");
        this.f129903w = sQLiteDatabase.compileStatement("DELETE FROM table_huawei_appgallery_raw_purchases WHERE id=?");
    }

    /* JADX INFO: renamed from: a */
    static C18192i0 m118610a(String str, Context context) {
        try {
            String str2 = "mytracker_" + str + ".db";
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase(str2, 0, null);
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                C18276z0.m119118b("MyTrackerDatabase error: can't open database");
                return null;
            }
            if (sQLiteDatabaseOpenOrCreateDatabase.getVersion() != 9) {
                sQLiteDatabaseOpenOrCreateDatabase.close();
                context.deleteDatabase(str2);
                sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase(str2, 0, null);
                sQLiteDatabaseOpenOrCreateDatabase.setVersion(9);
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_events(id INTEGER PRIMARY KEY AUTOINCREMENT, type INTEGER NOT NULL, major INTEGER NOT NULL, body BLOB NOT NULL, ts_skipped INTEGER NOT NULL DEFAULT 0, UNIQUE(type, body))");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_eventsmajor ON table_events(major)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_events_timestamps(eid INTEGER NOT NULL, ts INTEGER NOT NULL)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_events_timestampseid ON table_events_timestamps(eid)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_params(key TEXT PRIMARY KEY, value INTEGER)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_paramskey ON table_params(key)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_sessions(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL UNIQUE, ts_start INTEGER, ts_skipped INTEGER NOT NULL DEFAULT 0)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_sessionsname ON table_sessions(name)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_sessions_timestamps(sid INTEGER NOT NULL, ts_start INTEGER NOT NULL, ts_end INTEGER)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_sessions_timestampssid ON table_sessions_timestamps(sid)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_raw_purchases(id INTEGER PRIMARY KEY AUTOINCREMENT, data TEXT NOT NULL, signature TEXT NOT NULL, ts INTEGER NOT NULL )");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_huawei_appgallery_raw_purchases(id INTEGER PRIMARY KEY AUTOINCREMENT, data TEXT NOT NULL, signature TEXT NOT NULL, signature_algorithm TEXT NOT NULL, source INTEGER NOT NULL, ts INTEGER NOT NULL )");
            }
            return new C18192i0(sQLiteDatabaseOpenOrCreateDatabase);
        } catch (Throwable th) {
            C18276z0.m119119b("MyTrackerDatabase error: exception occurred while initialization database", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    long m118611a(int i3, byte[] bArr, boolean z2) {
        this.f129884d.bindLong(1, i3);
        this.f129884d.bindLong(2, z2 ? 1L : 0L);
        this.f129884d.bindBlob(3, bArr);
        return this.f129884d.executeInsert();
    }

    /* JADX INFO: renamed from: a */
    long m118612a(long j3, long j4) {
        this.f129899s.bindLong(1, j3);
        this.f129899s.bindLong(2, j4);
        return this.f129899s.executeUpdateDelete();
    }

    /* JADX INFO: renamed from: a */
    long m118613a(long j3, byte[] bArr) {
        h hVar = this.f129883c;
        hVar.f129905a = j3;
        hVar.f129906b = bArr;
        Cursor cursorRawQueryWithFactory = this.f129882b.rawQueryWithFactory(hVar, "SELECT COUNT(*)  FROM table_events WHERE type=?  AND body=?", null, null);
        try {
            if (!cursorRawQueryWithFactory.moveToNext()) {
                cursorRawQueryWithFactory.close();
                return 0L;
            }
            long j4 = cursorRawQueryWithFactory.getLong(0);
            cursorRawQueryWithFactory.close();
            return j4;
        } catch (Throwable th) {
            if (cursorRawQueryWithFactory != null) {
                try {
                    cursorRawQueryWithFactory.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    long m118614a(String str, long j3) {
        this.f129886f.bindString(1, str);
        this.f129886f.bindLong(2, j3);
        return this.f129886f.executeInsert();
    }

    /* JADX INFO: renamed from: a */
    long m118615a(String str, String str2, long j3) {
        this.f129889i.bindString(1, str);
        this.f129889i.bindString(2, str2);
        this.f129889i.bindLong(3, j3);
        return this.f129889i.executeInsert();
    }

    /* JADX INFO: renamed from: a */
    long m118616a(String str, String str2, String str3, int i3, long j3) {
        this.f129890j.bindString(1, str);
        this.f129890j.bindString(2, str2);
        this.f129890j.bindString(3, str3);
        this.f129890j.bindLong(4, i3);
        this.f129890j.bindLong(5, j3);
        return this.f129890j.executeInsert();
    }

    /* JADX INFO: renamed from: a */
    f m118617a(String str) {
        String[] strArr = this.f129881a;
        strArr[0] = str;
        return new f(this.f129882b.rawQuery("SELECT id, name, ts_start, ts_skipped FROM table_sessions WHERE name=?  LIMIT 1", strArr));
    }

    /* JADX INFO: renamed from: a */
    void m118618a() {
        this.f129894n.execute();
    }

    /* JADX INFO: renamed from: a */
    void m118619a(long j3) {
        this.f129903w.bindLong(1, j3);
        this.f129903w.execute();
    }

    /* JADX INFO: renamed from: a */
    void m118620a(long j3, long j4, long j5) {
        if (j4 != f129880x) {
            this.f129892l.bindLong(1, j4);
        } else {
            this.f129892l.bindNull(1);
        }
        this.f129892l.bindLong(2, j5);
        this.f129892l.bindLong(3, j3);
        this.f129892l.execute();
    }

    /* JADX INFO: renamed from: a */
    void m118621a(long j3, long j4, boolean z2, long j5) {
        this.f129887g.bindLong(1, j3);
        this.f129887g.bindLong(2, j4);
        SQLiteStatement sQLiteStatement = this.f129887g;
        if (z2) {
            sQLiteStatement.bindNull(3);
        } else {
            sQLiteStatement.bindLong(3, j5);
        }
        this.f129887g.execute();
    }

    /* JADX INFO: renamed from: a */
    void m118622a(String str, Long l2) {
        SQLiteStatement sQLiteStatement;
        if (l2 == null) {
            this.f129901u.bindString(1, str);
            sQLiteStatement = this.f129901u;
        } else {
            long jLongValue = l2.longValue();
            this.f129888h.bindString(1, str);
            this.f129888h.bindLong(2, jLongValue);
            if (this.f129888h.executeInsert() != f129880x) {
                return;
            }
            this.f129893m.bindLong(1, jLongValue);
            this.f129893m.bindString(2, str);
            sQLiteStatement = this.f129893m;
        }
        sQLiteStatement.execute();
    }

    /* JADX INFO: renamed from: b */
    long m118623b(long j3, long j4) {
        this.f129900t.bindLong(1, j3);
        this.f129900t.bindLong(2, j4);
        return this.f129900t.executeUpdateDelete();
    }

    /* JADX INFO: renamed from: b */
    c m118624b(long j3, byte[] bArr) {
        h hVar = this.f129883c;
        hVar.f129905a = j3;
        hVar.f129906b = bArr;
        return new c(this.f129882b.rawQueryWithFactory(hVar, "SELECT id, type, major, body, ts_skipped FROM table_events WHERE type=?  AND body=?  LIMIT 1", null, null));
    }

    /* JADX INFO: renamed from: b */
    Long m118625b(String str) {
        String[] strArr = this.f129881a;
        strArr[0] = str;
        Cursor cursorRawQuery = this.f129882b.rawQuery("SELECT value FROM table_params WHERE key=?", strArr);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return null;
            }
            Long lValueOf = Long.valueOf(cursorRawQuery.getLong(0));
            cursorRawQuery.close();
            return lValueOf;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    void m118626b() {
        this.f129895o.execute();
    }

    /* JADX INFO: renamed from: b */
    void m118627b(long j3) {
        this.f129902v.bindLong(1, j3);
        this.f129902v.execute();
    }

    /* JADX INFO: renamed from: c */
    long m118628c(long j3) {
        this.f129881a[0] = String.valueOf(j3);
        Cursor cursorRawQuery = this.f129882b.rawQuery("SELECT COUNT(*) FROM table_events_timestamps WHERE eid=?", this.f129881a);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j4 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j4;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    void m118629c() {
        this.f129896p.execute();
    }

    /* JADX INFO: renamed from: c */
    void m118630c(long j3, long j4) {
        this.f129885e.bindLong(1, j3);
        this.f129885e.bindLong(2, j4);
        this.f129885e.execute();
    }

    /* JADX INFO: renamed from: d */
    d m118631d(long j3) {
        this.f129881a[0] = String.valueOf(j3);
        return new d(this.f129882b.rawQuery("SELECT eid, ts FROM table_events_timestamps WHERE eid=?", this.f129881a));
    }

    /* JADX INFO: renamed from: d */
    void m118632d() {
        this.f129897q.execute();
    }

    /* JADX INFO: renamed from: d */
    void m118633d(long j3, long j4) {
        this.f129891k.bindLong(1, j4);
        this.f129891k.bindLong(2, j3);
        this.f129891k.execute();
    }

    /* JADX INFO: renamed from: e */
    long m118634e(long j3) {
        this.f129881a[0] = String.valueOf(j3);
        Cursor cursorRawQuery = this.f129882b.rawQuery("SELECT COUNT(*)  FROM table_events WHERE type=?", this.f129881a);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j4 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j4;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    void m118635e() {
        this.f129898r.execute();
    }

    /* JADX INFO: renamed from: f */
    long m118636f() {
        Cursor cursorRawQuery = this.f129882b.rawQuery("SELECT COUNT(*) FROM table_huawei_appgallery_raw_purchases", null);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j3 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j3;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    long m118637f(long j3) {
        this.f129881a[0] = String.valueOf(j3);
        Cursor cursorRawQuery = this.f129882b.rawQuery("SELECT COUNT(*) FROM table_sessions_timestamps WHERE sid=?", this.f129881a);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j4 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j4;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    b m118638g() {
        return new b(this.f129882b.rawQuery("SELECT id, data, signature, signature_algorithm, source, ts FROM table_huawei_appgallery_raw_purchases", null));
    }

    /* JADX INFO: renamed from: g */
    g m118639g(long j3) {
        this.f129881a[0] = String.valueOf(j3);
        return new g(this.f129882b.rawQuery("SELECT sid, ts_start, ts_end FROM table_sessions_timestamps WHERE sid=?", this.f129881a));
    }

    /* JADX INFO: renamed from: h */
    c m118640h() {
        return new c(this.f129882b.rawQuery("SELECT id, type, major, body, ts_skipped FROM table_events", null));
    }

    /* JADX INFO: renamed from: i */
    long m118641i() {
        Cursor cursorRawQuery = this.f129882b.rawQuery("SELECT COUNT(*) FROM table_raw_purchases", null);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j3 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j3;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    e m118642j() {
        return new e(this.f129882b.rawQuery("SELECT id, data, signature, ts FROM table_raw_purchases", null));
    }

    /* JADX INFO: renamed from: k */
    long m118643k() {
        Cursor cursorRawQuery = this.f129882b.rawQuery("SELECT COUNT(*)  FROM table_events WHERE major=1", null);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j3 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j3;
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
