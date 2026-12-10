package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes12.dex */
final class zzbnk implements zzcaq {
    final /* synthetic */ zzbnt zza;
    final /* synthetic */ zzfka zzb;
    final /* synthetic */ zzbnu zzc;

    zzbnk(zzbnu zzbnuVar, zzbnt zzbntVar, zzfka zzfkaVar) {
        this.zza = zzbntVar;
        this.zzb = zzfkaVar;
        this.zzc = zzbnuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcaq
    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Trying to acquire lock");
        synchronized (this.zzc.zza) {
            try {
                com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Lock acquired");
                this.zzc.zzi = 1;
                com.google.android.gms.ads.internal.util.zze.zza("Failed loading new engine. Marking new engine destroyable.");
                this.zza.zzb();
                if (((Boolean) zzbeg.zzd.zze()).booleanValue()) {
                    zzbnu zzbnuVar = this.zzc;
                    if (zzbnuVar.zze != null) {
                        zzfko zzfkoVar = zzbnuVar.zze;
                        zzfka zzfkaVar = this.zzb;
                        zzfkaVar.zzc("Failed loading new engine");
                        zzfkaVar.zzg(false);
                        zzfkoVar.zzb(zzfkaVar.zzm());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.zza("loadNewJavascriptEngine (failure): Lock released");
    }
}
