package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzbpf extends zzayd implements zzbpg {
    public zzbpf() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static zzbpg zzf(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof zzbpg ? (zzbpg) iInterfaceQueryLocalInterface : new zzbpe(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 == 1) {
            String string = parcel.readString();
            zzaye.zzc(parcel);
            zzbpj zzbpjVarZzb = zzb(string);
            parcel2.writeNoException();
            zzaye.zzf(parcel2, zzbpjVarZzb);
        } else if (i3 == 2) {
            String string2 = parcel.readString();
            zzaye.zzc(parcel);
            boolean zZze = zze(string2);
            parcel2.writeNoException();
            parcel2.writeInt(zZze ? 1 : 0);
        } else if (i3 == 3) {
            String string3 = parcel.readString();
            zzaye.zzc(parcel);
            zzbrf zzbrfVarZzc = zzc(string3);
            parcel2.writeNoException();
            zzaye.zzf(parcel2, zzbrfVarZzc);
        } else {
            if (i3 != 4) {
                return false;
            }
            String string4 = parcel.readString();
            zzaye.zzc(parcel);
            boolean zZzd = zzd(string4);
            parcel2.writeNoException();
            parcel2.writeInt(zZzd ? 1 : 0);
        }
        return true;
    }
}
