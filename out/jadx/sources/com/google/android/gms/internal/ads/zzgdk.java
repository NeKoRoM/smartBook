package com.google.android.gms.internal.ads;

import androidx.concurrent.futures.AbstractC1864a;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes13.dex */
final class zzgdk extends zzgdj {
    final AtomicReferenceFieldUpdater zza;
    final AtomicIntegerFieldUpdater zzb;

    zzgdk(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        super(null);
        this.zza = atomicReferenceFieldUpdater;
        this.zzb = atomicIntegerFieldUpdater;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    final int zza(zzgdn zzgdnVar) {
        return this.zzb.decrementAndGet(zzgdnVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    final void zzb(zzgdn zzgdnVar, @CheckForNull Set set, Set set2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.zza;
            if (AbstractC1864a.m23946a(atomicReferenceFieldUpdater, zzgdnVar, null, set2)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(zzgdnVar) == null);
    }
}
