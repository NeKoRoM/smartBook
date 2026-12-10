package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfrb extends zzayc implements IInterface {
    zzfrb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    public final zzfqz zze(zzfqx zzfqxVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzd(parcelZza, zzfqxVar);
        Parcel parcelZzdb = zzdb(1, parcelZza);
        zzfqz zzfqzVar = (zzfqz) zzaye.zza(parcelZzdb, zzfqz.CREATOR);
        parcelZzdb.recycle();
        return zzfqzVar;
    }

    public final zzfri zzf(zzfrg zzfrgVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzd(parcelZza, zzfrgVar);
        Parcel parcelZzdb = zzdb(3, parcelZza);
        zzfri zzfriVar = (zzfri) zzaye.zza(parcelZzdb, zzfri.CREATOR);
        parcelZzdb.recycle();
        return zzfriVar;
    }

    public final void zzg(zzfqu zzfquVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzd(parcelZza, zzfquVar);
        zzdc(2, parcelZza);
    }
}
