package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zzbmg extends zzayd implements zzbmh {
    public zzbmg() {
        super("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        if (i3 != 1) {
            if (i3 != 2) {
                return false;
            }
            parcel.readInt();
            zzaye.zzc(parcel);
        }
        parcel2.writeNoException();
        return true;
    }
}
