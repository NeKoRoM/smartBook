package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes13.dex */
public final class zzbaz extends zzayc implements IInterface {
    zzbaz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final long zze(zzbax zzbaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzd(parcelZza, zzbaxVar);
        Parcel parcelZzdb = zzdb(3, parcelZza);
        long j3 = parcelZzdb.readLong();
        parcelZzdb.recycle();
        return j3;
    }

    public final zzbau zzf(zzbax zzbaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzd(parcelZza, zzbaxVar);
        Parcel parcelZzdb = zzdb(1, parcelZza);
        zzbau zzbauVar = (zzbau) zzaye.zza(parcelZzdb, zzbau.CREATOR);
        parcelZzdb.recycle();
        return zzbauVar;
    }

    public final zzbau zzg(zzbax zzbaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzd(parcelZza, zzbaxVar);
        Parcel parcelZzdb = zzdb(2, parcelZza);
        zzbau zzbauVar = (zzbau) zzaye.zza(parcelZzdb, zzbau.CREATOR);
        parcelZzdb.recycle();
        return zzbauVar;
    }
}
