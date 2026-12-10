package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w1 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24538w1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f165891a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bundle f165892b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24616z1 f165893c;

    public C24538w1(C24616z1 c24616z1, int i3, Bundle bundle) {
        this.f165893c = c24616z1;
        this.f165891a = i3;
        this.f165892b = bundle;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f165893c.f166044b.reportData(this.f165891a, this.f165892b);
    }
}
