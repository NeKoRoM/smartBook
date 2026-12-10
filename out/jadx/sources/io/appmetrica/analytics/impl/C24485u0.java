package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C24485u0 {

    /* JADX INFO: renamed from: a */
    public final C24329o0 f165797a;

    /* JADX INFO: renamed from: b */
    public final C24522vb f165798b;

    /* JADX INFO: renamed from: c */
    public final C24548wb f165799c;

    /* JADX INFO: renamed from: d */
    public final C24600yb f165800d;

    /* JADX INFO: renamed from: e */
    public final IHandlerExecutor f165801e;

    public C24485u0() {
        C24329o0 c24329o0M145687c = C24385q4.m145682i().m145687c();
        this.f165797a = c24329o0M145687c;
        this.f165798b = new C24522vb(c24329o0M145687c);
        this.f165799c = new C24548wb(c24329o0M145687c);
        this.f165800d = new C24600yb();
        this.f165801e = C24385q4.m145682i().m145689e().m145160a();
    }

    /* JADX INFO: renamed from: a */
    public static final void m145861a(C24485u0 c24485u0, Context context) {
        c24485u0.f165797a.getClass();
        C24303n0.m145517a(context, false).m145544k().mo145753e();
    }

    /* JADX INFO: renamed from: a */
    public final void m145862a(Context context) {
        if (!this.f165798b.f165865a.mo143960a(context).f165360a) {
            ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Activation failed due to context is null", new Object[0]);
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        C24548wb c24548wb = this.f165799c;
        c24548wb.f165905b.m144243a(applicationContext);
        LoggerStorage.getMainPublicOrAnonymousLogger().info("Session autotracking enabled", new Object[0]);
        C24385q4.m145682i().f165555f.m144841a();
        c24548wb.f165904a.getClass();
        C24303n0 c24303n0M145517a = C24303n0.m145517a(applicationContext, true);
        c24303n0M145517a.f165368d.mo145225a(null, c24303n0M145517a);
        this.f165801e.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.hp
            @Override // java.lang.Runnable
            public final void run() {
                C24485u0.m145861a(this.f164995b, applicationContext);
            }
        });
        this.f165797a.getClass();
        synchronized (C24303n0.class) {
            C24303n0.f165364f = true;
        }
    }
}
