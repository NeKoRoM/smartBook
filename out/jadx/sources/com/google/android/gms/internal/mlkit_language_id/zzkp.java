package com.google.android.gms.internal.mlkit_language_id;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes11.dex */
public final class zzkp extends zza implements zzkr {
    zzkp(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.nl.languageid.aidls.ILanguageIdentifierCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzkr
    public final zzko zzd(IObjectWrapper iObjectWrapper, zzku zzkuVar) throws RemoteException {
        zzko zzkoVar;
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, iObjectWrapper);
        zzc.zza(parcelZza, zzkuVar);
        Parcel parcelZzb = zzb(1, parcelZza);
        IBinder strongBinder = parcelZzb.readStrongBinder();
        if (strongBinder == null) {
            zzkoVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.nl.languageid.aidls.ILanguageIdentifier");
            zzkoVar = iInterfaceQueryLocalInterface instanceof zzko ? (zzko) iInterfaceQueryLocalInterface : new zzko(strongBinder);
        }
        parcelZzb.recycle();
        return zzkoVar;
    }
}
