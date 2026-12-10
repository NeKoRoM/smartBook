package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes10.dex */
final class zzaia {
    public final zzadj zza;
    public final long zzb;
    public final long zzc;
    public final int zzd;
    public final int zze;

    @Nullable
    public final long[] zzf;

    private zzaia(zzadj zzadjVar, long j3, long j4, @Nullable long[] jArr, int i3, int i4) {
        this.zza = new zzadj(zzadjVar);
        this.zzb = j3;
        this.zzc = j4;
        this.zzf = jArr;
        this.zzd = i3;
        this.zze = i4;
    }

    public static zzaia zzb(zzadj zzadjVar, zzed zzedVar) {
        long[] jArr;
        int i3;
        int i4;
        int iZzg = zzedVar.zzg();
        int iZzp = (iZzg & 1) != 0 ? zzedVar.zzp() : -1;
        long jZzu = (iZzg & 2) != 0 ? zzedVar.zzu() : -1L;
        if ((iZzg & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i5 = 0; i5 < 100; i5++) {
                jArr2[i5] = zzedVar.zzm();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iZzg & 8) != 0) {
            zzedVar.zzM(4);
        }
        if (zzedVar.zzb() >= 24) {
            zzedVar.zzM(21);
            int iZzo = zzedVar.zzo();
            i4 = iZzo & 4095;
            i3 = iZzo >> 12;
        } else {
            i3 = -1;
            i4 = -1;
        }
        return new zzaia(zzadjVar, iZzp, jZzu, jArr, i3, i4);
    }

    public final long zza() {
        long j3 = this.zzb;
        if (j3 == -1 || j3 == 0) {
            return C16907C.TIME_UNSET;
        }
        zzadj zzadjVar = this.zza;
        return zzen.zzt((j3 * ((long) zzadjVar.zzg)) - 1, zzadjVar.zzd);
    }
}
