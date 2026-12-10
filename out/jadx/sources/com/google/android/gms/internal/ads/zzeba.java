package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes13.dex */
final class zzeba implements zzgee {
    final /* synthetic */ zzbuz zza;
    final /* synthetic */ zzbvq zzb;

    zzeba(zzebg zzebgVar, zzbvq zzbvqVar, zzbuz zzbuzVar) {
        this.zzb = zzbvqVar;
        this.zza = zzbuzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        try {
            this.zzb.zze(com.google.android.gms.ads.internal.util.zzba.zzb(th));
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        try {
            this.zzb.zzf((String) obj, this.zza);
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.zze.zzb("Service can't call client", e3);
        }
    }
}
