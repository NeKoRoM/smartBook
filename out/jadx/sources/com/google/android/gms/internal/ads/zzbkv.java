package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes12.dex */
public abstract class zzbkv extends zzayd implements zzbkw {
    public static zzbkw zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsManagerCreator");
        return iInterfaceQueryLocalInterface instanceof zzbkw ? (zzbkw) iInterfaceQueryLocalInterface : new zzbku(iBinder);
    }
}
