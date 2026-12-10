package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzbls extends zzayd implements zzblt {
    public zzbls() {
        super("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
    }

    public static zzblt zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
        return iInterfaceQueryLocalInterface instanceof zzblt ? (zzblt) iInterfaceQueryLocalInterface : new zzblr(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 == 2) {
            zzf();
        } else {
            if (i3 != 3) {
                return false;
            }
            String string = parcel.readString();
            zzaye.zzc(parcel);
            zze(string);
        }
        parcel2.writeNoException();
        return true;
    }
}
