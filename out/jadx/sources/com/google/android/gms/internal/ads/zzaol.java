package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes11.dex */
final class zzaol implements zzadq {
    private final zzaoi zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;

    public zzaol(zzaoi zzaoiVar, int i3, long j3, long j4) {
        this.zza = zzaoiVar;
        this.zzb = i3;
        this.zzc = j3;
        long j5 = (j4 - j3) / ((long) zzaoiVar.zzd);
        this.zzd = j5;
        this.zze = zzb(j5);
    }

    private final long zzb(long j3) {
        return zzen.zzu(j3 * ((long) this.zzb), 1000000L, this.zza.zzc, RoundingMode.FLOOR);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final long zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final zzado zzg(long j3) {
        long jMax = Math.max(0L, Math.min((((long) this.zza.zzc) * j3) / (((long) this.zzb) * 1000000), this.zzd - 1));
        long j4 = ((long) this.zza.zzd) * jMax;
        long jZzb = zzb(jMax);
        zzadr zzadrVar = new zzadr(jZzb, this.zzc + j4);
        if (jZzb >= j3 || jMax == this.zzd - 1) {
            return new zzado(zzadrVar, zzadrVar);
        }
        long j5 = jMax + 1;
        return new zzado(zzadrVar, new zzadr(zzb(j5), this.zzc + (j5 * ((long) this.zza.zzd))));
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final boolean zzh() {
        return true;
    }
}
