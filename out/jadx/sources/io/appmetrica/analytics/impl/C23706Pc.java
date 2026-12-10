package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Pc */
/* JADX INFO: loaded from: classes5.dex */
public final class C23706Pc extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23753Rc f163710a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f163711b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f163712c;

    public C23706Pc(C23753Rc c23753Rc, int i3, String str) {
        this.f163710a = c23753Rc;
        this.f163711b = i3;
        this.f163712c = str;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C23753Rc.m144511a(this.f163710a).mo144154a(new C23389C9(this.f163711b, this.f163712c));
    }
}
