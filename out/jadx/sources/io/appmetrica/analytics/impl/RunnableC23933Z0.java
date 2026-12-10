package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Z0 */
/* JADX INFO: loaded from: classes13.dex */
public final class RunnableC23933Z0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AnrListener f164232a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f164233b;

    public RunnableC23933Z0(C24173i1 c24173i1, AnrListener anrListener) {
        this.f164233b = c24173i1;
        this.f164232a = anrListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1.m145271a(this.f164233b).mo144153a(this.f164232a);
    }
}
