package com.apm.insight.p025e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.C3944i;
import com.apm.insight.p025e.p026a.C3922a;
import com.apm.insight.p025e.p027b.C3925b;
import com.apm.insight.p034l.C3981p;

/* JADX INFO: renamed from: com.apm.insight.e.a */
/* JADX INFO: loaded from: classes5.dex */
public class C3921a {

    /* JADX INFO: renamed from: a */
    private static volatile C3921a f52024a;

    /* JADX INFO: renamed from: b */
    private C3925b f52025b;

    /* JADX INFO: renamed from: c */
    private SQLiteDatabase f52026c;

    private C3921a() {
    }

    /* JADX INFO: renamed from: a */
    public static C3921a m44544a() {
        if (f52024a == null) {
            synchronized (C3921a.class) {
                try {
                    if (f52024a == null) {
                        f52024a = new C3921a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f52024a;
    }

    /* JADX INFO: renamed from: b */
    private void m44545b() {
        if (this.f52025b == null) {
            m44546a(C3944i.m44756g());
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m44546a(Context context) {
        try {
            this.f52026c = new C3923b(context).getWritableDatabase();
        } catch (Throwable th) {
            C3981p.m45048b(th);
        }
        this.f52025b = new C3925b();
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m44547a(C3922a c3922a) {
        m44545b();
        C3925b c3925b = this.f52025b;
        if (c3925b != null) {
            c3925b.mo44553a(this.f52026c, c3922a);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m44548a(String str) {
        m44545b();
        C3925b c3925b = this.f52025b;
        if (c3925b == null) {
            return false;
        }
        return c3925b.m44554a(this.f52026c, str);
    }
}
