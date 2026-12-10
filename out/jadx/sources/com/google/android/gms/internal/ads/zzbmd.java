package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes11.dex */
public abstract class zzbmd extends zzayd implements zzbme {
    public zzbmd() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        zzbmh zzbmfVar;
        if (i3 == 3) {
            com.google.android.gms.ads.internal.client.zzeb zzebVarZzb = zzb();
            parcel2.writeNoException();
            zzaye.zzf(parcel2, zzebVarZzb);
            return true;
        }
        if (i3 == 4) {
            zzd();
            parcel2.writeNoException();
            return true;
        }
        if (i3 == 5) {
            IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                zzbmfVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                zzbmfVar = iInterfaceQueryLocalInterface instanceof zzbmh ? (zzbmh) iInterfaceQueryLocalInterface : new zzbmf(strongBinder);
            }
            zzaye.zzc(parcel);
            zzf(iObjectWrapperAsInterface, zzbmfVar);
            parcel2.writeNoException();
            return true;
        }
        if (i3 == 6) {
            IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            zzaye.zzc(parcel);
            zze(iObjectWrapperAsInterface2);
            parcel2.writeNoException();
            return true;
        }
        if (i3 != 7) {
            return false;
        }
        zzbfv zzbfvVarZzc = zzc();
        parcel2.writeNoException();
        zzaye.zzf(parcel2, zzbfvVarZzc);
        return true;
    }
}
