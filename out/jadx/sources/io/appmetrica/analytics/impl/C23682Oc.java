package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Oc */
/* JADX INFO: loaded from: classes8.dex */
public final class C23682Oc extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23753Rc f163652a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ModuleEvent f163653b;

    public C23682Oc(C23753Rc c23753Rc, ModuleEvent moduleEvent) {
        this.f163652a = c23753Rc;
        this.f163653b = moduleEvent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C23753Rc.m144511a(this.f163652a).reportEvent(this.f163653b);
    }
}
