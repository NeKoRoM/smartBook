package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes13.dex */
public final class zzbli extends zzayc implements IInterface {
    zzbli(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    public final void zze(zzblc zzblcVar, zzblh zzblhVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzd(parcelZza, zzblcVar);
        zzaye.zzf(parcelZza, zzblhVar);
        zzdd(2, parcelZza);
    }
}
