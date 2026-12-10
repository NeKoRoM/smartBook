package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes11.dex */
final class zzdnw implements zzgee {
    final /* synthetic */ zzfet zza;
    final /* synthetic */ zzfew zzb;
    final /* synthetic */ zzcnb zzc;
    final /* synthetic */ zzdoc zzd;

    zzdnw(zzdoc zzdocVar, zzfet zzfetVar, zzfew zzfewVar, zzcnb zzcnbVar) {
        this.zza = zzfetVar;
        this.zzb = zzfewVar;
        this.zzc = zzcnbVar;
        this.zzd = zzdocVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcfk zzcfkVar = (zzcfk) obj;
        zzcfkVar.zzW(this.zza, this.zzb);
        zzchc zzchcVarZzN = zzcfkVar.zzN();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjM)).booleanValue() && zzchcVarZzN != null) {
            zzcnb zzcnbVar = this.zzc;
            zzdoc zzdocVar = this.zzd;
            zzchcVarZzN.zzJ(zzcnbVar, zzdocVar.zzi, zzdocVar.zzj);
            zzcnb zzcnbVar2 = this.zzc;
            zzdoc zzdocVar2 = this.zzd;
            zzchcVarZzN.zzL(zzcnbVar2, zzdocVar2.zzi, zzdocVar2.zzd);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzmH)).booleanValue() || zzchcVarZzN == null) {
            return;
        }
        zzchcVarZzN.zzM(this.zza);
    }
}
