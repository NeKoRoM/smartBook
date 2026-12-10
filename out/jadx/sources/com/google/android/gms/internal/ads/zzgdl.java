package com.google.android.gms.internal.ads;

import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes14.dex */
final class zzgdl extends zzgdj {
    private zzgdl() {
        throw null;
    }

    /* synthetic */ zzgdl(zzgdm zzgdmVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    final int zza(zzgdn zzgdnVar) {
        int i3;
        synchronized (zzgdnVar) {
            i3 = zzgdnVar.remaining - 1;
            zzgdnVar.remaining = i3;
        }
        return i3;
    }

    @Override // com.google.android.gms.internal.ads.zzgdj
    final void zzb(zzgdn zzgdnVar, @CheckForNull Set set, Set set2) {
        synchronized (zzgdnVar) {
            try {
                if (zzgdnVar.seenExceptions == null) {
                    zzgdnVar.seenExceptions = set2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
