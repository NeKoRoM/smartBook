package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzdye implements zzgee {
    final /* synthetic */ Context zza;

    zzdye(Context context) {
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        if (((Boolean) zzbef.zzh.zze()).booleanValue() && (th instanceof com.google.android.gms.ads.internal.util.zzaz)) {
            zzbbx.zze(this.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        if (((Boolean) zzbef.zzj.zze()).booleanValue()) {
            zzbbx.zze(this.zza);
        }
    }
}
