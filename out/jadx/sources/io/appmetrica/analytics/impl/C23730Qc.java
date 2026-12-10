package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Qc */
/* JADX INFO: loaded from: classes2.dex */
public final class C23730Qc extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23753Rc f163757a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f163758b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ byte[] f163759c;

    public C23730Qc(C23753Rc c23753Rc, String str, byte[] bArr) {
        this.f163757a = c23753Rc;
        this.f163758b = str;
        this.f163759c = bArr;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C23753Rc.m144511a(this.f163757a).setSessionExtra(this.f163758b, this.f163759c);
    }
}
