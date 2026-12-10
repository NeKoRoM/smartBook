package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes4.dex */
public final class zzeux implements zzevz {
    private final String zza;

    zzeux(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 31;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        return zzgei.zzh(new zzeuy(this.zza));
    }
}
