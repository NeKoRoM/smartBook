package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfgn {
    private final Deque zza = new LinkedBlockingDeque();
    private final Callable zzb;
    private final zzges zzc;

    public zzfgn(Callable callable, zzges zzgesVar) {
        this.zzb = callable;
        this.zzc = zzgesVar;
    }

    public final synchronized ListenableFuture zza() {
        zzc(1);
        return (ListenableFuture) this.zza.poll();
    }

    public final synchronized void zzb(ListenableFuture listenableFuture) {
        this.zza.addFirst(listenableFuture);
    }

    public final synchronized void zzc(int i3) {
        int size = i3 - this.zza.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.zza.add(this.zzc.zzb(this.zzb));
        }
    }
}
