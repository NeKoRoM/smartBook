package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes13.dex */
public class zzacf implements zzadq {
    private final long zza;
    private final long zzb;
    private final int zzc;
    private final long zzd;
    private final int zze;
    private final long zzf;

    public zzacf(long j3, long j4, int i3, int i4, boolean z2) {
        long jZzc;
        this.zza = j3;
        this.zzb = j4;
        this.zzc = i4 == -1 ? 1 : i4;
        this.zze = i3;
        if (j3 == -1) {
            this.zzd = -1L;
            jZzc = C16907C.TIME_UNSET;
        } else {
            this.zzd = j3 - j4;
            jZzc = zzc(j3, j4, i3);
        }
        this.zzf = jZzc;
    }

    private static long zzc(long j3, long j4, int i3) {
        return (Math.max(0L, j3 - j4) * 8000000) / ((long) i3);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final long zza() {
        return this.zzf;
    }

    public final long zzb(long j3) {
        return zzc(j3, this.zzb, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final zzado zzg(long j3) {
        long j4 = this.zzd;
        if (j4 == -1) {
            zzadr zzadrVar = new zzadr(0L, this.zzb);
            return new zzado(zzadrVar, zzadrVar);
        }
        long j5 = ((long) this.zze) * j3;
        long j6 = this.zzc;
        long jMin = ((j5 / 8000000) / j6) * j6;
        if (j4 != -1) {
            jMin = Math.min(jMin, j4 - j6);
        }
        long jMax = this.zzb + Math.max(jMin, 0L);
        long jZzb = zzb(jMax);
        zzadr zzadrVar2 = new zzadr(jZzb, jMax);
        if (this.zzd != -1 && jZzb < j3) {
            long j7 = jMax + ((long) this.zzc);
            if (j7 < this.zza) {
                return new zzado(zzadrVar2, new zzadr(zzb(j7), j7));
            }
        }
        return new zzado(zzadrVar2, zzadrVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final boolean zzh() {
        return this.zzd != -1;
    }
}
