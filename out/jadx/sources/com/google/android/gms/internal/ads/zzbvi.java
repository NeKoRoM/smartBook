package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbvi extends zzayd implements zzbvj {
    public zzbvi() {
        super("com.google.android.gms.ads.internal.request.IAdsService");
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        zzbvm zzbvkVar = null;
        if (i3 == 1) {
            zzbuv zzbuvVar = (zzbuv) zzaye.zza(parcel, zzbuv.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
                zzbvkVar = iInterfaceQueryLocalInterface instanceof zzbvm ? (zzbvm) iInterfaceQueryLocalInterface : new zzbvk(strongBinder);
            }
            zzaye.zzc(parcel);
            zzf(zzbuvVar, zzbvkVar);
        } else if (i3 == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
                if (iInterfaceQueryLocalInterface2 instanceof zzbvm) {
                }
            }
            zzaye.zzc(parcel);
        } else {
            if (i3 != 3) {
                return false;
            }
            zzbvb zzbvbVar = (zzbvb) zzaye.zza(parcel, zzbvb.CREATOR);
            IBinder strongBinder3 = parcel.readStrongBinder();
            if (strongBinder3 != null) {
                IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdsServiceResponseListener");
                zzbvkVar = iInterfaceQueryLocalInterface3 instanceof zzbvm ? (zzbvm) iInterfaceQueryLocalInterface3 : new zzbvk(strongBinder3);
            }
            zzaye.zzc(parcel);
            zze(zzbvbVar, zzbvkVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
