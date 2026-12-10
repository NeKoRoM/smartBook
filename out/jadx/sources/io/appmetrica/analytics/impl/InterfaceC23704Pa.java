package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Pa */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC23704Pa extends InterfaceC23728Qa {
    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: a */
    InterfaceC23464Fa mo143987a(@NonNull AppMetricaConfig appMetricaConfig, @NonNull PublicLogger publicLogger, boolean z2);

    @Override // io.appmetrica.analytics.impl.InterfaceC23728Qa
    @NonNull
    /* JADX INFO: renamed from: a */
    /* synthetic */ InterfaceC23704Pa mo143988a();

    /* JADX INFO: renamed from: a */
    void mo143989a(@NonNull ReporterConfig reporterConfig);

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: b */
    InterfaceC23464Fa mo143991b(@NonNull AppMetricaConfig appMetricaConfig, @NonNull PublicLogger publicLogger, boolean z2);

    @NonNull
    /* JADX INFO: renamed from: b */
    InterfaceC23680Oa mo143992b(@NonNull ReporterConfig reporterConfig);

    @NonNull
    /* JADX INFO: renamed from: b */
    InterfaceC23751Ra mo143993b(@NonNull AppMetricaConfig appMetricaConfig);
}
