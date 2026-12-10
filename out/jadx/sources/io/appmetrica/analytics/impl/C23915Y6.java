package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import io.appmetrica.analytics.coreapi.internal.p386db.DatabaseScript;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.Closeable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y6 */
/* JADX INFO: loaded from: classes2.dex */
public final class C23915Y6 extends SQLiteOpenHelper implements Closeable {

    /* JADX INFO: renamed from: a */
    public final String f164193a;

    /* JADX INFO: renamed from: b */
    public final PublicLogger f164194b;

    /* JADX INFO: renamed from: c */
    public final C24140gm f164195c;

    public C23915Y6(Context context, String str, C24140gm c24140gm, PublicLogger publicLogger) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, AbstractC23385C5.f163049b);
        this.f164195c = c24140gm;
        this.f164193a = str;
        this.f164194b = publicLogger;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (Throwable th) {
            this.f164194b.error(th, "Could not get readable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.f164193a);
            C24110fj c24110fj = AbstractC23472Fi.f163245a;
            c24110fj.getClass();
            c24110fj.m145146a(new C24083ej("db_read_error", th));
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Throwable th) {
            this.f164194b.error(th, "Could not get writable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.f164193a);
            C24110fj c24110fj = AbstractC23472Fi.f163245a;
            c24110fj.getClass();
            c24110fj.m145146a(new C24083ej("db_write_error", th));
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f164195c.f164923a.runScript(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        C24140gm c24140gm = this.f164195c;
        if (i3 <= i4) {
            c24140gm.getClass();
            return;
        }
        try {
            c24140gm.f164924b.runScript(sQLiteDatabase);
        } catch (Throwable unused) {
        }
        try {
            c24140gm.f164923a.runScript(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        C24140gm c24140gm = this.f164195c;
        c24140gm.getClass();
        try {
            C24167hm c24167hm = c24140gm.f164926d;
            if (c24167hm == null || c24167hm.m145259a(sQLiteDatabase)) {
                return;
            }
            try {
                c24140gm.f164924b.runScript(sQLiteDatabase);
            } catch (Throwable unused) {
            }
            c24140gm.f164923a.runScript(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i3, int i4) {
        boolean z2;
        C24140gm c24140gm = this.f164195c;
        c24140gm.getClass();
        if (i4 > i3) {
            for (int i5 = i3 + 1; i5 <= i4; i5++) {
                try {
                    Collection collection = (Collection) c24140gm.f164925c.f165318a.get(Integer.valueOf(i5));
                    if (collection != null) {
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            ((DatabaseScript) it.next()).runScript(sQLiteDatabase);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 || (!c24140gm.f164926d.m145259a(sQLiteDatabase))) {
            try {
                c24140gm.f164924b.runScript(sQLiteDatabase);
            } catch (Throwable unused2) {
            }
            try {
                c24140gm.f164923a.runScript(sQLiteDatabase);
            } catch (Throwable unused3) {
            }
        }
    }
}
