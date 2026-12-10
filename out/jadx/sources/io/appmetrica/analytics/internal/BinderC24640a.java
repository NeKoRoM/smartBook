package io.appmetrica.analytics.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: io.appmetrica.analytics.internal.a */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC24640a extends IAppMetricaService.Stub {
    @Override // io.appmetrica.analytics.internal.IAppMetricaService
    public final void pauseUserSession(Bundle bundle) {
        AppMetricaService.f166086c.pauseUserSession(bundle);
    }

    @Override // io.appmetrica.analytics.internal.IAppMetricaService
    public final void reportData(int i3, Bundle bundle) {
        AppMetricaService.f166086c.reportData(i3, bundle);
    }

    @Override // io.appmetrica.analytics.internal.IAppMetricaService
    public final void resumeUserSession(Bundle bundle) {
        AppMetricaService.f166086c.resumeUserSession(bundle);
    }
}
