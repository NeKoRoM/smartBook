package com.apm.insight.p033k;

import android.content.Context;
import com.apm.insight.C3944i;
import com.apm.insight.entity.C3927b;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.p022b.C3909g;
import com.apm.insight.p032j.C3951d;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3980o;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.C4029s;

/* JADX INFO: renamed from: com.apm.insight.k.i */
/* JADX INFO: loaded from: classes12.dex */
public final class RunnableC3961i implements Runnable {

    /* JADX INFO: renamed from: a */
    private Context f52219a;

    private RunnableC3961i(Context context) {
        this.f52219a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m44870a(Context context) {
        m44871a(context, 0);
    }

    /* JADX INFO: renamed from: a */
    public static void m44871a(Context context, int i3) {
        C4026p.m45415b().m45467a(new RunnableC3961i(context), i3);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44872a() {
        return C3954b.m44795a().m44818c() || !C3966a.m44901b(C3944i.m44756g());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C3909g.m44477a(this.f52219a).m44479a().m44455f();
        } catch (Throwable unused) {
        }
        try {
            if (C3966a.m44901b(this.f52219a)) {
                C3954b.m44795a().m44816a(C3980o.m45039b(this.f52219a));
            } else {
                NativeImpl.m45137i();
            }
            C4029s.m45427a().m45438a(C3944i.m44736a().m45318b(), C3927b.m44626b());
            if (C4026p.m45415b().m45464a() == null) {
            }
        } catch (Throwable th) {
            try {
                C3981p.m45048b(th);
            } finally {
                C4029s.m45427a().m45438a(C3944i.m44736a().m45318b(), C3927b.m44626b());
                if (C4026p.m45415b().m45464a() != null) {
                    C3951d.m44781a(C4026p.m45415b().m45464a(), this.f52219a).m44782a();
                }
            }
        }
    }
}
