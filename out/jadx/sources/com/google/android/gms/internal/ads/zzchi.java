package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzchi extends zzayd implements zzchj {
    public static zzchj zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.measurement.IMeasurementManager");
        return iInterfaceQueryLocalInterface instanceof zzchj ? (zzchj) iInterfaceQueryLocalInterface : new zzchh(iBinder);
    }
}
