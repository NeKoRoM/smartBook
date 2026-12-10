package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C24381q0 implements InterfaceC24157hc {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24407r0 f165544a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppMetricaConfig f165545b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PublicLogger f165546c;

    public C24381q0(C24407r0 c24407r0, AppMetricaConfig appMetricaConfig, PublicLogger publicLogger) {
        this.f165544a = c24407r0;
        this.f165545b = appMetricaConfig;
        this.f165546c = publicLogger;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24157hc
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C23872Wb mo145252a() {
        C24407r0 c24407r0 = this.f165544a;
        return c24407r0.f165619g.mo143987a(this.f165545b, this.f165546c, c24407r0.f165621i.f163102f);
    }
}
