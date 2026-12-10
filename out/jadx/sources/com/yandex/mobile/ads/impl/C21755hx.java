package com.yandex.mobile.ads.impl;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hx */
/* JADX INFO: loaded from: classes9.dex */
public final class C21755hx implements ln0 {

    /* JADX INFO: renamed from: a */
    private final long f153339a;

    /* JADX INFO: renamed from: b */
    private final long f153340b;

    /* JADX INFO: renamed from: c */
    private final float f153341c;

    /* JADX INFO: renamed from: d */
    private long f153342d;

    /* JADX INFO: renamed from: e */
    private long f153343e;

    /* JADX INFO: renamed from: f */
    private long f153344f;

    /* JADX INFO: renamed from: g */
    private long f153345g;

    /* JADX INFO: renamed from: h */
    private long f153346h;

    /* JADX INFO: renamed from: i */
    private long f153347i;

    /* JADX INFO: renamed from: j */
    private float f153348j;

    /* JADX INFO: renamed from: k */
    private float f153349k;

    /* JADX INFO: renamed from: l */
    private float f153350l;

    /* JADX INFO: renamed from: m */
    private long f153351m;

    /* JADX INFO: renamed from: n */
    private long f153352n;

    /* JADX INFO: renamed from: o */
    private long f153353o;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hx$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private long f153354a = u12.m141286a(20L);

        /* JADX INFO: renamed from: b */
        private long f153355b = u12.m141286a(500L);

        /* JADX INFO: renamed from: c */
        private float f153356c = 0.999f;

        /* JADX INFO: renamed from: a */
        public final C21755hx m137105a() {
            return new C21755hx(this.f153354a, this.f153355b, this.f153356c);
        }
    }

    private C21755hx(long j3, long j4, float f3) {
        this.f153339a = j3;
        this.f153340b = j4;
        this.f153341c = f3;
        this.f153342d = C16907C.TIME_UNSET;
        this.f153343e = C16907C.TIME_UNSET;
        this.f153345g = C16907C.TIME_UNSET;
        this.f153346h = C16907C.TIME_UNSET;
        this.f153349k = 0.97f;
        this.f153348j = 1.03f;
        this.f153350l = 1.0f;
        this.f153351m = C16907C.TIME_UNSET;
        this.f153344f = C16907C.TIME_UNSET;
        this.f153347i = C16907C.TIME_UNSET;
        this.f153352n = C16907C.TIME_UNSET;
        this.f153353o = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: b */
    private void m137099b() {
        long j3 = this.f153342d;
        if (j3 != C16907C.TIME_UNSET) {
            long j4 = this.f153343e;
            if (j4 != C16907C.TIME_UNSET) {
                j3 = j4;
            }
            long j5 = this.f153345g;
            if (j5 != C16907C.TIME_UNSET && j3 < j5) {
                j3 = j5;
            }
            long j6 = this.f153346h;
            if (j6 != C16907C.TIME_UNSET && j3 > j6) {
                j3 = j6;
            }
        } else {
            j3 = -9223372036854775807L;
        }
        if (this.f153344f == j3) {
            return;
        }
        this.f153344f = j3;
        this.f153347i = j3;
        this.f153352n = C16907C.TIME_UNSET;
        this.f153353o = C16907C.TIME_UNSET;
        this.f153351m = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    public final float m137100a(long j3, long j4) {
        if (this.f153342d == C16907C.TIME_UNSET) {
            return 1.0f;
        }
        long j5 = j3 - j4;
        long j6 = this.f153352n;
        if (j6 == C16907C.TIME_UNSET) {
            this.f153352n = j5;
            this.f153353o = 0L;
        } else {
            float f3 = this.f153341c;
            long jMax = Math.max(j5, (long) (((1.0f - f3) * j5) + (j6 * f3)));
            this.f153352n = jMax;
            long jAbs = Math.abs(j5 - jMax);
            long j7 = this.f153353o;
            float f4 = this.f153341c;
            this.f153353o = (long) (((1.0f - f4) * jAbs) + (j7 * f4));
        }
        if (this.f153351m != C16907C.TIME_UNSET && SystemClock.elapsedRealtime() - this.f153351m < 1000) {
            return this.f153350l;
        }
        this.f153351m = SystemClock.elapsedRealtime();
        long j8 = (this.f153353o * 3) + this.f153352n;
        if (this.f153347i > j8) {
            float fM141286a = u12.m141286a(1000L);
            long[] jArr = {j8, this.f153344f, this.f153347i - (((long) ((this.f153350l - 1.0f) * fM141286a)) + ((long) ((this.f153348j - 1.0f) * fM141286a)))};
            long j9 = jArr[0];
            for (int i3 = 1; i3 < 3; i3++) {
                long j10 = jArr[i3];
                if (j10 > j9) {
                    j9 = j10;
                }
            }
            this.f153347i = j9;
        } else {
            long jMax2 = j3 - ((long) (Math.max(0.0f, this.f153350l - 1.0f) / 1.0E-7f));
            long j11 = this.f153347i;
            int i4 = u12.f159069a;
            long jMax3 = Math.max(j11, Math.min(jMax2, j8));
            this.f153347i = jMax3;
            long j12 = this.f153346h;
            if (j12 != C16907C.TIME_UNSET && jMax3 > j12) {
                this.f153347i = j12;
            }
        }
        long j13 = j3 - this.f153347i;
        if (Math.abs(j13) < this.f153339a) {
            this.f153350l = 1.0f;
        } else {
            float f5 = this.f153349k;
            float f6 = this.f153348j;
            int i5 = u12.f159069a;
            this.f153350l = Math.max(f5, Math.min((j13 * 1.0E-7f) + 1.0f, f6));
        }
        return this.f153350l;
    }

    /* JADX INFO: renamed from: a */
    public final long m137101a() {
        return this.f153347i;
    }

    /* JADX INFO: renamed from: a */
    public final void m137102a(long j3) {
        this.f153343e = j3;
        m137099b();
    }

    /* JADX INFO: renamed from: a */
    public final void m137103a(rr0.C22399e c22399e) {
        this.f153342d = u12.m141286a(c22399e.f157921b);
        this.f153345g = u12.m141286a(c22399e.f157922c);
        this.f153346h = u12.m141286a(c22399e.f157923d);
        float f3 = c22399e.f157924e;
        if (f3 == -3.4028235E38f) {
            f3 = 0.97f;
        }
        this.f153349k = f3;
        float f4 = c22399e.f157925f;
        if (f4 == -3.4028235E38f) {
            f4 = 1.03f;
        }
        this.f153348j = f4;
        if (f3 == 1.0f && f4 == 1.0f) {
            this.f153342d = C16907C.TIME_UNSET;
        }
        m137099b();
    }

    /* JADX INFO: renamed from: c */
    public final void m137104c() {
        long j3 = this.f153347i;
        if (j3 == C16907C.TIME_UNSET) {
            return;
        }
        long j4 = j3 + this.f153340b;
        this.f153347i = j4;
        long j5 = this.f153346h;
        if (j5 != C16907C.TIME_UNSET && j4 > j5) {
            this.f153347i = j5;
        }
        this.f153351m = C16907C.TIME_UNSET;
    }
}
