package com.apm.insight.p022b;

import android.os.SystemClock;
import com.apm.insight.runtime.C4012b;
import com.apm.insight.runtime.C4026p;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: renamed from: com.apm.insight.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C3905c {

    /* JADX INFO: renamed from: b */
    private static long f51915b;

    /* JADX INFO: renamed from: a */
    private final C3904b f51916a;

    /* JADX INFO: renamed from: c */
    private boolean f51917c = false;

    /* JADX INFO: renamed from: d */
    private final Runnable f51918d;

    C3905c(C3904b c3904b) {
        Runnable runnable = new Runnable() { // from class: com.apm.insight.b.c.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (C3905c.this.f51917c) {
                    return;
                }
                C3905c.this.f51916a.m44453d();
                long unused = C3905c.f51915b = SystemClock.uptimeMillis();
                C3908f.m44475a();
                C4026p.m45415b().m45467a(C3905c.this.f51918d, 500L);
                C4012b.m45304a(C3905c.f51915b);
            }
        };
        this.f51918d = runnable;
        this.f51916a = c3904b;
        C4026p.m45415b().m45467a(runnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m44461c() {
        return SystemClock.uptimeMillis() - f51915b <= 15000;
    }

    /* JADX INFO: renamed from: a */
    public void m44463a() {
        if (this.f51917c) {
            return;
        }
        C4026p.m45415b().m45467a(this.f51918d, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* JADX INFO: renamed from: b */
    public void m44464b() {
        this.f51917c = true;
    }
}
