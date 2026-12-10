package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzbzv extends com.google.android.gms.ads.internal.util.zzb {
    final /* synthetic */ zzbzz zza;

    zzbzv(zzbzz zzbzzVar) {
        this.zza = zzbzzVar;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        zzbzz zzbzzVar = this.zza;
        zzbcq zzbcqVar = new zzbcq(zzbzzVar.zze, zzbzzVar.zzf.afmaVersion);
        synchronized (this.zza.zza) {
            try {
                com.google.android.gms.ads.internal.zzv.zze();
                zzbct.zza(this.zza.zzh, zzbcqVar);
            } catch (IllegalArgumentException e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzk("Cannot config CSI reporter.", e3);
            }
        }
    }
}
