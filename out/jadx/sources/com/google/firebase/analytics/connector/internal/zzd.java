package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: loaded from: classes4.dex */
final class zzd implements AppMeasurementSdk.OnEventListener {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ zze f88845a;

    public zzd(zze zzeVar) {
        this.f88845a = zzeVar;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjl
    public final void onEvent(String str, String str2, Bundle bundle, long j3) {
        if (this.f88845a.f88846a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", zzb.m82363c(str2));
            this.f88845a.f88847b.mo82357a(2, bundle2);
        }
    }
}
