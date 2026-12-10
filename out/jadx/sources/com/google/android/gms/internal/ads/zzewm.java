package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.json.C12918ad;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes6.dex */
public final class zzewm implements zzevy {
    public final String zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final boolean zze;
    public final int zzf;

    public zzewm(String str, int i3, int i4, int i5, boolean z2, int i6) {
        this.zza = str;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = z2;
        this.zzf = i6;
    }

    @Override // com.google.android.gms.internal.ads.zzevy
    public final /* bridge */ /* synthetic */ void zzj(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzfgc.zzf(bundle, C12918ad.f95496y0, this.zza, !TextUtils.isEmpty(this.zza));
        int i3 = this.zzb;
        zzfgc.zze(bundle, "cnt", i3, i3 != -2);
        bundle.putInt("gnt", this.zzc);
        bundle.putInt("pt", this.zzd);
        Bundle bundleZza = zzfgc.zza(bundle, C14170v8.h.f104137G);
        bundle.putBundle(C14170v8.h.f104137G, bundleZza);
        Bundle bundleZza2 = zzfgc.zza(bundleZza, "network");
        bundleZza.putBundle("network", bundleZza2);
        bundleZza2.putInt("active_network_state", this.zzf);
        bundleZza2.putBoolean("active_network_metered", this.zze);
    }
}
