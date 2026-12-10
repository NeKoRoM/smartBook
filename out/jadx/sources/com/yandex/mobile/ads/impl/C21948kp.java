package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kp */
/* JADX INFO: loaded from: classes5.dex */
public class C21948kp implements lq1 {

    /* JADX INFO: renamed from: a */
    private final long f154738a;

    /* JADX INFO: renamed from: b */
    private final long f154739b;

    /* JADX INFO: renamed from: c */
    private final int f154740c;

    /* JADX INFO: renamed from: d */
    private final long f154741d;

    /* JADX INFO: renamed from: e */
    private final int f154742e;

    /* JADX INFO: renamed from: f */
    private final long f154743f;

    /* JADX INFO: renamed from: g */
    private final boolean f154744g;

    public C21948kp(int i3, int i4, long j3, long j4, boolean z2) {
        this.f154738a = j3;
        this.f154739b = j4;
        this.f154740c = i4 == -1 ? 1 : i4;
        this.f154742e = i3;
        this.f154744g = z2;
        if (j3 == -1) {
            this.f154741d = -1L;
            this.f154743f = C16907C.TIME_UNSET;
        } else {
            this.f154741d = j3 - j4;
            this.f154743f = m138296a(i3, j3, j4);
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m138296a(int i3, long j3, long j4) {
        return (Math.max(0L, j3 - j4) * 8000000) / ((long) i3);
    }

    /* JADX INFO: renamed from: a */
    public long m138297a(long j3) {
        return m138298c(j3);
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        long j4 = this.f154741d;
        if (j4 == -1 && !this.f154744g) {
            nq1 nq1Var = new nq1(0L, this.f154739b);
            return new lq1.C22016a(nq1Var, nq1Var);
        }
        long j5 = (((long) this.f154742e) * j3) / 8000000;
        long j6 = this.f154740c;
        long jMin = (j5 / j6) * j6;
        if (j4 != -1) {
            jMin = Math.min(jMin, j4 - j6);
        }
        long jMax = Math.max(jMin, 0L);
        long j7 = this.f154739b;
        long j8 = jMax + j7;
        long jM138296a = m138296a(this.f154742e, j8, j7);
        nq1 nq1Var2 = new nq1(jM138296a, j8);
        if (this.f154741d != -1 && jM138296a < j3) {
            long j9 = j8 + ((long) this.f154740c);
            if (j9 < this.f154738a) {
                return new lq1.C22016a(nq1Var2, new nq1(m138296a(this.f154742e, j9, this.f154739b), j9));
            }
        }
        return new lq1.C22016a(nq1Var2, nq1Var2);
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final boolean mo133864b() {
        return this.f154741d != -1 || this.f154744g;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: c */
    public final long mo133865c() {
        return this.f154743f;
    }

    /* JADX INFO: renamed from: c */
    public final long m138298c(long j3) {
        return m138296a(this.f154742e, j3, this.f154739b);
    }
}
