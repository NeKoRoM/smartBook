package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.jc */
/* JADX INFO: loaded from: classes10.dex */
public final class C24211jc extends AbstractC23720Q2 {
    public C24211jc(Context context, C23663Nh c23663Nh, C23925Yg c23925Yg, C23559J9 c23559j9, C23824Ub c23824Ub, C23668Nm c23668Nm, C23852Vf c23852Vf, C24517v6 c24517v6, C23908Y c23908y, C23998be c23998be) {
        super(context, c23663Nh, c23925Yg, c23559j9, c23824Ub, c23668Nm, c23852Vf, c24517v6, c23908y, c23998be);
        C24385q4.m145682i().getClass();
    }

    public C24211jc(Context context, C23755Re c23755Re, ReporterConfig reporterConfig, C23663Nh c23663Nh, C23559J9 c23559j9) {
        this(context, c23663Nh, new C23925Yg(c23755Re, new CounterConfiguration(reporterConfig), reporterConfig.userProfileID), c23559j9, C24385q4.m145682i().m145695l(), new C23668Nm(), new C23852Vf(), new C24517v6(), new C23908Y(), new C23998be(c23559j9));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23720Q2
    /* JADX INFO: renamed from: k */
    public final String mo144488k() {
        return "[ManualReporter]";
    }
}
