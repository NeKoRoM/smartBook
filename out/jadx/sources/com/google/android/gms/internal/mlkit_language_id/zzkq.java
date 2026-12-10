package com.google.android.gms.internal.mlkit_language_id;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzkq extends zzb implements zzkr {
    public static zzkr zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.nl.languageid.aidls.ILanguageIdentifierCreator");
        return iInterfaceQueryLocalInterface instanceof zzkr ? (zzkr) iInterfaceQueryLocalInterface : new zzkp(iBinder);
    }
}
