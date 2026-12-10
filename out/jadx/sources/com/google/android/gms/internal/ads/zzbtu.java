package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public abstract class zzbtu extends zzayd implements zzbtv {
    public zzbtu() {
        super("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
    }

    public static zzbtv zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.query.IUpdateUrlsCallback");
        return iInterfaceQueryLocalInterface instanceof zzbtv ? (zzbtv) iInterfaceQueryLocalInterface : new zzbtt(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 == 1) {
            ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
            zzaye.zzc(parcel);
            zzf(arrayListCreateTypedArrayList);
        } else {
            if (i3 != 2) {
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
