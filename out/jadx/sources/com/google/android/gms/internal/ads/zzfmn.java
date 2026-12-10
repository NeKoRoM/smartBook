package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes8.dex */
final class zzfmn extends zzflu {
    final /* synthetic */ zzfmo zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfmn(zzfmo zzfmoVar, zzgfa zzgfaVar) {
        super(zzgfaVar);
        this.zza = zzfmoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zza(com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza.zzj.set(false);
        int i3 = zzeVar.zza;
        if (i3 != 1 && i3 != 8 && i3 != 10 && i3 != 11) {
            this.zza.zzo(true);
            return;
        }
        com.google.android.gms.ads.internal.client.zzft zzftVar = this.zza.zze;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Preloading " + zzftVar.zzb + ", for adUnitId:" + zzftVar.zza + ", Ad load failed. Stop preloading due to non-retriable error:");
        this.zza.zzf.set(false);
    }
}
