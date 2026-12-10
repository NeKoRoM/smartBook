package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class zzbzd extends zzayd implements zzbze {
    public zzbzd() {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 == 1) {
            parcel.readString();
            parcel.readString();
            zzaye.zzc(parcel);
        } else if (i3 == 2) {
            String string = parcel.readString();
            zzaye.zzc(parcel);
            zzb(string);
        } else {
            if (i3 != 3) {
                return false;
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Bundle bundle = (Bundle) zzaye.zza(parcel, Bundle.CREATOR);
            zzaye.zzc(parcel);
            zzc(string2, string3, bundle);
        }
        parcel2.writeNoException();
        return true;
    }
}
