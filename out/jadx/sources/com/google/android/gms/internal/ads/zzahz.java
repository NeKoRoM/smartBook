package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes.dex */
final class zzahz implements zzahy {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;
    private final int zze;

    private zzahz(long[] jArr, long[] jArr2, long j3, long j4, int i3) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j3;
        this.zzd = j4;
        this.zze = i3;
    }

    @Nullable
    public static zzahz zzb(long j3, long j4, zzadj zzadjVar, zzed zzedVar) {
        int iZzm;
        zzedVar.zzM(10);
        int iZzg = zzedVar.zzg();
        if (iZzg <= 0) {
            return null;
        }
        int i3 = zzadjVar.zzd;
        long jZzu = zzen.zzu(iZzg, ((long) (i3 >= 32000 ? 1152 : 576)) * 1000000, i3, RoundingMode.FLOOR);
        int iZzq = zzedVar.zzq();
        int iZzq2 = zzedVar.zzq();
        int iZzq3 = zzedVar.zzq();
        zzedVar.zzM(2);
        long j5 = j4 + ((long) zzadjVar.zzc);
        long[] jArr = new long[iZzq];
        long[] jArr2 = new long[iZzq];
        long j6 = j4;
        int i4 = 0;
        while (i4 < iZzq) {
            long j7 = jZzu;
            jArr[i4] = (((long) i4) * jZzu) / ((long) iZzq);
            jArr2[i4] = Math.max(j6, j5);
            if (iZzq3 == 1) {
                iZzm = zzedVar.zzm();
            } else if (iZzq3 == 2) {
                iZzm = zzedVar.zzq();
            } else if (iZzq3 == 3) {
                iZzm = zzedVar.zzo();
            } else {
                if (iZzq3 != 4) {
                    return null;
                }
                iZzm = zzedVar.zzp();
            }
            j6 += ((long) iZzm) * ((long) iZzq2);
            i4++;
            jZzu = j7;
        }
        long j8 = jZzu;
        if (j3 != -1 && j3 != j6) {
            zzdt.zzf("VbriSeeker", "VBRI data size mismatch: " + j3 + ", " + j6);
        }
        return new zzahz(jArr, jArr2, j8, j6, zzadjVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahy
    public final int zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzahy
    public final long zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzahy
    public final long zze(long j3) {
        return this.zza[zzen.zzd(this.zzb, j3, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final zzado zzg(long j3) {
        long[] jArr = this.zza;
        int iZzd = zzen.zzd(jArr, j3, true, true);
        zzadr zzadrVar = new zzadr(jArr[iZzd], this.zzb[iZzd]);
        if (zzadrVar.zzb < j3) {
            long[] jArr2 = this.zza;
            if (iZzd != jArr2.length - 1) {
                int i3 = iZzd + 1;
                return new zzado(zzadrVar, new zzadr(jArr2[i3], this.zzb[i3]));
            }
        }
        return new zzado(zzadrVar, zzadrVar);
    }

    @Override // com.google.android.gms.internal.ads.zzadq
    public final boolean zzh() {
        return true;
    }
}
