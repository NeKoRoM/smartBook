package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg implements zza {

    /* JADX INFO: renamed from: a */
    private AnalyticsConnector.AnalyticsConnectorListener f88851a;

    /* JADX INFO: renamed from: b */
    private AppMeasurementSdk f88852b;

    /* JADX INFO: renamed from: c */
    private zzf f88853c;

    public zzg(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f88851a = analyticsConnectorListener;
        this.f88852b = appMeasurementSdk;
        zzf zzfVar = new zzf(this);
        this.f88853c = zzfVar;
        this.f88852b.registerOnMeasurementEventListener(zzfVar);
    }
}
