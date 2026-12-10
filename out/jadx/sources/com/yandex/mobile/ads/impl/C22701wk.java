package com.yandex.mobile.ads.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.WorkerThread;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wk */
/* JADX INFO: loaded from: classes6.dex */
final class C22701wk {

    /* JADX INFO: renamed from: c */
    private static final String[] f160564c = {"name", "length", "last_touch_timestamp"};

    /* JADX INFO: renamed from: a */
    private final InterfaceC22020lt f160565a;

    /* JADX INFO: renamed from: b */
    private String f160566b;

    public C22701wk(s20 s20Var) {
        this.f160565a = s20Var;
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final HashMap m142454a() throws C21954kt {
        try {
            this.f160566b.getClass();
            Cursor cursorQuery = this.f160565a.getReadableDatabase().query(this.f160566b, f160564c, null, null, null, null, null);
            try {
                HashMap map = new HashMap(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    string.getClass();
                    map.put(string, new C22632vk(cursorQuery.getLong(1), cursorQuery.getLong(2)));
                }
                cursorQuery.close();
                return map;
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
        } catch (Throwable th3) {
            throw new C21954kt(th3);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m142455a(long j3) throws C21954kt {
        try {
            String hexString = Long.toHexString(j3);
            this.f160566b = "ExoPlayerCacheFileMetadata" + hexString;
            if (s32.m140609a(this.f160565a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = this.f160565a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    s32.m140610a(writableDatabase, 2, hexString, 1);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f160566b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f160566b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m142456a(String str) throws C21954kt {
        this.f160566b.getClass();
        try {
            this.f160565a.getWritableDatabase().delete(this.f160566b, "name = ?", new String[]{str});
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m142457a(String str, long j3, long j4) throws C21954kt {
        this.f160566b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f160565a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j3));
            contentValues.put("last_touch_timestamp", Long.valueOf(j4));
            writableDatabase.replaceOrThrow(this.f160566b, null, contentValues);
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public final void m142458a(Set<String> set) throws C21954kt {
        this.f160566b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f160565a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f160566b, "name = ?", new String[]{it.next()});
                }
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (Throwable th) {
            throw new C21954kt(th);
        }
    }
}
