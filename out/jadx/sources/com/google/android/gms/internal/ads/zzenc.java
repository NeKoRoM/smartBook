package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzenc implements zzenh {
    final /* synthetic */ zzend zza;

    zzenc(zzend zzendVar) {
        this.zza = zzendVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final void zza() {
        synchronized (this.zza) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenh
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcrq zzcrqVar = (zzcrq) obj;
        synchronized (this.zza) {
            this.zza.zzc = zzcrqVar.zzm();
            zzcrqVar.zzk();
        }
    }
}
