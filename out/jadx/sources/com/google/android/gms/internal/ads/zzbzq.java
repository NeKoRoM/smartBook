package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes14.dex */
public final class zzbzq {
    public final ListenableFuture zza(Context context, int i3) {
        zzcao zzcaoVar = new zzcao();
        com.google.android.gms.ads.internal.client.zzbc.zzb();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzu(context)) {
            zzcaj.zza.execute(new zzbzp(this, context, zzcaoVar));
        }
        return zzcaoVar;
    }
}
