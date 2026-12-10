package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes11.dex */
public abstract class zzayg extends zzayd implements zzayh {
    public static zzayh zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.clearcut.IClearcut");
        return iInterfaceQueryLocalInterface instanceof zzayh ? (zzayh) iInterfaceQueryLocalInterface : new zzayf(iBinder);
    }
}
