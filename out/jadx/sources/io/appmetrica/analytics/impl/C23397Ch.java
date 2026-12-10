package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ch */
/* JADX INFO: loaded from: classes4.dex */
public final class C23397Ch implements InterfaceC23704Pa {
    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    @NonNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC23464Fa mo143987a(@NonNull AppMetricaConfig appMetricaConfig, @NonNull PublicLogger publicLogger, boolean z2) {
        return new C24184ic();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa, io.appmetrica.analytics.impl.InterfaceC23728Qa
    @NonNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC23704Pa mo143988a() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    /* JADX INFO: renamed from: a */
    public final void mo143989a(@NonNull ReporterConfig reporterConfig) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    @NonNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC23464Fa mo143991b(@NonNull AppMetricaConfig appMetricaConfig, @NonNull PublicLogger publicLogger, boolean z2) {
        return new C24184ic();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    @NonNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC23680Oa mo143992b(@NonNull ReporterConfig reporterConfig) {
        return new C24632zh();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23704Pa
    @NonNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC23751Ra mo143993b(@NonNull AppMetricaConfig appMetricaConfig) {
        return new C24632zh();
    }
}
