package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24355p0 implements InterfaceC24157hc {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24407r0 f165501a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppMetricaConfig f165502b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PublicLogger f165503c;

    public C24355p0(C24407r0 c24407r0, AppMetricaConfig appMetricaConfig, PublicLogger publicLogger) {
        this.f165501a = c24407r0;
        this.f165502b = appMetricaConfig;
        this.f165503c = publicLogger;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24157hc
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23872Wb mo145252a() {
        C24407r0 c24407r0 = this.f165501a;
        return c24407r0.f165619g.mo143991b(this.f165502b, this.f165503c, c24407r0.f165621i.f163102f);
    }
}
