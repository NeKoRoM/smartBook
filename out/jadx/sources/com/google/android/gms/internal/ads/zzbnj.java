package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbnj implements zzcas {
    final /* synthetic */ zzbnt zza;
    final /* synthetic */ zzfka zzb;
    final /* synthetic */ zzbnu zzc;

    zzbnj(zzbnu zzbnuVar, zzbnt zzbntVar, zzfka zzfkaVar) {
        this.zza = zzbntVar;
        this.zzb = zzfkaVar;
        this.zzc = zzbnuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcas
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Trying to acquire lock");
        synchronized (this.zzc.zza) {
            try {
                com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Lock acquired");
                this.zzc.zzi = 0;
                zzbnu zzbnuVar = this.zzc;
                if (zzbnuVar.zzh != null && this.zza != zzbnuVar.zzh) {
                    com.google.android.gms.ads.internal.util.zze.zza("New JS engine is loaded, marking previous one as destroyable.");
                    this.zzc.zzh.zzb();
                }
                this.zzc.zzh = this.zza;
                if (((Boolean) zzbeg.zzd.zze()).booleanValue()) {
                    zzbnu zzbnuVar2 = this.zzc;
                    if (zzbnuVar2.zze != null) {
                        zzfko zzfkoVar = zzbnuVar2.zze;
                        zzfka zzfkaVar = this.zzb;
                        zzfkaVar.zzg(true);
                        zzfkoVar.zzb(zzfkaVar.zzm());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (success): Lock released");
    }
}
