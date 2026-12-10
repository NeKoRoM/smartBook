package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzbng implements zzbjr {
    final /* synthetic */ zzbmp zza;
    final /* synthetic */ com.google.android.gms.ads.internal.util.zzbx zzb;
    final /* synthetic */ zzbnu zzc;

    zzbng(zzbnu zzbnuVar, zzavc zzavcVar, zzbmp zzbmpVar, com.google.android.gms.ads.internal.util.zzbx zzbxVar) {
        this.zza = zzbmpVar;
        this.zzb = zzbxVar;
        this.zzc = zzbnuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjr
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /requestReload handler: Trying to acquire lock");
        synchronized (this.zzc.zza) {
            try {
                com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /requestReload handler: Lock acquired");
                com.google.android.gms.ads.internal.util.client.zzm.zzi("JS Engine is requesting an update");
                if (this.zzc.zzi == 0) {
                    com.google.android.gms.ads.internal.util.client.zzm.zzi("Starting reload.");
                    this.zzc.zzi = 2;
                    this.zzc.zzd(null);
                }
                this.zza.zzr("/requestReload", (zzbjr) this.zzb.zza());
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /requestReload handler: Lock released");
    }
}
