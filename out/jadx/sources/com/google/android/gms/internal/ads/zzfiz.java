package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class zzfiz {
    final /* synthetic */ zzfjj zza;
    private final Object zzb;
    private final List zzc;

    /* synthetic */ zzfiz(zzfjj zzfjjVar, Object obj, List list, zzfji zzfjiVar) {
        this.zza = zzfjjVar;
        this.zzb = obj;
        this.zzc = list;
    }

    public final zzfjh zza(Callable callable) {
        zzgeg zzgegVarZzb = zzgei.zzb(this.zzc);
        ListenableFuture listenableFutureZza = zzgegVarZzb.zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzfiy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return null;
            }
        }, zzcaj.zzf);
        ListenableFuture listenableFutureZza2 = zzgegVarZzb.zza(callable, this.zza.zzb);
        return new zzfjh(this.zza, this.zzb, listenableFutureZza, this.zzc, listenableFutureZza2);
    }
}
