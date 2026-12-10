package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.PreloadInfo;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gc */
/* JADX INFO: loaded from: classes10.dex */
public final class C24130gc {

    /* JADX INFO: renamed from: a */
    public final Context f164874a;

    /* JADX INFO: renamed from: b */
    public final C23663Nh f164875b;

    /* JADX INFO: renamed from: c */
    public final C24077ed f164876c;

    /* JADX INFO: renamed from: d */
    public final C23559J9 f164877d;

    /* JADX INFO: renamed from: e */
    public final C23925Yg f164878e;

    /* JADX INFO: renamed from: f */
    public final C24093f2 f164879f;

    /* JADX INFO: renamed from: g */
    public final C23824Ub f164880g;

    /* JADX INFO: renamed from: h */
    public final C24406r f164881h;

    /* JADX INFO: renamed from: i */
    public final C23998be f164882i;

    /* JADX INFO: renamed from: j */
    public final C23668Nm f164883j;

    /* JADX INFO: renamed from: k */
    public final C23852Vf f164884k;

    /* JADX INFO: renamed from: l */
    public final C24517v6 f164885l;

    /* JADX INFO: renamed from: m */
    public final C23908Y f164886m;

    public C24130gc(Context context, C23755Re c23755Re, C23663Nh c23663Nh, C23714Pk c23714Pk) {
        this.f164874a = context;
        this.f164875b = c23663Nh;
        this.f164876c = new C24077ed(c23755Re);
        C23559J9 c23559j9 = new C23559J9(context);
        this.f164877d = c23559j9;
        this.f164878e = new C23925Yg(c23755Re, new CounterConfiguration(CounterConfigurationReporterType.MAIN));
        this.f164879f = new C24093f2();
        this.f164880g = C24385q4.m145682i().m145695l();
        this.f164881h = new C24406r();
        this.f164882i = new C23998be(c23559j9);
        this.f164883j = new C23668Nm();
        this.f164884k = new C23852Vf();
        this.f164885l = new C24517v6();
        this.f164886m = new C23908Y();
    }

    /* JADX INFO: renamed from: a */
    public final C23908Y m145204a() {
        return this.f164886m;
    }

    /* JADX INFO: renamed from: a */
    public final void m145205a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger) {
        this.f164878e.f164187b.applyFromConfig(appMetricaConfig);
        C23925Yg c23925Yg = this.f164878e;
        String str = appMetricaConfig.userProfileID;
        synchronized (c23925Yg) {
            c23925Yg.f164216f = str;
        }
        C23925Yg c23925Yg2 = this.f164878e;
        PreloadInfo preloadInfo = appMetricaConfig.preloadInfo;
        Boolean bool = (Boolean) appMetricaConfig.additionalConfig.get("YMM_preloadInfoAutoTracking");
        c23925Yg2.f164214d = new C23612Le(preloadInfo, publicLogger, bool != null ? bool.booleanValue() : false);
        StringBuilder sb = new StringBuilder("Actual session timeout is ");
        Integer num = appMetricaConfig.sessionTimeout;
        if (num == null) {
            num = 10;
        }
        sb.append(num.intValue());
        publicLogger.info(sb.toString(), new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public final Context m145206b() {
        return this.f164874a;
    }

    /* JADX INFO: renamed from: c */
    public final C24517v6 m145207c() {
        return this.f164885l;
    }

    /* JADX INFO: renamed from: d */
    public final C23559J9 m145208d() {
        return this.f164877d;
    }

    /* JADX INFO: renamed from: e */
    public final C23998be m145209e() {
        return this.f164882i;
    }

    /* JADX INFO: renamed from: f */
    public final C23824Ub m145210f() {
        return this.f164880g;
    }

    /* JADX INFO: renamed from: g */
    public final C23852Vf m145211g() {
        return this.f164884k;
    }

    /* JADX INFO: renamed from: h */
    public final C23925Yg m145212h() {
        return this.f164878e;
    }

    /* JADX INFO: renamed from: i */
    public final C23663Nh m145213i() {
        return this.f164875b;
    }

    /* JADX INFO: renamed from: j */
    public final C23668Nm m145214j() {
        return this.f164883j;
    }
}
