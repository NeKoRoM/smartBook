package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public final class zzbzf extends zzayc implements zzbzh {
    zzbzf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final IObjectWrapper zze(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, String str, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzf(parcelZza, iObjectWrapper);
        zzaye.zzf(parcelZza, iObjectWrapper2);
        parcelZza.writeString(str);
        zzaye.zzf(parcelZza, iObjectWrapper3);
        Parcel parcelZzdb = zzdb(11, parcelZza);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzdb.readStrongBinder());
        parcelZzdb.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzf(IObjectWrapper iObjectWrapper, zzbzl zzbzlVar, zzbze zzbzeVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzf(parcelZza, iObjectWrapper);
        zzaye.zzd(parcelZza, zzbzlVar);
        zzaye.zzf(parcelZza, zzbzeVar);
        zzdc(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzg(zzbue zzbueVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzd(parcelZza, zzbueVar);
        zzdc(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzh(List list, IObjectWrapper iObjectWrapper, zzbtv zzbtvVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzaye.zzf(parcelZza, iObjectWrapper);
        zzaye.zzf(parcelZza, zzbtvVar);
        zzdc(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzi(List list, IObjectWrapper iObjectWrapper, zzbtv zzbtvVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzaye.zzf(parcelZza, iObjectWrapper);
        zzaye.zzf(parcelZza, zzbtvVar);
        zzdc(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzj(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzf(parcelZza, iObjectWrapper);
        zzdc(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzk(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzaye.zzf(parcelZza, iObjectWrapper);
        zzdc(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzl(List list, IObjectWrapper iObjectWrapper, zzbtv zzbtvVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzaye.zzf(parcelZza, iObjectWrapper);
        zzaye.zzf(parcelZza, zzbtvVar);
        zzdc(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbzh
    public final void zzm(List list, IObjectWrapper iObjectWrapper, zzbtv zzbtvVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeTypedList(list);
        zzaye.zzf(parcelZza, iObjectWrapper);
        zzaye.zzf(parcelZza, zzbtvVar);
        zzdc(5, parcelZza);
    }
}
