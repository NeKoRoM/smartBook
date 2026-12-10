package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes14.dex */
final class zzfeo implements zzenh {
    final /* synthetic */ zzfeq zza;

    zzfeo(zzfeq zzfeqVar) {
        this.zza = zzfeqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzd = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzdor zzdorVar = (zzdor) obj;
        synchronized (this.zza) {
            try {
                this.zza.zzd = zzdorVar;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdE)).booleanValue()) {
                    zzdorVar.zzd().zza = this.zza.zzc;
                }
                this.zza.zzd.zzk();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
