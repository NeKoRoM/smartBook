package io.appmetrica.analytics.impl;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.za */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC24625za extends InterfaceC24445sc, InterfaceC23336A6, InterfaceC23728Qa {
    @NonNull
    /* JADX INFO: renamed from: a */
    /* synthetic */ InterfaceC23704Pa mo143988a();

    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo143934a(int i3, @NonNull Bundle bundle);

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo144062a(@Nullable Location location);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo145744a(@NonNull AppMetricaConfig appMetricaConfig);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo145746a(DeferredDeeplinkListener deferredDeeplinkListener);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo145747a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo145748a(@NonNull ReporterConfig reporterConfig);

    @WorkerThread
    /* JADX INFO: renamed from: a */
    void mo145749a(@NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list);

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo144064a(String str, String str2);

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    /* synthetic */ void mo144065a(boolean z2);

    @NonNull
    @WorkerThread
    /* JADX INFO: renamed from: c */
    InterfaceC23680Oa mo145751c(@NonNull ReporterConfig reporterConfig);

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* synthetic */ void clearAppEnvironment();

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: d */
    C23822U9 mo145752d();

    @WorkerThread
    /* JADX INFO: renamed from: e */
    void mo145753e();

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: f */
    String mo145754f();

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: h */
    Map<String, String> mo145755h();

    @NonNull
    @AnyThread
    /* JADX INFO: renamed from: i */
    AdvIdentifiersResult mo145756i();

    @Nullable
    @AnyThread
    /* JADX INFO: renamed from: j */
    C23920Yb mo145757j();

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* synthetic */ void putAppEnvironmentValue(String str, String str2);

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* synthetic */ void setDataSendingEnabled(boolean z2);

    @Override // io.appmetrica.analytics.impl.InterfaceC24445sc
    /* synthetic */ void setUserProfileID(@Nullable String str);
}
