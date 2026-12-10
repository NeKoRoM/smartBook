package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: loaded from: classes3.dex */
final class zzuh {
    private final zztw zza;
    private final String zzb;
    private final String zzc;
    private final long zzd;

    public zzuh(zztw zztwVar, String str, String str2, long j3) {
        this.zza = zztwVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = j3;
    }

    public final long zza() {
        return this.zzd;
    }

    public final zztw zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzc;
    }

    public final boolean zze() {
        return System.currentTimeMillis() >= this.zzd;
    }
}
