package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
public final class zzia {
    private final long zza;
    private final long zzb;
    private long zzc = C16907C.TIME_UNSET;
    private long zzd = C16907C.TIME_UNSET;
    private long zzf = C16907C.TIME_UNSET;
    private long zzg = C16907C.TIME_UNSET;
    private float zzj = 0.97f;
    private float zzi = 1.03f;
    private float zzk = 1.0f;
    private long zzl = C16907C.TIME_UNSET;
    private long zze = C16907C.TIME_UNSET;
    private long zzh = C16907C.TIME_UNSET;
    private long zzm = C16907C.TIME_UNSET;
    private long zzn = C16907C.TIME_UNSET;

    /* synthetic */ zzia(float f3, float f4, long j3, float f5, long j4, long j5, float f6, zzhz zzhzVar) {
        this.zza = j4;
        this.zzb = j5;
    }

    private static long zzf(long j3, long j4, float f3) {
        return (long) ((j3 * 0.999f) + (j4 * 9.999871E-4f));
    }

    private final void zzg() {
        long j3;
        long j4 = this.zzc;
        if (j4 != C16907C.TIME_UNSET) {
            j3 = this.zzd;
            if (j3 == C16907C.TIME_UNSET) {
                long j5 = this.zzf;
                if (j5 != C16907C.TIME_UNSET && j4 < j5) {
                    j4 = j5;
                }
                j3 = this.zzg;
                if (j3 == C16907C.TIME_UNSET || j4 <= j3) {
                    j3 = j4;
                }
            }
        } else {
            j3 = -9223372036854775807L;
        }
        if (this.zze == j3) {
            return;
        }
        this.zze = j3;
        this.zzh = j3;
        this.zzm = C16907C.TIME_UNSET;
        this.zzn = C16907C.TIME_UNSET;
        this.zzl = C16907C.TIME_UNSET;
    }

    public final float zza(long j3, long j4) {
        long jMax;
        if (this.zzc == C16907C.TIME_UNSET) {
            return 1.0f;
        }
        long j5 = j3 - j4;
        long j6 = this.zzm;
        if (j6 == C16907C.TIME_UNSET) {
            this.zzm = j5;
            this.zzn = 0L;
        } else {
            long jMax2 = Math.max(j5, zzf(j6, j5, 0.999f));
            this.zzm = jMax2;
            this.zzn = zzf(this.zzn, Math.abs(j5 - jMax2), 0.999f);
        }
        if (this.zzl != C16907C.TIME_UNSET && SystemClock.elapsedRealtime() - this.zzl < 1000) {
            return this.zzk;
        }
        this.zzl = SystemClock.elapsedRealtime();
        long j7 = this.zzm + (this.zzn * 3);
        if (this.zzh > j7) {
            float fZzs = zzen.zzs(1000L);
            long[] jArr = {j7, this.zze, this.zzh - (((long) ((this.zzk - 1.0f) * fZzs)) + ((long) ((this.zzi - 1.0f) * fZzs)))};
            jMax = jArr[0];
            for (int i3 = 1; i3 < 3; i3++) {
                long j8 = jArr[i3];
                if (j8 > jMax) {
                    jMax = j8;
                }
            }
            this.zzh = jMax;
        } else {
            jMax = Math.max(this.zzh, Math.min(j3 - ((long) (Math.max(0.0f, this.zzk - 1.0f) / 1.0E-7f)), j7));
            this.zzh = jMax;
            long j9 = this.zzg;
            if (j9 != C16907C.TIME_UNSET && jMax > j9) {
                this.zzh = j9;
                jMax = j9;
            }
        }
        long j10 = j3 - jMax;
        if (Math.abs(j10) < this.zza) {
            this.zzk = 1.0f;
            return 1.0f;
        }
        float fMax = Math.max(this.zzj, Math.min((j10 * 1.0E-7f) + 1.0f, this.zzi));
        this.zzk = fMax;
        return fMax;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final void zzc() {
        long j3 = this.zzh;
        if (j3 == C16907C.TIME_UNSET) {
            return;
        }
        long j4 = j3 + this.zzb;
        this.zzh = j4;
        long j5 = this.zzg;
        if (j5 != C16907C.TIME_UNSET && j4 > j5) {
            this.zzh = j5;
        }
        this.zzl = C16907C.TIME_UNSET;
    }

    public final void zzd(zzaq zzaqVar) {
        long j3 = zzaqVar.zza;
        this.zzc = zzen.zzs(C16907C.TIME_UNSET);
        this.zzf = zzen.zzs(C16907C.TIME_UNSET);
        this.zzg = zzen.zzs(C16907C.TIME_UNSET);
        this.zzj = 0.97f;
        this.zzi = 1.03f;
        zzg();
    }

    public final void zze(long j3) {
        this.zzd = j3;
        zzg();
    }
}
