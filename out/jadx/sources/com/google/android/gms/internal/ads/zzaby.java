package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes10.dex */
public final class zzaby {
    private final long zza;
    private final long zzb;
    private final long zzc;
    private long zzd = 0;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    protected zzaby(long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        this.zza = j3;
        this.zzb = j4;
        this.zze = j6;
        this.zzf = j7;
        this.zzg = j8;
        this.zzc = j9;
        this.zzh = zzf(j4, 0L, j6, j7, j8, j9);
    }

    protected static long zzf(long j3, long j4, long j5, long j6, long j7, long j8) {
        if (j6 + 1 >= j7 || 1 + j4 >= j5) {
            return j6;
        }
        long j9 = (long) ((j3 - j4) * ((j7 - j6) / (j5 - j4)));
        return Math.max(j6, Math.min(((j6 + j9) - j8) - (j9 / 20), j7 - 1));
    }

    static /* bridge */ /* synthetic */ void zzg(zzaby zzabyVar, long j3, long j4) {
        zzabyVar.zze = j3;
        zzabyVar.zzg = j4;
        zzabyVar.zzi();
    }

    static /* bridge */ /* synthetic */ void zzh(zzaby zzabyVar, long j3, long j4) {
        zzabyVar.zzd = j3;
        zzabyVar.zzf = j4;
        zzabyVar.zzi();
    }

    private final void zzi() {
        this.zzh = zzf(this.zzb, this.zzd, this.zze, this.zzf, this.zzg, this.zzc);
    }
}
