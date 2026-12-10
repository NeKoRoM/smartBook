package io.appmetrica.analytics.impl;

import android.app.Activity;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.X0 */
/* JADX INFO: loaded from: classes5.dex */
public final class RunnableC23885X0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f164093a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24173i1 f164094b;

    public RunnableC23885X0(C24173i1 c24173i1, Activity activity) {
        this.f164094b = c24173i1;
        this.f164093a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24173i1 c24173i1 = this.f164094b;
        C23952Zj c23952Zj = c24173i1.f165008h;
        Activity activity = this.f164093a;
        InterfaceC23464Fa interfaceC23464Fa = c24173i1.m145310d().f164201a;
        if (activity != null) {
            c23952Zj.f164312f.m145414a(activity);
        }
        if (c23952Zj.f164311e.m145741a(activity, EnumC24380q.RESUMED)) {
            interfaceC23464Fa.mo144152a(activity);
        }
    }
}
