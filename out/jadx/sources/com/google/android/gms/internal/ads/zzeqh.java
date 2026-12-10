package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqh implements zzevy {
    private final double zza;
    private final boolean zzb;

    public zzeqh(double d3, boolean z2) {
        this.zza = d3;
        this.zzb = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzevy
    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundleZza = zzfgc.zza(bundle, C14170v8.h.f104137G);
        bundle.putBundle(C14170v8.h.f104137G, bundleZza);
        Bundle bundleZza2 = zzfgc.zza(bundleZza, "battery");
        bundleZza.putBundle("battery", bundleZza2);
        bundleZza2.putBoolean("is_charging", this.zzb);
        bundleZza2.putDouble("battery_level", this.zza);
    }
}
