package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
public final class zze implements zza {

    /* JADX INFO: renamed from: a */
    Set f88846a;

    /* JADX INFO: renamed from: b */
    private AnalyticsConnector.AnalyticsConnectorListener f88847b;

    /* JADX INFO: renamed from: c */
    private AppMeasurementSdk f88848c;

    /* JADX INFO: renamed from: d */
    private zzd f88849d;

    public zze(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f88847b = analyticsConnectorListener;
        this.f88848c = appMeasurementSdk;
        zzd zzdVar = new zzd(this);
        this.f88849d = zzdVar;
        this.f88848c.registerOnMeasurementEventListener(zzdVar);
        this.f88846a = new HashSet();
    }
}
