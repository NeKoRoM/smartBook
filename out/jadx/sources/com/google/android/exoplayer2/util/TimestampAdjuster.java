package com.google.android.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class TimestampAdjuster {

    /* JADX INFO: renamed from: a */
    private long f80613a;

    /* JADX INFO: renamed from: b */
    private long f80614b;

    /* JADX INFO: renamed from: c */
    private long f80615c;

    /* JADX INFO: renamed from: d */
    private final ThreadLocal f80616d = new ThreadLocal();

    public TimestampAdjuster(long j3) {
        m73946h(j3);
    }

    /* JADX INFO: renamed from: g */
    public static long m73937g(long j3) {
        return (j3 * 1000000) / 90000;
    }

    /* JADX INFO: renamed from: j */
    public static long m73938j(long j3) {
        return (j3 * 90000) / 1000000;
    }

    /* JADX INFO: renamed from: k */
    public static long m73939k(long j3) {
        return m73938j(j3) % 8589934592L;
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m73940a(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        try {
            if (!m73945f()) {
                long jLongValue = this.f80613a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) Assertions.m73586e((Long) this.f80616d.get())).longValue();
                }
                this.f80614b = jLongValue - j3;
                notifyAll();
            }
            this.f80615c = j3;
            return j3 + this.f80614b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized long m73941b(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        try {
            long j4 = this.f80615c;
            if (j4 != C16907C.TIME_UNSET) {
                long jM73938j = m73938j(j4);
                long j5 = (4294967296L + jM73938j) / 8589934592L;
                long j6 = ((j5 - 1) * 8589934592L) + j3;
                j3 += j5 * 8589934592L;
                if (Math.abs(j6 - jM73938j) < Math.abs(j3 - jM73938j)) {
                    j3 = j6;
                }
            }
            return m73940a(m73937g(j3));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized long m73942c() {
        long j3;
        j3 = this.f80613a;
        if (j3 == Long.MAX_VALUE || j3 == 9223372036854775806L) {
            j3 = C16907C.TIME_UNSET;
        }
        return j3;
    }

    /* JADX INFO: renamed from: d */
    public synchronized long m73943d() {
        long j3;
        try {
            j3 = this.f80615c;
        } catch (Throwable th) {
            throw th;
        }
        return j3 != C16907C.TIME_UNSET ? j3 + this.f80614b : m73942c();
    }

    /* JADX INFO: renamed from: e */
    public synchronized long m73944e() {
        return this.f80614b;
    }

    /* JADX INFO: renamed from: f */
    public synchronized boolean m73945f() {
        return this.f80614b != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m73946h(long j3) {
        this.f80613a = j3;
        this.f80614b = j3 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f80615c = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m73947i(boolean z2, long j3, long j4) {
        try {
            Assertions.m73588g(this.f80613a == 9223372036854775806L);
            if (m73945f()) {
                return;
            }
            if (z2) {
                this.f80616d.set(Long.valueOf(j3));
            } else {
                long jElapsedRealtime = 0;
                long j5 = j4;
                while (!m73945f()) {
                    if (j4 == 0) {
                        wait();
                    } else {
                        Assertions.m73588g(j5 > 0);
                        long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime();
                        wait(j5);
                        jElapsedRealtime += android.os.SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime >= j4 && !m73945f()) {
                            throw new TimeoutException("TimestampAdjuster failed to initialize in " + j4 + " milliseconds");
                        }
                        j5 = j4 - jElapsedRealtime;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
