package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.K6 */
/* JADX INFO: loaded from: classes5.dex */
public final class C23580K6 extends InterruptionSafeThread {

    /* JADX INFO: renamed from: a */
    public final C24123g5 f163483a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23604L6 f163484b;

    public C23580K6(C23604L6 c23604l6, C24123g5 c24123g5) {
        this.f163484b = c23604l6;
        this.f163483a = c24123g5;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144296a(ArrayList arrayList) {
        try {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ContentValues contentValues = (ContentValues) it.next();
                this.f163484b.getClass();
                Integer asInteger = contentValues.getAsInteger("type");
                asInteger.intValue();
                arrayList2.add(asInteger);
            }
            Iterator it2 = this.f163484b.f163537j.iterator();
            while (it2.hasNext()) {
                ((InterfaceC23678O8) it2.next()).mo144058a(arrayList2);
            }
            this.f163483a.f164853q.m145614b();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList<ContentValues> arrayList;
        while (isRunning()) {
            try {
                synchronized (this) {
                    try {
                        if (C23604L6.m144330a(this.f163484b)) {
                            wait();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable unused) {
                stopRunning();
            }
            synchronized (this.f163484b.f163532e) {
                arrayList = new ArrayList(this.f163484b.f163533f);
                this.f163484b.f163533f.clear();
            }
            C23604L6 c23604l6 = this.f163484b;
            c23604l6.getClass();
            if (!arrayList.isEmpty()) {
                c23604l6.f163529b.lock();
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase writableDatabase = c23604l6.f163530c.getWritableDatabase();
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.beginTransaction();
                            for (ContentValues contentValues : arrayList) {
                                writableDatabase.insertOrThrow("events", null, contentValues);
                                c23604l6.f163536i.incrementAndGet();
                                c23604l6.m144339a(contentValues, "Event saved to db");
                            }
                            writableDatabase.setTransactionSuccessful();
                            c23604l6.f163536i.get();
                        } catch (Throwable unused2) {
                            sQLiteDatabase = writableDatabase;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                            }
                        }
                    }
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable unused3) {
                        }
                    }
                } catch (Throwable unused4) {
                }
                c23604l6.f163529b.unlock();
            }
            m144296a(arrayList);
        }
    }
}
