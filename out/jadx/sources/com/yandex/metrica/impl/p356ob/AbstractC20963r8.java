package com.yandex.metrica.impl.p356ob;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r8 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20963r8 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21098w8 f148560a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20027H8 f148561b;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final ContentValues f148565f = new ContentValues();

    /* JADX INFO: renamed from: c */
    @NonNull
    private final AtomicLong f148562c = new AtomicLong(m132868d());

    /* JADX INFO: renamed from: d */
    @NonNull
    private final AtomicLong f148563d = new AtomicLong(m132869a(Long.MAX_VALUE));

    /* JADX INFO: renamed from: e */
    @NonNull
    private final AtomicLong f148564e = new AtomicLong(mo130025a());

    AbstractC20963r8(@NonNull C21098w8 c21098w8, @NonNull C20027H8 c20027h8) {
        this.f148560a = c21098w8;
        this.f148561b = c20027h8;
    }

    /* JADX INFO: renamed from: d */
    private long m132868d() {
        try {
            SQLiteDatabase readableDatabase = this.f148560a.getReadableDatabase();
            if (readableDatabase != null) {
                return C20711i.m132245a(readableDatabase, mo130027e());
            }
            return 0L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract long mo130025a();

    /* JADX INFO: renamed from: a */
    public long m132869a(long j3) {
        String str = String.format(Locale.US, "Select min(%s) from %s", "timestamp", mo130027e());
        Cursor cursorRawQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.f148560a.getReadableDatabase();
            if (readableDatabase != null) {
                cursorRawQuery = readableDatabase.rawQuery(str, null);
                if (cursorRawQuery.moveToFirst()) {
                    long j4 = cursorRawQuery.getLong(0);
                    if (j4 != 0) {
                        j3 = j4;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        C20345U2.m131413a(cursorRawQuery);
        return j3;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public synchronized Map<Long, String> m132870a(int i3) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = new LinkedHashMap();
        Cursor cursorQuery = null;
        try {
            SQLiteDatabase readableDatabase = this.f148560a.getReadableDatabase();
            if (readableDatabase != null) {
                cursorQuery = readableDatabase.query(mo130027e(), new String[]{"incremental_id", "data"}, null, null, null, null, "incremental_id ASC", String.valueOf(i3));
                while (cursorQuery.moveToNext()) {
                    this.f148565f.clear();
                    try {
                        C20711i.m132251a(cursorQuery, this.f148565f);
                    } catch (Throwable unused) {
                    }
                    Long asLong = this.f148565f.getAsLong("incremental_id");
                    String asString = this.f148565f.getAsString("data");
                    if (asLong != null && asString != null) {
                        linkedHashMap.put(asLong, asString);
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        C20345U2.m131413a(cursorQuery);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132871a(long j3, String str) {
        try {
            SQLiteDatabase writableDatabase = this.f148560a.getWritableDatabase();
            if (writableDatabase != null) {
                this.f148565f.clear();
                this.f148565f.put("incremental_id", Long.valueOf(this.f148564e.get() + 1));
                this.f148565f.put("timestamp", Long.valueOf(j3));
                this.f148565f.put("data", str);
                if (writableDatabase.insert(mo130027e(), null, this.f148565f) != -1) {
                    this.f148562c.incrementAndGet();
                    this.f148564e.incrementAndGet();
                    mo130026b(this.f148564e.get());
                    if (this.f148563d.get() > j3) {
                        this.f148563d.set(j3);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized int m132872b(int i3) {
        int iDelete = 0;
        synchronized (this) {
            if (i3 < 1) {
                return 0;
            }
            String str = String.format(Locale.US, "%1$s <= (select max(%1$s) from (select %1$s from %2$s order by %1$s limit ?))", "incremental_id", mo130027e());
            try {
                SQLiteDatabase writableDatabase = this.f148560a.getWritableDatabase();
                if (writableDatabase != null && (iDelete = writableDatabase.delete(mo130027e(), str, new String[]{String.valueOf(i3)})) > 0) {
                    this.f148562c.getAndAdd(-iDelete);
                    this.f148563d.set(m132869a(Long.MAX_VALUE));
                }
            } catch (Throwable unused) {
            }
            return iDelete;
        }
    }

    /* JADX INFO: renamed from: b */
    public long m132873b() {
        return this.f148563d.get();
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo130026b(long j3);

    /* JADX INFO: renamed from: c */
    public synchronized int m132874c(long j3) {
        int iDelete = 0;
        synchronized (this) {
            String str = String.format(Locale.US, "%s <= ?", "incremental_id");
            try {
                SQLiteDatabase writableDatabase = this.f148560a.getWritableDatabase();
                if (writableDatabase != null && (iDelete = writableDatabase.delete(mo130027e(), str, new String[]{String.valueOf(j3)})) > 0) {
                    this.f148562c.getAndAdd(-iDelete);
                    this.f148563d.set(m132869a(Long.MAX_VALUE));
                }
            } catch (Throwable unused) {
            }
        }
        return iDelete;
    }

    /* JADX INFO: renamed from: c */
    public long m132875c() {
        return this.f148562c.get();
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo130027e();

    @NonNull
    /* JADX INFO: renamed from: f */
    C20027H8 m132876f() {
        return this.f148561b;
    }
}
