package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class zzcri {
    private final zzcze zza;

    @Nullable
    private final zzdbk zzb;

    public zzcri(zzcze zzczeVar, @Nullable zzdbk zzdbkVar) {
        this.zza = zzczeVar;
        this.zzb = zzdbkVar;
    }

    public final zzcze zza() {
        return this.zza;
    }

    @Nullable
    final zzdbk zzb() {
        return this.zzb;
    }

    final zzded zzc() {
        zzdbk zzdbkVar = this.zzb;
        return zzdbkVar != null ? new zzded(zzdbkVar, zzcaj.zzf) : new zzded(new zzcrh(this), zzcaj.zzf);
    }
}
