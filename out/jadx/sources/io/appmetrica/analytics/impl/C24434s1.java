package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24434s1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f165664a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f165665b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f165666c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24616z1 f165667d;

    public C24434s1(C24616z1 c24616z1, Intent intent, int i3, int i4) {
        this.f165667d = c24616z1;
        this.f165664a = intent;
        this.f165665b = i3;
        this.f165666c = i4;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        this.f165667d.f166044b.mo144001a(this.f165664a, this.f165665b, this.f165666c);
    }
}
