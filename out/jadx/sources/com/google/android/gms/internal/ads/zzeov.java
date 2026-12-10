package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class zzeov {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    @Nullable
    private zzeou zzb;

    @Nullable
    final zzeou zza() {
        return this.zzb;
    }

    final void zzb(zzeou zzeouVar) {
        this.zzb = zzeouVar;
    }

    public final void zzc(boolean z2) {
        this.zza.set(true);
    }

    public final boolean zzd() {
        return this.zza.get();
    }
}
