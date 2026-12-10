package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzeyi implements zzevz {
    public zzeyi(zzbzn zzbznVar, zzges zzgesVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 47;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        final ListenableFuture listenableFutureZzh = zzgei.zzh(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfK)).booleanValue()) {
            listenableFutureZzh = zzgei.zzh(null);
        }
        final ListenableFuture listenableFutureZzh2 = zzgei.zzh(null);
        return zzgei.zzc(listenableFutureZzh, listenableFutureZzh2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzeyh
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzeyj((String) listenableFutureZzh.get(), (String) listenableFutureZzh2.get());
            }
        }, zzcaj.zza);
    }
}
