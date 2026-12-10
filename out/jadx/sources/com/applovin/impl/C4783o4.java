package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.o4 */
/* JADX INFO: loaded from: classes9.dex */
public class C4783o4 implements InterfaceC4476ij {

    /* JADX INFO: renamed from: a */
    private final long f57070a;

    /* JADX INFO: renamed from: b */
    private final long f57071b;

    /* JADX INFO: renamed from: c */
    private final int f57072c;

    /* JADX INFO: renamed from: d */
    private final long f57073d;

    /* JADX INFO: renamed from: e */
    private final int f57074e;

    /* JADX INFO: renamed from: f */
    private final long f57075f;

    /* JADX INFO: renamed from: g */
    private final boolean f57076g;

    public C4783o4(long j3, long j4, int i3, int i4, boolean z2) {
        this.f57070a = j3;
        this.f57071b = j4;
        this.f57072c = i4 == -1 ? 1 : i4;
        this.f57074e = i3;
        this.f57076g = z2;
        if (j3 == -1) {
            this.f57073d = -1L;
            this.f57075f = C16907C.TIME_UNSET;
        } else {
            this.f57073d = j3 - j4;
            this.f57075f = m50363a(j3, j4, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m50363a(long j3, long j4, int i3) {
        return (Math.max(0L, j3 - j4) * 8000000) / ((long) i3);
    }

    /* JADX INFO: renamed from: c */
    private long m50364c(long j3) {
        long j4 = (j3 * ((long) this.f57074e)) / 8000000;
        long j5 = this.f57072c;
        long jMin = (j4 / j5) * j5;
        long j6 = this.f57073d;
        if (j6 != -1) {
            jMin = Math.min(jMin, j6 - j5);
        }
        return this.f57071b + Math.max(jMin, 0L);
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        if (this.f57073d == -1 && !this.f57076g) {
            return new InterfaceC4476ij.a(new C4549kj(0L, this.f57071b));
        }
        long jM50364c = m50364c(j3);
        long jM50365d = m50365d(jM50364c);
        C4549kj c4549kj = new C4549kj(jM50365d, jM50364c);
        if (this.f57073d != -1 && jM50365d < j3) {
            long j4 = jM50364c + ((long) this.f57072c);
            if (j4 < this.f57070a) {
                return new InterfaceC4476ij.a(c4549kj, new C4549kj(m50365d(j4), j4));
            }
        }
        return new InterfaceC4476ij.a(c4549kj);
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return this.f57073d != -1 || this.f57076g;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f57075f;
    }

    /* JADX INFO: renamed from: d */
    public long m50365d(long j3) {
        return m50363a(j3, this.f57071b, this.f57074e);
    }
}
