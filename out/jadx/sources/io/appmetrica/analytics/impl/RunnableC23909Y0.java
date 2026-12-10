package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Y0 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC23909Y0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f164177a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ StartupParamsCallback f164178b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ List f164179c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24173i1 f164180d;

    public RunnableC23909Y0(C24173i1 c24173i1, Context context, StartupParamsCallback startupParamsCallback, List list) {
        this.f164180d = c24173i1;
        this.f164177a = context;
        this.f164178b = startupParamsCallback;
        this.f164179c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24329o0 c24329o0 = this.f164180d.f165001a;
        Context applicationContext = this.f164177a.getApplicationContext();
        c24329o0.getClass();
        C24303n0 c24303n0M145517a = C24303n0.m145517a(applicationContext, false);
        c24303n0M145517a.m145544k().mo145749a(this.f164178b, this.f164179c);
    }
}
