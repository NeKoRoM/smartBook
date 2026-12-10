package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
final class zzaem {
    protected final zzadx zza;
    private final int zzb;
    private final int zzc;
    private final long zzd;
    private final int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private long zzk;
    private long[] zzl;
    private int[] zzm;

    public zzaem(int i3, int i4, long j3, int i5, zzadx zzadxVar) {
        i4 = i4 != 1 ? 2 : i4;
        this.zzd = j3;
        this.zze = i5;
        this.zza = zzadxVar;
        this.zzb = zzh(i3, i4 == 2 ? 1667497984 : 1651965952);
        this.zzc = i4 == 2 ? zzh(i3, 1650720768) : -1;
        this.zzk = -1L;
        this.zzl = new long[512];
        this.zzm = new int[512];
    }

    private static int zzh(int i3, int i4) {
        return (((i3 % 10) + 48) << 8) | ((i3 / 10) + 48) | i4;
    }

    private final long zzi(int i3) {
        return (this.zzd * ((long) i3)) / ((long) this.zze);
    }

    private final zzadr zzj(int i3) {
        return new zzadr(((long) this.zzm[i3]) * zzi(1), this.zzl[i3]);
    }

    public final zzado zza(long j3) {
        if (this.zzj == 0) {
            zzadr zzadrVar = new zzadr(0L, this.zzk);
            return new zzado(zzadrVar, zzadrVar);
        }
        int iZzi = (int) (j3 / zzi(1));
        int iZzc = zzen.zzc(this.zzm, iZzi, true, true);
        if (this.zzm[iZzc] == iZzi) {
            zzadr zzadrVarZzj = zzj(iZzc);
            return new zzado(zzadrVarZzj, zzadrVarZzj);
        }
        zzadr zzadrVarZzj2 = zzj(iZzc);
        int i3 = iZzc + 1;
        return i3 < this.zzl.length ? new zzado(zzadrVarZzj2, zzj(i3)) : new zzado(zzadrVarZzj2, zzadrVarZzj2);
    }

    public final void zzb(long j3, boolean z2) {
        if (this.zzk == -1) {
            this.zzk = j3;
        }
        if (z2) {
            if (this.zzj == this.zzm.length) {
                long[] jArr = this.zzl;
                this.zzl = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.zzm;
                this.zzm = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.zzl;
            int i3 = this.zzj;
            jArr2[i3] = j3;
            this.zzm[i3] = this.zzi;
            this.zzj = i3 + 1;
        }
        this.zzi++;
    }

    public final void zzc() {
        this.zzl = Arrays.copyOf(this.zzl, this.zzj);
        this.zzm = Arrays.copyOf(this.zzm, this.zzj);
    }

    public final void zzd(int i3) {
        this.zzf = i3;
        this.zzg = i3;
    }

    public final void zze(long j3) {
        if (this.zzj == 0) {
            this.zzh = 0;
        } else {
            this.zzh = this.zzm[zzen.zzd(this.zzl, j3, true, true)];
        }
    }

    public final boolean zzf(int i3) {
        return this.zzb == i3 || this.zzc == i3;
    }

    public final boolean zzg(zzacs zzacsVar) throws IOException {
        int i3 = this.zzg;
        int iZzf = i3 - this.zza.zzf(zzacsVar, i3, false);
        this.zzg = iZzf;
        boolean z2 = iZzf == 0;
        if (z2) {
            if (this.zzf > 0) {
                this.zza.zzs(zzi(this.zzh), Arrays.binarySearch(this.zzm, this.zzh) >= 0 ? 1 : 0, this.zzf, 0, null);
            }
            this.zzh++;
        }
        return z2;
    }
}
