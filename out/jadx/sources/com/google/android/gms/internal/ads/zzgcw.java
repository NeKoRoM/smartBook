package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes9.dex */
final class zzgcw extends zzgcx {
    zzgcw(ListenableFuture listenableFuture, Class cls, zzfwh zzfwhVar) {
        super(listenableFuture, cls, zzfwhVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgcx
    final /* synthetic */ Object zze(Object obj, Throwable th) throws Exception {
        return ((zzfwh) obj).apply(th);
    }

    @Override // com.google.android.gms.internal.ads.zzgcx
    final void zzf(Object obj) {
        zzc(obj);
    }
}
