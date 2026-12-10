package io.appmetrica.analytics.impl;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C24459t0 implements InterfaceC24625za {
    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC23728Qa
    @NonNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC23704Pa mo143988a() {
        return new C23397Ch();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC23336A6
    /* JADX INFO: renamed from: a */
    public final void mo143934a(int i3, @NonNull Bundle bundle) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144062a(@Nullable Location location) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    /* JADX INFO: renamed from: a */
    public final void mo145744a(@NonNull AppMetricaConfig appMetricaConfig) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    /* JADX INFO: renamed from: a */
    public final void mo145746a(DeferredDeeplinkListener deferredDeeplinkListener) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    /* JADX INFO: renamed from: a */
    public final void mo145747a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    /* JADX INFO: renamed from: a */
    public final void mo145748a(@NonNull ReporterConfig reporterConfig) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    /* JADX INFO: renamed from: a */
    public final void mo145749a(@NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list) {
        startupParamsCallback.onRequestError(StartupParamsCallback.Reason.UNKNOWN, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144064a(String str, String str2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    /* JADX INFO: renamed from: a */
    public final void mo144065a(boolean z2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @NonNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC23680Oa mo145751c(@NonNull ReporterConfig reporterConfig) {
        return new C24632zh();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    public final void clearAppEnvironment() {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @NonNull
    /* JADX INFO: renamed from: d */
    public final C23822U9 mo145752d() {
        return new C23822U9();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    /* JADX INFO: renamed from: e */
    public final void mo145753e() {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @Nullable
    /* JADX INFO: renamed from: f */
    public final String mo145754f() {
        return null;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @Nullable
    /* JADX INFO: renamed from: h */
    public final Map<String, String> mo145755h() {
        return null;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @NonNull
    /* JADX INFO: renamed from: i */
    public final AdvIdentifiersResult mo145756i() {
        AdvIdentifiersResult.Details details = AdvIdentifiersResult.Details.INTERNAL_ERROR;
        return new AdvIdentifiersResult(new AdvIdentifiersResult.AdvId(null, details, "Device user is in locked state"), new AdvIdentifiersResult.AdvId(null, details, "Device user is in locked state"), new AdvIdentifiersResult.AdvId(null, details, "Device user is in locked state"));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za
    @Nullable
    /* JADX INFO: renamed from: j */
    public final C23920Yb mo145757j() {
        C24184ic c24184ic = new C24184ic();
        return new C23920Yb(c24184ic, new C24622z7(c24184ic));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    public final void putAppEnvironmentValue(String str, String str2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    public final void setDataSendingEnabled(boolean z2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24625za, io.appmetrica.analytics.impl.InterfaceC24445sc
    public final void setUserProfileID(@Nullable String str) {
    }
}
