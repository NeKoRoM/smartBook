package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzcaj;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzb {
    private final Runnable zza = new zza(this);
    private volatile Thread zzb;

    public abstract void zza();

    public ListenableFuture zzb() {
        return zzcaj.zza.zza(this.zza);
    }
}
