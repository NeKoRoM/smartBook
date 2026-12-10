package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.ho */
/* JADX INFO: loaded from: classes12.dex */
public final class C4444ho {

    /* JADX INFO: renamed from: a */
    private long f54985a;

    /* JADX INFO: renamed from: b */
    private long f54986b;

    /* JADX INFO: renamed from: c */
    private long f54987c;

    /* JADX INFO: renamed from: d */
    private final ThreadLocal f54988d = new ThreadLocal();

    public C4444ho(long j3) {
        m48599d(j3);
    }

    /* JADX INFO: renamed from: c */
    public static long m48592c(long j3) {
        return (j3 * 1000000) / 90000;
    }

    /* JADX INFO: renamed from: e */
    public static long m48593e(long j3) {
        return (j3 * 90000) / 1000000;
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m48594a() {
        long j3;
        j3 = this.f54985a;
        if (j3 == Long.MAX_VALUE || j3 == 9223372036854775806L) {
            j3 = C16907C.TIME_UNSET;
        }
        return j3;
    }

    /* JADX INFO: renamed from: a */
    public synchronized long m48595a(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        try {
            if (this.f54986b == C16907C.TIME_UNSET) {
                long jLongValue = this.f54985a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) AbstractC4198b1.m46363a((Long) this.f54988d.get())).longValue();
                }
                this.f54986b = jLongValue - j3;
                notifyAll();
            }
            this.f54987c = j3;
            return j3 + this.f54986b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized long m48596b() {
        long j3;
        try {
            j3 = this.f54987c;
        } catch (Throwable th) {
            throw th;
        }
        return j3 != C16907C.TIME_UNSET ? j3 + this.f54986b : m48594a();
    }

    /* JADX INFO: renamed from: b */
    public synchronized long m48597b(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        try {
            long j4 = this.f54987c;
            if (j4 != C16907C.TIME_UNSET) {
                long jM48593e = m48593e(j4);
                long j5 = (4294967296L + jM48593e) / 8589934592L;
                long j6 = ((j5 - 1) * 8589934592L) + j3;
                j3 += j5 * 8589934592L;
                if (Math.abs(j6 - jM48593e) < Math.abs(j3 - jM48593e)) {
                    j3 = j6;
                }
            }
            return m48595a(m48592c(j3));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized long m48598c() {
        return this.f54986b;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m48599d(long j3) {
        this.f54985a = j3;
        this.f54986b = j3 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f54987c = C16907C.TIME_UNSET;
    }
}
