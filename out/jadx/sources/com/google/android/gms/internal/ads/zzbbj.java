package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public final class zzbbj {
    private final InputStream zza;
    private final boolean zzb;
    private final boolean zzc;
    private final long zzd;
    private final boolean zze;

    private zzbbj(InputStream inputStream, boolean z2, boolean z3, long j3, boolean z4) {
        this.zza = inputStream;
        this.zzb = z2;
        this.zzc = z3;
        this.zzd = j3;
        this.zze = z4;
    }

    public static zzbbj zzb(InputStream inputStream, boolean z2, boolean z3, long j3, boolean z4) {
        return new zzbbj(inputStream, z2, z3, j3, z4);
    }

    public final long zza() {
        return this.zzd;
    }

    public final InputStream zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzb;
    }

    public final boolean zze() {
        return this.zze;
    }

    public final boolean zzf() {
        return this.zzc;
    }
}
