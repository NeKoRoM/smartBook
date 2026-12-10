package io.appmetrica.analytics.impl;

import android.location.Location;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.G0 */
/* JADX INFO: loaded from: classes11.dex */
public final class RunnableC23478G0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Location f163253a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f163254b;

    public RunnableC23478G0(C24173i1 c24173i1, Location location) {
        this.f163254b = c24173i1;
        this.f163253a = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24329o0 c24329o0 = this.f163254b.f165001a;
        Location location = this.f163253a;
        c24329o0.getClass();
        C24303n0.m145522g().mo144062a(location);
    }
}
