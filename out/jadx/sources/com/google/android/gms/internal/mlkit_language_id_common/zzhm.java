package com.google.android.gms.internal.mlkit_language_id_common;

/* JADX INFO: loaded from: classes8.dex */
public final class zzhm {
    private Long zza;
    private zzhx zzb;
    private Boolean zzc;

    public final zzhm zza(Long l2) {
        this.zza = Long.valueOf(l2.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzhm zzb(zzhx zzhxVar) {
        this.zzb = zzhxVar;
        return this;
    }

    public final zzhm zzc(Boolean bool) {
        this.zzc = bool;
        return this;
    }

    public final zzho zzd() {
        return new zzho(this, null);
    }
}
