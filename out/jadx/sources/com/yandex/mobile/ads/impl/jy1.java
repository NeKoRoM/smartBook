package com.yandex.mobile.ads.impl;

import androidx.annotation.GuardedBy;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes4.dex */
public final class jy1 {

    /* JADX INFO: renamed from: a */
    @GuardedBy
    private long f154344a;

    /* JADX INFO: renamed from: b */
    @GuardedBy
    private long f154345b;

    /* JADX INFO: renamed from: c */
    @GuardedBy
    private long f154346c;

    /* JADX INFO: renamed from: d */
    private final ThreadLocal<Long> f154347d = new ThreadLocal<>();

    public jy1(long j3) {
        m137880c(j3);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m137875a() {
        long j3;
        j3 = this.f154344a;
        if (j3 == Long.MAX_VALUE || j3 == 9223372036854775806L) {
            j3 = C16907C.TIME_UNSET;
        }
        return j3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m137876a(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        try {
            if (this.f154345b == C16907C.TIME_UNSET) {
                long jLongValue = this.f154344a;
                if (jLongValue == 9223372036854775806L) {
                    Long l2 = this.f154347d.get();
                    l2.getClass();
                    jLongValue = l2.longValue();
                }
                this.f154345b = jLongValue - j3;
                notifyAll();
            }
            this.f154346c = j3;
            return j3 + this.f154345b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m137877b() {
        long j3;
        try {
            j3 = this.f154346c;
        } catch (Throwable th) {
            throw th;
        }
        return j3 != C16907C.TIME_UNSET ? j3 + this.f154345b : m137875a();
    }

    /* JADX INFO: renamed from: b */
    public final synchronized long m137878b(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        try {
            long j4 = this.f154346c;
            if (j4 != C16907C.TIME_UNSET) {
                long j5 = (j4 * 90000) / 1000000;
                long j6 = (4294967296L + j5) / 8589934592L;
                long j7 = ((j6 - 1) * 8589934592L) + j3;
                j3 += j6 * 8589934592L;
                if (Math.abs(j7 - j5) < Math.abs(j3 - j5)) {
                    j3 = j7;
                }
            }
            return m137876a((j3 * 1000000) / 90000);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized long m137879c() {
        return this.f154345b;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m137880c(long j3) {
        this.f154344a = j3;
        this.f154345b = j3 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f154346c = C16907C.TIME_UNSET;
    }
}
