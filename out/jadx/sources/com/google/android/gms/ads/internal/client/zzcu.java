package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzayc;
import com.google.android.gms.internal.ads.zzaye;
import com.google.android.gms.internal.ads.zzbpf;
import com.google.android.gms.internal.ads.zzbpg;

/* JADX INFO: loaded from: classes5.dex */
public final class zzcu extends zzayc implements zzcw {
    zzcu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    @Override // com.google.android.gms.ads.internal.client.zzcw
    public final zzbpg getAdapterCreator() throws RemoteException {
        Parcel parcelZzdb = zzdb(2, zza());
        zzbpg zzbpgVarZzf = zzbpf.zzf(parcelZzdb.readStrongBinder());
        parcelZzdb.recycle();
        return zzbpgVarZzf;
    }

    @Override // com.google.android.gms.ads.internal.client.zzcw
    public final zzfb getLiteSdkVersion() throws RemoteException {
        Parcel parcelZzdb = zzdb(1, zza());
        zzfb zzfbVar = (zzfb) zzaye.zza(parcelZzdb, zzfb.CREATOR);
        parcelZzdb.recycle();
        return zzfbVar;
    }
}
