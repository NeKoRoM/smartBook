package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes14.dex */
public class zzgec extends zzged {
    private final ListenableFuture zza;

    protected zzgec(ListenableFuture listenableFuture) {
        this.zza = listenableFuture;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb, com.google.android.gms.internal.ads.zzfzf
    protected final /* synthetic */ Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzged, com.google.android.gms.internal.ads.zzgeb
    protected final /* synthetic */ Future zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzged
    protected final ListenableFuture zzc() {
        return this.zza;
    }
}
