package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayd;
import com.google.android.gms.internal.ads.zzaye;
import com.google.android.gms.internal.ads.zzbaf;
import com.google.android.gms.internal.ads.zzbpf;
import com.google.android.gms.internal.ads.zzbpg;
import com.google.android.gms.internal.ads.zzbxc;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zzch extends zzayd implements zzci {
    public zzch() {
        super("com.google.android.gms.ads.internal.client.IAdPreloader");
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        zzcf zzcdVar;
        switch (i3) {
            case 1:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzft.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zzcdVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloadCallback");
                    zzcdVar = iInterfaceQueryLocalInterface instanceof zzcf ? (zzcf) iInterfaceQueryLocalInterface : new zzcd(strongBinder);
                }
                zzaye.zzc(parcel);
                zzi(arrayListCreateTypedArrayList, zzcdVar);
                parcel2.writeNoException();
                return true;
            case 2:
                String string = parcel.readString();
                zzaye.zzc(parcel);
                boolean zZzl = zzl(string);
                parcel2.writeNoException();
                parcel2.writeInt(zZzl ? 1 : 0);
                return true;
            case 3:
                String string2 = parcel.readString();
                zzaye.zzc(parcel);
                zzbxc zzbxcVarZzg = zzg(string2);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbxcVarZzg);
                return true;
            case 4:
                String string3 = parcel.readString();
                zzaye.zzc(parcel);
                boolean zZzj = zzj(string3);
                parcel2.writeNoException();
                parcel2.writeInt(zZzj ? 1 : 0);
                return true;
            case 5:
                String string4 = parcel.readString();
                zzaye.zzc(parcel);
                zzbaf zzbafVarZze = zze(string4);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbafVarZze);
                return true;
            case 6:
                String string5 = parcel.readString();
                zzaye.zzc(parcel);
                boolean zZzk = zzk(string5);
                parcel2.writeNoException();
                parcel2.writeInt(zZzk ? 1 : 0);
                return true;
            case 7:
                String string6 = parcel.readString();
                zzaye.zzc(parcel);
                zzby zzbyVarZzf = zzf(string6);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbyVarZzf);
                return true;
            case 8:
                zzbpg zzbpgVarZzf = zzbpf.zzf(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzh(zzbpgVarZzf);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
