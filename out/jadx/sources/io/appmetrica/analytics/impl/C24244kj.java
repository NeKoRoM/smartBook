package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.kj */
/* JADX INFO: loaded from: classes5.dex */
public final class C24244kj {

    /* JADX INFO: renamed from: a */
    public volatile long f165206a;

    /* JADX INFO: renamed from: b */
    public C24395qe f165207b;

    /* JADX INFO: renamed from: c */
    public TimeProvider f165208c;

    /* JADX INFO: renamed from: c */
    public static C24244kj m145405c() {
        return AbstractC24218jj.f165113a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m145406a() {
        return (System.currentTimeMillis() / 1000) + this.f165206a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145407a(long j3, @Nullable Long l2) {
        try {
            this.f165206a = (j3 - this.f165208c.currentTimeMillis()) / 1000;
            boolean z2 = true;
            if (this.f165207b.m145717a(true)) {
                if (l2 != null) {
                    long jAbs = Math.abs(j3 - this.f165208c.currentTimeMillis());
                    C24395qe c24395qe = this.f165207b;
                    if (jAbs <= TimeUnit.SECONDS.toMillis(l2.longValue())) {
                        z2 = false;
                    }
                    c24395qe.m145723c(z2);
                } else {
                    this.f165207b.m145723c(false);
                }
            }
            this.f165207b.m145724d(this.f165206a);
            this.f165207b.m145629b();
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final void m145408a(C24395qe c24395qe, TimeProvider timeProvider) {
        this.f165207b = c24395qe;
        this.f165206a = c24395qe.m145714a(0);
        this.f165208c = timeProvider;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m145409b() {
        this.f165207b.m145723c(false);
        this.f165207b.m145629b();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized long m145410d() {
        return this.f165206a;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m145411e() {
        m145408a(C24235ka.f165164C.m145391w(), new SystemTimeProvider());
    }

    /* JADX INFO: renamed from: f */
    public final synchronized boolean m145412f() {
        return this.f165207b.m145717a(true);
    }
}
