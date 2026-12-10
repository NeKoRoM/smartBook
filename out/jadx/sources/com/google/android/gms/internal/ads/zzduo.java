package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzduo extends zzbls {
    final /* synthetic */ Object zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfka zzd;
    final /* synthetic */ zzcao zze;
    final /* synthetic */ zzdup zzf;

    zzduo(zzdup zzdupVar, Object obj, String str, long j3, zzfka zzfkaVar, zzcao zzcaoVar) {
        this.zza = obj;
        this.zzb = str;
        this.zzc = j3;
        this.zzd = zzfkaVar;
        this.zze = zzcaoVar;
        this.zzf = zzdupVar;
    }

    @Override // com.google.android.gms.internal.ads.zzblt
    public final void zze(String str) {
        synchronized (this.zza) {
            this.zzf.zzv(this.zzb, false, str, (int) (com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - this.zzc));
            this.zzf.zzl.zzb(this.zzb, "error");
            this.zzf.zzo.zzb(this.zzb, "error");
            zzfko zzfkoVar = this.zzf.zzp;
            zzfka zzfkaVar = this.zzd;
            zzfkaVar.zzc(str);
            zzfkaVar.zzg(false);
            zzfkoVar.zzb(zzfkaVar.zzm());
            this.zze.zzc(Boolean.FALSE);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzblt
    public final void zzf() {
        synchronized (this.zza) {
            this.zzf.zzv(this.zzb, true, "", (int) (com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - this.zzc));
            this.zzf.zzl.zzd(this.zzb);
            this.zzf.zzo.zzd(this.zzb);
            zzfko zzfkoVar = this.zzf.zzp;
            zzfka zzfkaVar = this.zzd;
            zzfkaVar.zzg(true);
            zzfkoVar.zzb(zzfkaVar.zzm());
            this.zze.zzc(Boolean.TRUE);
        }
    }
}
