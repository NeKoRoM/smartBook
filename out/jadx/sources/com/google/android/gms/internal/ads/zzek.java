package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
public final class zzek {

    @GuardedBy
    private long zza;

    @GuardedBy
    private long zzb;

    @GuardedBy
    private long zzc;
    private final ThreadLocal zzd = new ThreadLocal();

    public zzek(long j3) {
        zzi(0L);
    }

    public static long zzg(long j3) {
        return (j3 * 1000000) / 90000;
    }

    public static long zzh(long j3) {
        return (j3 * 90000) / 1000000;
    }

    public final synchronized long zza(long j3) {
        try {
            if (!zzj()) {
                long jLongValue = this.zza;
                if (jLongValue == 9223372036854775806L) {
                    Long l2 = (Long) this.zzd.get();
                    if (l2 == null) {
                        throw null;
                    }
                    jLongValue = l2.longValue();
                }
                this.zzb = jLongValue - j3;
                notifyAll();
            }
            this.zzc = j3;
        } catch (Throwable th) {
            throw th;
        }
        return j3 + this.zzb;
    }

    public final synchronized long zzb(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        try {
            long j4 = this.zzc;
            if (j4 != C16907C.TIME_UNSET) {
                long jZzh = zzh(j4);
                long j5 = (4294967296L + jZzh) / 8589934592L;
                long j6 = (((-1) + j5) * 8589934592L) + j3;
                j3 += j5 * 8589934592L;
                if (Math.abs(j6 - jZzh) < Math.abs(j3 - jZzh)) {
                    j3 = j6;
                }
            }
            return zza(zzg(j3));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long zzc(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        long j4 = this.zzc;
        if (j4 != C16907C.TIME_UNSET) {
            long jZzh = zzh(j4);
            long j5 = jZzh / 8589934592L;
            Long.signum(j5);
            long j6 = (j5 * 8589934592L) + j3;
            j3 += (j5 + 1) * 8589934592L;
            if (j6 >= jZzh) {
                j3 = j6;
            }
        }
        return zza(zzg(j3));
    }

    public final synchronized long zzd() {
        long j3 = this.zza;
        return (j3 == Long.MAX_VALUE || j3 == 9223372036854775806L) ? C16907C.TIME_UNSET : j3;
    }

    public final synchronized long zze() {
        long j3;
        try {
            j3 = this.zzc;
        } catch (Throwable th) {
            throw th;
        }
        return j3 != C16907C.TIME_UNSET ? j3 + this.zzb : zzd();
    }

    public final synchronized long zzf() {
        return this.zzb;
    }

    public final synchronized void zzi(long j3) {
        this.zza = j3;
        this.zzb = j3 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.zzc = C16907C.TIME_UNSET;
    }

    public final synchronized boolean zzj() {
        return this.zzb != C16907C.TIME_UNSET;
    }
}
