package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class zzget implements Executor {
    final /* synthetic */ Executor zza;
    final /* synthetic */ zzgcy zzb;

    zzget(Executor executor, zzgcy zzgcyVar) {
        this.zza = executor;
        this.zzb = zzgcyVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.zza.execute(runnable);
        } catch (RejectedExecutionException e3) {
            this.zzb.zzd(e3);
        }
    }
}
