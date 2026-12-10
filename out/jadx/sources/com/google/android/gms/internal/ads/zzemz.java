package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzemz implements zzenh {
    final /* synthetic */ zzena zza;

    zzemz(zzena zzenaVar) {
        this.zza = zzenaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzj = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzdfj zzdfjVar = (zzdfj) obj;
        synchronized (this.zza) {
            this.zza.zzj = zzdfjVar;
            this.zza.zzj.zzk();
        }
    }
}
