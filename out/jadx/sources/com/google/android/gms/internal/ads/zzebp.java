package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzebp implements zzgee {
    final /* synthetic */ zzbvm zza;

    zzebp(zzebq zzebqVar, zzbvm zzbvmVar) {
        this.zza = zzbvmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        try {
            this.zza.zze(com.google.android.gms.ads.internal.util.zzba.zzb(th));
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.zze.zzb("Ad service can't call client", e3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        try {
            this.zza.zzf((ParcelFileDescriptor) obj);
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.zze.zzb("Ad service can't call client", e3);
        }
    }
}
