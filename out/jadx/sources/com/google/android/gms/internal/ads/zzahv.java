package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes4.dex */
final class zzahv implements zzahy {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;

    private zzahv(long[] jArr, long[] jArr2, long j3) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j3 == C16907C.TIME_UNSET ? zzen.zzs(jArr2[jArr2.length - 1]) : j3;
    }

    public static zzahv zzb(long j3, zzagq zzagqVar, long j4) {
        int length = zzagqVar.zzd.length;
        int i3 = length + 1;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        jArr[0] = j3;
        long j5 = 0;
        jArr2[0] = 0;
        for (int i4 = 1; i4 <= length; i4++) {
            int i5 = i4 - 1;
            j3 += (long) (zzagqVar.zzb + zzagqVar.zzd[i5]);
            j5 += (long) (zzagqVar.zzc + zzagqVar.zze[i5]);
            jArr[i4] = j3;
            jArr2[i4] = j5;
        }
        return new zzahv(jArr, jArr2, j4);
    }

    private static Pair zzf(long j3, long[] jArr, long[] jArr2) {
        int iZzd = zzen.zzd(jArr, j3, true, true);
        long j4 = jArr[iZzd];
        long j5 = jArr2[iZzd];
        int i3 = iZzd + 1;
        if (i3 == jArr.length) {
            return Pair.create(Long.valueOf(j4), Long.valueOf(j5));
        }
        long j6 = jArr[i3];
        return Pair.create(Long.valueOf(j3), Long.valueOf(((long) ((j6 == j4 ? 0.0d : (j3 - j4) / (j6 - j4)) * (jArr2[i3] - j5))) + j5));
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahy
    public final int zzc() {
        return -2147483647;
    }

    @Override // com.google.android.gms.internal.ads.zzahy
    public final long zzd() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzahy
    public final long zze(long j3) {
        return zzen.zzs(((Long) zzf(j3, this.zza, this.zzb).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final zzado zzg(long j3) {
        Pair pairZzf = zzf(zzen.zzv(Math.max(0L, Math.min(j3, this.zzc))), this.zzb, this.zza);
        zzadr zzadrVar = new zzadr(zzen.zzs(((Long) pairZzf.first).longValue()), ((Long) pairZzf.second).longValue());
        return new zzado(zzadrVar, zzadrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final boolean zzh() {
        return true;
    }
}
