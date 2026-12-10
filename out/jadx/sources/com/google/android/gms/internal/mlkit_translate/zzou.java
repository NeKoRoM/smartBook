package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: loaded from: classes12.dex */
public final class zzou {
    private zzpg zza;
    private Long zzb;
    private zzop zzc;
    private zzov zzd;
    private Long zze;

    public final zzou zzb(Long l2) {
        this.zze = l2;
        return this;
    }

    public final zzou zzc(zzov zzovVar) {
        this.zzd = zzovVar;
        return this;
    }

    public final zzou zzd(zzop zzopVar) {
        this.zzc = zzopVar;
        return this;
    }

    public final zzou zze(zzpg zzpgVar) {
        this.zza = zzpgVar;
        return this;
    }

    public final zzou zzf(Long l2) {
        this.zzb = Long.valueOf(l2.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzox zzh() {
        return new zzox(this, null);
    }
}
