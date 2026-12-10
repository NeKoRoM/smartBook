package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes14.dex */
final class zzfki implements zzgee {
    final /* synthetic */ zzfkl zza;
    final /* synthetic */ zzfka zzb;
    final /* synthetic */ boolean zzc;

    zzfki(zzfkl zzfklVar, zzfka zzfkaVar, boolean z2) {
        this.zza = zzfklVar;
        this.zzb = zzfkaVar;
        this.zzc = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        zzfka zzfkaVar = this.zzb;
        if (zzfkaVar.zzk()) {
            zzfkl zzfklVar = this.zza;
            zzfkaVar.zzh(th);
            zzfkaVar.zzg(false);
            zzfklVar.zza(zzfkaVar);
            if (this.zzc) {
                this.zza.zzh();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zzb(Object obj) {
        zzfka zzfkaVar = this.zzb;
        zzfkaVar.zzg(true);
        this.zza.zza(zzfkaVar);
        if (this.zzc) {
            this.zza.zzh();
        }
    }
}
