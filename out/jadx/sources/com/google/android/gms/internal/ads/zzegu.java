package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes14.dex */
final class zzegu implements zzgee {
    final /* synthetic */ zzegv zza;

    zzegu(zzegv zzegvVar) {
        this.zza = zzegvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        com.google.android.gms.ads.internal.client.zze zzeVarZza = this.zza.zza.zzd().zza(th);
        this.zza.zzd.zzdB(zzeVarZza);
        zzfgl.zzb(zzeVarZza.zza, th, "DelayedBannerAd.onFailure");
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* synthetic */ void zzb(Object obj) {
        ((zzcpd) obj).zzk();
    }
}
