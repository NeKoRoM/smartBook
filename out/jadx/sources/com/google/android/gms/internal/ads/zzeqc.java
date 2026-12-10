package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes9.dex */
public final class zzeqc implements zzevz {
    private final zzffo zza;

    zzeqc(zzges zzgesVar, zzffo zzffoVar) {
        this.zza = zzffoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 58;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        return zzgei.zzh(new zzeqd(this.zza.zzp));
    }
}
