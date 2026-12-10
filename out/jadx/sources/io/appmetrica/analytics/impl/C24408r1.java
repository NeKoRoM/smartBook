package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24408r1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f165626a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f165627b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24616z1 f165628c;

    public C24408r1(C24616z1 c24616z1, Intent intent, int i3) {
        this.f165628c = c24616z1;
        this.f165626a = intent;
        this.f165627b = i3;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f165628c.f166044b.mo144000a(this.f165626a, this.f165627b);
    }
}
