package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
final class zzaib implements zzahy {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final int zzd;
    private final long zze;
    private final long zzf;

    @Nullable
    private final long[] zzg;

    private zzaib(long j3, int i3, long j4, int i4, long j5, @Nullable long[] jArr) {
        this.zza = j3;
        this.zzb = i3;
        this.zzc = j4;
        this.zzd = i4;
        this.zze = j5;
        this.zzg = jArr;
        this.zzf = j5 != -1 ? j3 + j5 : -1L;
    }

    @Nullable
    public static zzaib zzb(zzaia zzaiaVar, long j3) {
        long[] jArr;
        long jZza = zzaiaVar.zza();
        if (jZza == C16907C.TIME_UNSET) {
            return null;
        }
        long j4 = zzaiaVar.zzc;
        if (j4 == -1 || (jArr = zzaiaVar.zzf) == null) {
            zzadj zzadjVar = zzaiaVar.zza;
            return new zzaib(j3, zzadjVar.zzc, jZza, zzadjVar.zzf, -1L, null);
        }
        zzadj zzadjVar2 = zzaiaVar.zza;
        return new zzaib(j3, zzadjVar2.zzc, jZza, zzadjVar2.zzf, j4, jArr);
    }

    private final long zzf(int i3) {
        return (this.zzc * ((long) i3)) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahy
    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzahy
    public final long zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzahy
    public final long zze(long j3) {
        if (!zzh()) {
            return 0L;
        }
        long j4 = j3 - this.zza;
        if (j4 <= this.zzb) {
            return 0L;
        }
        long[] jArr = this.zzg;
        zzdb.zzb(jArr);
        double d3 = (j4 * 256.0d) / this.zze;
        int iZzd = zzen.zzd(jArr, (long) d3, true, true);
        long jZzf = zzf(iZzd);
        long j5 = jArr[iZzd];
        int i3 = iZzd + 1;
        long jZzf2 = zzf(i3);
        long j6 = iZzd == 99 ? 256L : jArr[i3];
        return jZzf + Math.round((j5 == j6 ? 0.0d : (d3 - j5) / (j6 - j5)) * (jZzf2 - jZzf));
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final zzado zzg(long j3) {
        if (!zzh()) {
            zzadr zzadrVar = new zzadr(0L, this.zza + ((long) this.zzb));
            return new zzado(zzadrVar, zzadrVar);
        }
        long jMax = Math.max(0L, Math.min(j3, this.zzc));
        double d3 = (jMax * 100.0d) / this.zzc;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i3 = (int) d3;
                long[] jArr = this.zzg;
                zzdb.zzb(jArr);
                double d5 = jArr[i3];
                d4 = d5 + ((d3 - ((double) i3)) * ((i3 == 99 ? 256.0d : jArr[i3 + 1]) - d5));
            }
        }
        long j4 = this.zze;
        zzadr zzadrVar2 = new zzadr(jMax, this.zza + Math.max(this.zzb, Math.min(Math.round((d4 / 256.0d) * j4), j4 - 1)));
        return new zzado(zzadrVar2, zzadrVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final boolean zzh() {
        return this.zzg != null;
    }
}
