package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class zzbku extends zzayc implements zzbkw {
    zzbku(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsManagerCreator");
    }

    @Override // com.google.android.gms.internal.ads.zzbkw
    public final zzbkt zze(IObjectWrapper iObjectWrapper, zzbpg zzbpgVar, int i3, zzbkq zzbkqVar) throws RemoteException {
        zzbkt zzbkrVar;
        Parcel parcelZza = zza();
        zzaye.zzf(parcelZza, iObjectWrapper);
        zzaye.zzf(parcelZza, zzbpgVar);
        parcelZza.writeInt(243799000);
        zzaye.zzf(parcelZza, zzbkqVar);
        Parcel parcelZzdb = zzdb(1, parcelZza);
        IBinder strongBinder = parcelZzdb.readStrongBinder();
        if (strongBinder == null) {
            zzbkrVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
            zzbkrVar = iInterfaceQueryLocalInterface instanceof zzbkt ? (zzbkt) iInterfaceQueryLocalInterface : new zzbkr(strongBinder);
        }
        parcelZzdb.recycle();
        return zzbkrVar;
    }
}
