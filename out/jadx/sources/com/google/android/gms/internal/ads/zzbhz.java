package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
final class zzbhz extends zzbhb {
    final /* synthetic */ zzbic zza;

    /* synthetic */ zzbhz(zzbic zzbicVar, zzbib zzbibVar) {
        this.zza = zzbicVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhc
    public final void zze(zzbgs zzbgsVar, String str) {
        zzbic zzbicVar = this.zza;
        if (zzbicVar.zzb == null) {
            return;
        }
        zzbicVar.zzb.zzb(zzbicVar.zzf(zzbgsVar), str);
    }
}
