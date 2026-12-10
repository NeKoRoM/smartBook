package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes12.dex */
public abstract class zzbqs extends zzayd implements zzbqt {
    public zzbqs() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 == 1) {
            IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
            zzaye.zzc(parcel);
            zzg(iObjectWrapperAsInterface);
        } else if (i3 == 2) {
            String string = parcel.readString();
            zzaye.zzc(parcel);
            zze(string);
        } else if (i3 == 3) {
            com.google.android.gms.ads.internal.client.zze zzeVar = (com.google.android.gms.ads.internal.client.zze) zzaye.zza(parcel, com.google.android.gms.ads.internal.client.zze.CREATOR);
            zzaye.zzc(parcel);
            zzf(zzeVar);
        } else {
            if (i3 != 4) {
                return false;
            }
            zzbpp zzbppVarZzb = zzbpo.zzb(parcel.readStrongBinder());
            zzaye.zzc(parcel);
            zzh(zzbppVarZzb);
        }
        parcel2.writeNoException();
        return true;
    }
}
