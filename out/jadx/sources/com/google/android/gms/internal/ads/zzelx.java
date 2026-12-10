package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes5.dex */
final class zzelx implements zzenh {
    final /* synthetic */ zzely zza;

    zzelx(zzely zzelyVar) {
        this.zza = zzelyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final void zza() {
        synchronized (this.zza) {
            this.zza.zzi = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcpd zzcpdVar = (zzcpd) obj;
        synchronized (this.zza) {
            try {
                zzely zzelyVar = this.zza;
                if (zzelyVar.zzi != null) {
                    zzelyVar.zzi.zzb();
                }
                this.zza.zzi = zzcpdVar;
                this.zza.zzi.zzk();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
