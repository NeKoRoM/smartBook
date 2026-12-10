package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: loaded from: classes.dex */
public final class zzoa {
    private Long zza;
    private zzop zzb;
    private Boolean zzc;

    public final zzoa zza(Long l2) {
        this.zza = Long.valueOf(l2.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzoa zzb(zzop zzopVar) {
        this.zzb = zzopVar;
        return this;
    }

    public final zzoa zzc(Boolean bool) {
        this.zzc = bool;
        return this;
    }

    public final zzoc zzd() {
        return new zzoc(this, null);
    }
}
