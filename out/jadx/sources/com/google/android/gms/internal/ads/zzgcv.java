package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes10.dex */
final class zzgcv extends zzgcx {
    zzgcv(ListenableFuture listenableFuture, Class cls, zzgdp zzgdpVar) {
        super(listenableFuture, cls, zzgdpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgcx
    final /* bridge */ /* synthetic */ Object zze(Object obj, Throwable th) throws Exception {
        zzgdp zzgdpVar = (zzgdp) obj;
        ListenableFuture listenableFutureZza = zzgdpVar.zza(th);
        zzfwq.zzd(listenableFutureZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgdpVar);
        return listenableFutureZza;
    }

    @Override // com.google.android.gms.internal.ads.zzgcx
    final /* synthetic */ void zzf(Object obj) {
        zzs((ListenableFuture) obj);
    }
}
