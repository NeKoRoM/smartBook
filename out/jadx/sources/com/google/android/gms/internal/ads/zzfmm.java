package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes13.dex */
final class zzfmm implements zzgee {
    final /* synthetic */ zzfmo zza;

    zzfmm(zzfmo zzfmoVar) {
        this.zza = zzfmoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        this.zza.zzj.set(false);
        if ((th instanceof zzflt) && ((zzflt) th).zza() == 0) {
            throw null;
        }
        this.zza.zzo(true);
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zzb(Object obj) {
        this.zza.zzj.set(false);
        if (obj == null) {
            this.zza.zzo(true);
            return;
        }
        this.zza.zzi.zzc();
        this.zza.zzm(obj);
        this.zza.zzo(false);
    }
}
