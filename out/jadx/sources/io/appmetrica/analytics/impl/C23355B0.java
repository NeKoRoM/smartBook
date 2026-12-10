package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.B0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C23355B0 {

    /* JADX INFO: renamed from: a */
    public final IHandlerExecutor f162980a = C24385q4.m145682i().m145689e().m145160a();

    /* JADX INFO: renamed from: b */
    public final C24329o0 f162981b;

    /* JADX INFO: renamed from: c */
    public final C24159he f162982c;

    /* JADX INFO: renamed from: d */
    public final C24239ke f162983d;

    public C23355B0() {
        C24329o0 c24329o0 = new C24329o0();
        this.f162981b = c24329o0;
        this.f162982c = new C24159he(c24329o0);
        this.f162983d = new C24239ke();
    }

    /* JADX INFO: renamed from: a */
    public static final void m143963a(C23355B0 c23355b0, PluginErrorDetails pluginErrorDetails) {
        c23355b0.f162981b.getClass();
        C24303n0 c24303n0 = C24303n0.f165363e;
        Intrinsics.m151741g(c24303n0);
        C23920Yb c23920YbMo145757j = c24303n0.m145544k().mo145757j();
        Intrinsics.m151741g(c23920YbMo145757j);
        c23920YbMo145757j.f164201a.getPluginExtension().reportUnhandledException(pluginErrorDetails);
    }

    /* JADX INFO: renamed from: a */
    public static final void m143964a(C23355B0 c23355b0, PluginErrorDetails pluginErrorDetails, String str) {
        c23355b0.f162981b.getClass();
        C24303n0 c24303n0 = C24303n0.f165363e;
        Intrinsics.m151741g(c24303n0);
        C23920Yb c23920YbMo145757j = c24303n0.m145544k().mo145757j();
        Intrinsics.m151741g(c23920YbMo145757j);
        c23920YbMo145757j.f164201a.getPluginExtension().reportError(pluginErrorDetails, str);
    }

    /* JADX INFO: renamed from: a */
    public static final void m143965a(C23355B0 c23355b0, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        c23355b0.f162981b.getClass();
        C24303n0 c24303n0 = C24303n0.f165363e;
        Intrinsics.m151741g(c24303n0);
        C23920Yb c23920YbMo145757j = c24303n0.m145544k().mo145757j();
        Intrinsics.m151741g(c23920YbMo145757j);
        c23920YbMo145757j.f164201a.getPluginExtension().reportError(str, str2, pluginErrorDetails);
    }

    /* JADX INFO: renamed from: a */
    public final void m143966a(final PluginErrorDetails pluginErrorDetails) {
        C24159he c24159he = this.f162982c;
        c24159he.f164974a.mo143960a(null);
        c24159he.f164975b.mo143960a(pluginErrorDetails);
        C24239ke c24239ke = this.f162983d;
        Intrinsics.m151741g(pluginErrorDetails);
        c24239ke.getClass();
        this.f162980a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.co
            @Override // java.lang.Runnable
            public final void run() {
                C23355B0.m143963a(this.f164562b, pluginErrorDetails);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m143967a(final PluginErrorDetails pluginErrorDetails, final String str) {
        C24159he c24159he = this.f162982c;
        c24159he.f164974a.mo143960a(null);
        c24159he.f164975b.mo143960a(pluginErrorDetails);
        if (c24159he.f164977d.mo143960a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).f165360a) {
            C24239ke c24239ke = this.f162983d;
            Intrinsics.m151741g(pluginErrorDetails);
            c24239ke.getClass();
            this.f162980a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.bo
                @Override // java.lang.Runnable
                public final void run() {
                    C23355B0.m143964a(this.f164450b, pluginErrorDetails, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143968a(final String str, final String str2, final PluginErrorDetails pluginErrorDetails) {
        C24159he c24159he = this.f162982c;
        c24159he.f164974a.mo143960a(null);
        c24159he.f164976c.mo143960a(str);
        C24239ke c24239ke = this.f162983d;
        Intrinsics.m151741g(str);
        c24239ke.getClass();
        this.f162980a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.ao
            @Override // java.lang.Runnable
            public final void run() {
                C23355B0.m143965a(this.f164369b, str, str2, pluginErrorDetails);
            }
        });
    }
}
