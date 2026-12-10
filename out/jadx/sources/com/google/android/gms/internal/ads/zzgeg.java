package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zzgeg {
    private final boolean zza;
    private final zzfzo zzb;

    /* synthetic */ zzgeg(boolean z2, zzfzo zzfzoVar, zzgeh zzgehVar) {
        this.zza = z2;
        this.zzb = zzfzoVar;
    }

    public final ListenableFuture zza(Callable callable, Executor executor) {
        return new zzgdv(this.zzb, this.zza, executor, callable);
    }
}
