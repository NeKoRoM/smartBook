package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes12.dex */
final class zzfej implements zzenh {
    final /* synthetic */ zzfek zza;

    zzfej(zzfek zzfekVar) {
        this.zza = zzfekVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzi = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzdor zzdorVar = (zzdor) obj;
        synchronized (this.zza) {
            try {
                this.zza.zzi = zzdorVar;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdE)).booleanValue()) {
                    zzdorVar.zzd().zza = this.zza.zzd;
                }
                this.zza.zzi.zzk();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
