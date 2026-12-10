package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes14.dex */
@ParametersAreNonnullByDefault
public final class zzazm {
    private final float zza;
    private final float zzb;
    private final float zzc;
    private final float zzd;
    private final int zze;

    @VisibleForTesting
    public zzazm(float f3, float f4, float f5, float f6, int i3) {
        this.zza = f3;
        this.zzb = f4;
        this.zzc = f3 + f5;
        this.zzd = f4 + f6;
        this.zze = i3;
    }

    final float zza() {
        return this.zzd;
    }

    final float zzb() {
        return this.zza;
    }

    final float zzc() {
        return this.zzc;
    }

    final float zzd() {
        return this.zzb;
    }

    final int zze() {
        return this.zze;
    }
}
