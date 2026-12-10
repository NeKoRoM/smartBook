package ru.sberbank.mobile.clickstream.configuration;

import java.util.List;
import ru.sberbank.mobile.clickstream.meta.AnalyticsMetaCollector;
import ru.sberbank.mobile.clickstream.meta.AnalyticsProfileCollector;
import ru.sberbank.mobile.clickstream.network.AnalyticsEventSender;
import ru.sberbank.mobile.clickstream.utils.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class SberbankAnalyticsDefaultConfigurator implements SberbankAnalyticsConfigurator {

    /* JADX INFO: renamed from: a */
    private final SberbankAnalyticsDefaultConfiguratorManager f187862a;

    public SberbankAnalyticsDefaultConfigurator(SberbankAnalyticsDefaultConfiguratorManager sberbankAnalyticsDefaultConfiguratorManager) {
        this.f187862a = (SberbankAnalyticsDefaultConfiguratorManager) Preconditions.m165884a(sberbankAnalyticsDefaultConfiguratorManager);
    }

    @Override // ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator
    /* JADX INFO: renamed from: a */
    public AnalyticsEventSender mo165605a() {
        return this.f187862a.m165618e();
    }

    @Override // ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator
    /* JADX INFO: renamed from: b */
    public String mo165606b() {
        return this.f187862a.m165622i();
    }

    @Override // ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator
    /* JADX INFO: renamed from: c */
    public AnalyticsProfileCollector mo165607c() {
        return this.f187862a.m165615b();
    }

    @Override // ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator
    /* JADX INFO: renamed from: d */
    public long mo165608d() {
        return this.f187862a.m165621h();
    }

    @Override // ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator
    /* JADX INFO: renamed from: e */
    public AnalyticsMetaCollector mo165609e() {
        return this.f187862a.m165614a();
    }

    @Override // ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator
    /* JADX INFO: renamed from: f */
    public List mo165610f() {
        return this.f187862a.m165620g();
    }

    @Override // ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator
    /* JADX INFO: renamed from: g */
    public boolean mo165611g() {
        return this.f187862a.m165619f();
    }

    @Override // ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator
    /* JADX INFO: renamed from: h */
    public int mo165612h() {
        return this.f187862a.m165617d();
    }

    @Override // ru.sberbank.mobile.clickstream.configuration.SberbankAnalyticsConfigurator
    /* JADX INFO: renamed from: i */
    public int mo165613i() {
        return this.f187862a.m165616c();
    }
}
