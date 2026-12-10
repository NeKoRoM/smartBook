package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes8.dex */
final class zzdir implements zzgee {
    final /* synthetic */ String zza = "Google";
    final /* synthetic */ zzdit zzb;

    zzdir(zzdit zzditVar, String str, boolean z2) {
        this.zzb = zzditVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfl)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzp().zzv(th, "omid native display exp");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzb.zze.zzT((zzcfk) obj);
        zzdit zzditVar = this.zzb;
        zzcao zzcaoVarZzp = zzditVar.zze.zzp();
        zzeew zzeewVarZzf = zzditVar.zzf(this.zza, true);
        if (zzeewVarZzf != null && zzcaoVarZzp != null) {
            zzcaoVarZzp.zzc(zzeewVarZzf);
        } else if (zzcaoVarZzp != null) {
            zzcaoVarZzp.cancel(false);
        }
    }
}
