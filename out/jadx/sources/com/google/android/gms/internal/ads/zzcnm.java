package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes5.dex */
final class zzcnm implements zzgee {
    final /* synthetic */ String zza;
    final /* synthetic */ zzcnn zzb;

    zzcnm(zzcnn zzcnnVar, String str) {
        this.zza = str;
        this.zzb = zzcnnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        zzcnn zzcnnVar = this.zzb;
        zzcnnVar.zzh.zza(zzcnnVar.zzg.zzd(zzcnnVar.zze, zzcnnVar.zzf, false, this.zza, null, zzcnnVar.zzu()));
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcnn zzcnnVar = this.zzb;
        zzcnnVar.zzh.zza(zzcnnVar.zzg.zzd(zzcnnVar.zze, zzcnnVar.zzf, false, this.zza, (String) obj, zzcnnVar.zzu()));
    }
}
