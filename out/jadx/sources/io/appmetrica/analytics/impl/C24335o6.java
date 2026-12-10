package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o6 */
/* JADX INFO: loaded from: classes10.dex */
public final class C24335o6 extends AbstractC23720Q2 {

    /* JADX INFO: renamed from: o */
    public final C24361p6 f165449o;

    /* JADX INFO: renamed from: p */
    public final C23692Om f165450p;

    public C24335o6(Context context, C23663Nh c23663Nh, C23925Yg c23925Yg, C23559J9 c23559j9, C24361p6 c24361p6, C23692Om c23692Om, C23824Ub c23824Ub, C23668Nm c23668Nm, C23852Vf c23852Vf, C24517v6 c24517v6, C23908Y c23908y, C23998be c23998be) {
        super(context, c23663Nh, c23925Yg, c23559j9, c23824Ub, c23668Nm, c23852Vf, c24517v6, c23908y, c23998be);
        this.f165449o = c24361p6;
        this.f165450p = c23692Om;
        C24385q4.m145682i().getClass();
    }

    public C24335o6(Context context, C23755Re c23755Re, AppMetricaConfig appMetricaConfig, C23663Nh c23663Nh, C23559J9 c23559j9) {
        this(context, c23663Nh, new C23925Yg(c23755Re, new CounterConfiguration(appMetricaConfig, CounterConfigurationReporterType.CRASH), appMetricaConfig.userProfileID), c23559j9, new C24361p6(context), new C23692Om(), C24385q4.m145682i().m145695l(), new C23668Nm(), new C23852Vf(), new C24517v6(), new C23908Y(), new C23998be(c23559j9));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23720Q2, io.appmetrica.analytics.impl.InterfaceC23680Oa, io.appmetrica.analytics.impl.InterfaceC23751Ra
    /* JADX INFO: renamed from: a */
    public final void mo144433a(@NonNull C23644Mm c23644Mm) {
        this.f165449o.m145657a(this.f165450p.m144454a(c23644Mm, this.f163741b));
        this.f163742c.info("Unhandled exception received: " + c23644Mm, new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public final void m145602b(@NonNull AppMetricaConfig appMetricaConfig) {
        m144485b(appMetricaConfig.errorEnvironment);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23720Q2
    /* JADX INFO: renamed from: k */
    public final String mo144488k() {
        return "[CrashReporter]";
    }
}
