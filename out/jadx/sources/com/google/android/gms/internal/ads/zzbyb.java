package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes14.dex */
final class zzbyb implements zzgee {
    final /* synthetic */ ListenableFuture zza;

    zzbyb(zzbyc zzbycVar, ListenableFuture listenableFuture) {
        this.zza = listenableFuture;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        zzbyc.zzc.remove(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzbyc.zzc.remove(this.zza);
    }
}
