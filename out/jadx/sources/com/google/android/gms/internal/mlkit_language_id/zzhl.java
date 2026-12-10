package com.google.android.gms.internal.mlkit_language_id;

/* JADX INFO: loaded from: classes7.dex */
public final class zzhl {
    private Long zza;
    private zzhu zzb;

    public final zzhl zza(Long l2) {
        this.zza = Long.valueOf(l2.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzhl zzb(zzhu zzhuVar) {
        this.zzb = zzhuVar;
        return this;
    }

    public final zzhn zzc() {
        return new zzhn(this, null);
    }
}
