package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final class zzfjb {
    public static final zzfjh zza(Callable callable, Object obj, zzfjj zzfjjVar) {
        return zzb(callable, zzfjjVar.zzb, obj, zzfjjVar);
    }

    public static final zzfjh zzb(Callable callable, zzges zzgesVar, Object obj, zzfjj zzfjjVar) {
        return new zzfjh(zzfjjVar, obj, zzfjj.zza, Collections.emptyList(), zzgesVar.zzb(callable));
    }

    public static final zzfjh zzc(ListenableFuture listenableFuture, Object obj, zzfjj zzfjjVar) {
        return new zzfjh(zzfjjVar, obj, zzfjj.zza, Collections.emptyList(), listenableFuture);
    }

    public static final zzfjh zzd(final zzfiw zzfiwVar, zzges zzgesVar, Object obj, zzfjj zzfjjVar) {
        return zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzfja
            @Override // java.util.concurrent.Callable
            public final Object call() throws Exception {
                zzfiwVar.zza();
                return null;
            }
        }, zzgesVar, obj, zzfjjVar);
    }
}
