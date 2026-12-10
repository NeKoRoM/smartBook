package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes9.dex */
public class zzgdz extends zzgej {
    zzgdz() {
    }

    public static zzgdz zzu(ListenableFuture listenableFuture) {
        return listenableFuture instanceof zzgdz ? (zzgdz) listenableFuture : new zzgea(listenableFuture);
    }
}
