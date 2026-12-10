package androidx.media3.common.util;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public final class TimestampAdjuster {

    /* JADX INFO: renamed from: a */
    private long f39939a;

    /* JADX INFO: renamed from: b */
    private long f39940b;

    /* JADX INFO: renamed from: c */
    private long f39941c;

    /* JADX INFO: renamed from: d */
    private final ThreadLocal f39942d = new ThreadLocal();

    public TimestampAdjuster(long j3) {
        m32912i(j3);
    }

    /* JADX INFO: renamed from: h */
    public static long m32902h(long j3) {
        return (j3 * 1000000) / 90000;
    }

    /* JADX INFO: renamed from: k */
    public static long m32903k(long j3) {
        return (j3 * 90000) / 1000000;
    }

    /* JADX INFO: renamed from: l */
    public static long m32904l(long j3) {
        return m32903k(j3) % 8589934592L;
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m32905a(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        try {
            if (!m32911g()) {
                long jLongValue = this.f39939a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) Assertions.m32644e((Long) this.f39942d.get())).longValue();
                }
                this.f39940b = jLongValue - j3;
                notifyAll();
            }
            this.f39941c = j3;
            return j3 + this.f39940b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized long m32906b(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        try {
            long j4 = this.f39941c;
            if (j4 != C16907C.TIME_UNSET) {
                long jM32903k = m32903k(j4);
                long j5 = (4294967296L + jM32903k) / 8589934592L;
                long j6 = ((j5 - 1) * 8589934592L) + j3;
                j3 += j5 * 8589934592L;
                if (Math.abs(j6 - jM32903k) < Math.abs(j3 - jM32903k)) {
                    j3 = j6;
                }
            }
            return m32905a(m32902h(j3));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized long m32907c(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        long j4 = this.f39941c;
        if (j4 != C16907C.TIME_UNSET) {
            long jM32903k = m32903k(j4);
            long j5 = jM32903k / 8589934592L;
            Long.signum(j5);
            long j6 = (j5 * 8589934592L) + j3;
            j3 += (j5 + 1) * 8589934592L;
            if (j6 >= jM32903k) {
                j3 = j6;
            }
        }
        return m32905a(m32902h(j3));
    }

    /* JADX INFO: renamed from: d */
    public synchronized long m32908d() {
        long j3;
        j3 = this.f39939a;
        if (j3 == Long.MAX_VALUE || j3 == 9223372036854775806L) {
            j3 = C16907C.TIME_UNSET;
        }
        return j3;
    }

    /* JADX INFO: renamed from: e */
    public synchronized long m32909e() {
        long j3;
        try {
            j3 = this.f39941c;
        } catch (Throwable th) {
            throw th;
        }
        return j3 != C16907C.TIME_UNSET ? j3 + this.f39940b : m32908d();
    }

    /* JADX INFO: renamed from: f */
    public synchronized long m32910f() {
        return this.f39940b;
    }

    /* JADX INFO: renamed from: g */
    public synchronized boolean m32911g() {
        return this.f39940b != C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m32912i(long j3) {
        this.f39939a = j3;
        this.f39940b = j3 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f39941c = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m32913j(boolean z2, long j3, long j4) {
        try {
            Assertions.m32646g(this.f39939a == 9223372036854775806L);
            if (m32911g()) {
                return;
            }
            if (z2) {
                this.f39942d.set(Long.valueOf(j3));
            } else {
                long jElapsedRealtime = 0;
                long j5 = j4;
                while (!m32911g()) {
                    if (j4 == 0) {
                        wait();
                    } else {
                        Assertions.m32646g(j5 > 0);
                        long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime();
                        wait(j5);
                        jElapsedRealtime += android.os.SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime >= j4 && !m32911g()) {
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
