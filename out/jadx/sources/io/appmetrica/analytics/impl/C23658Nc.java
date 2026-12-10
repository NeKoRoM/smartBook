package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Nc */
/* JADX INFO: loaded from: classes9.dex */
public final class C23658Nc extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23753Rc f163604a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AdRevenue f163605b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f163606c;

    public C23658Nc(C23753Rc c23753Rc, AdRevenue adRevenue, boolean z2) {
        this.f163604a = c23753Rc;
        this.f163605b = adRevenue;
        this.f163606c = z2;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C23753Rc.m144511a(this.f163604a).reportAdRevenue(this.f163605b, this.f163606c);
    }
}
