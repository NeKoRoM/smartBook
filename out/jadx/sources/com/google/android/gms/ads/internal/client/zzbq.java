package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayd;
import com.google.android.gms.internal.ads.zzaye;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zzbq extends zzayd implements zzbr {
    public zzbq() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 == 1) {
            zzm zzmVar = (zzm) zzaye.zza(parcel, zzm.CREATOR);
            zzaye.zzc(parcel);
            zzg(zzmVar);
            parcel2.writeNoException();
        } else if (i3 == 2) {
            String strZze = zze();
            parcel2.writeNoException();
            parcel2.writeString(strZze);
        } else if (i3 == 3) {
            boolean zZzi = zzi();
            parcel2.writeNoException();
            int i5 = zzaye.zza;
            parcel2.writeInt(zZzi ? 1 : 0);
        } else if (i3 == 4) {
            String strZzf = zzf();
            parcel2.writeNoException();
            parcel2.writeString(strZzf);
        } else {
            if (i3 != 5) {
                return false;
            }
            zzm zzmVar2 = (zzm) zzaye.zza(parcel, zzm.CREATOR);
            int i6 = parcel.readInt();
            zzaye.zzc(parcel);
            zzh(zzmVar2, i6);
            parcel2.writeNoException();
        }
        return true;
    }
}
