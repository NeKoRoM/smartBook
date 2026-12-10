package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes7.dex */
final class zzcna implements zzgee {
    final /* synthetic */ zzflr zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcnb zzc;

    zzcna(zzcnb zzcnbVar, zzflr zzflrVar, String str) {
        this.zza = zzflrVar;
        this.zzb = str;
        this.zzc = zzcnbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(final Throwable th) {
        this.zzc.zzg.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmy
            @Override // java.lang.Runnable
            public final void run() {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzjW)).booleanValue();
                zzcna zzcnaVar = this.zza;
                Throwable th2 = th;
                if (zBooleanValue) {
                    zzcnb zzcnbVar = zzcnaVar.zzc;
                    zzcnbVar.zzb = zzbuj.zzc(zzcnbVar.zzc);
                    zzcnaVar.zzc.zzb.zzh(th2, "AttributionReporting.registerSourceAndPingClickUrl");
                } else {
                    zzcnb zzcnbVar2 = zzcnaVar.zzc;
                    zzcnbVar2.zza = zzbuj.zza(zzcnbVar2.zzc);
                    zzcnaVar.zzc.zza.zzh(th2, "AttributionReportingSampled.registerSourceAndPingClickUrl");
                }
                zzcnaVar.zza.zzc(zzcnaVar.zzb, null);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        final String str = (String) obj;
        this.zzc.zzg.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmz
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza.zzc(str, null);
            }
        });
    }
}
