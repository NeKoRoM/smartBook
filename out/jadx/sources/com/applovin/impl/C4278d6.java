package com.applovin.impl;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.d6 */
/* JADX INFO: loaded from: classes9.dex */
public final class C4278d6 implements InterfaceC4505jc {

    /* JADX INFO: renamed from: a */
    private final float f53811a;

    /* JADX INFO: renamed from: b */
    private final float f53812b;

    /* JADX INFO: renamed from: c */
    private final long f53813c;

    /* JADX INFO: renamed from: d */
    private final float f53814d;

    /* JADX INFO: renamed from: e */
    private final long f53815e;

    /* JADX INFO: renamed from: f */
    private final long f53816f;

    /* JADX INFO: renamed from: g */
    private final float f53817g;

    /* JADX INFO: renamed from: h */
    private long f53818h;

    /* JADX INFO: renamed from: i */
    private long f53819i;

    /* JADX INFO: renamed from: j */
    private long f53820j;

    /* JADX INFO: renamed from: k */
    private long f53821k;

    /* JADX INFO: renamed from: l */
    private long f53822l;

    /* JADX INFO: renamed from: m */
    private long f53823m;

    /* JADX INFO: renamed from: n */
    private float f53824n;

    /* JADX INFO: renamed from: o */
    private float f53825o;

    /* JADX INFO: renamed from: p */
    private float f53826p;

    /* JADX INFO: renamed from: q */
    private long f53827q;

    /* JADX INFO: renamed from: r */
    private long f53828r;

    /* JADX INFO: renamed from: s */
    private long f53829s;

    /* JADX INFO: renamed from: com.applovin.impl.d6$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private float f53830a = 0.97f;

        /* JADX INFO: renamed from: b */
        private float f53831b = 1.03f;

        /* JADX INFO: renamed from: c */
        private long f53832c = 1000;

        /* JADX INFO: renamed from: d */
        private float f53833d = 1.0E-7f;

        /* JADX INFO: renamed from: e */
        private long f53834e = AbstractC5117t2.m52559a(20L);

        /* JADX INFO: renamed from: f */
        private long f53835f = AbstractC5117t2.m52559a(500L);

        /* JADX INFO: renamed from: g */
        private float f53836g = 0.999f;

        /* JADX INFO: renamed from: a */
        public C4278d6 m47112a() {
            return new C4278d6(this.f53830a, this.f53831b, this.f53832c, this.f53833d, this.f53834e, this.f53835f, this.f53836g);
        }
    }

    private C4278d6(float f3, float f4, long j3, float f5, long j4, long j5, float f6) {
        this.f53811a = f3;
        this.f53812b = f4;
        this.f53813c = j3;
        this.f53814d = f5;
        this.f53815e = j4;
        this.f53816f = j5;
        this.f53817g = f6;
        this.f53818h = C16907C.TIME_UNSET;
        this.f53819i = C16907C.TIME_UNSET;
        this.f53821k = C16907C.TIME_UNSET;
        this.f53822l = C16907C.TIME_UNSET;
        this.f53825o = f3;
        this.f53824n = f4;
        this.f53826p = 1.0f;
        this.f53827q = C16907C.TIME_UNSET;
        this.f53820j = C16907C.TIME_UNSET;
        this.f53823m = C16907C.TIME_UNSET;
        this.f53828r = C16907C.TIME_UNSET;
        this.f53829s = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private static long m47103a(long j3, long j4, float f3) {
        return (long) ((j3 * f3) + ((1.0f - f3) * j4));
    }

    /* JADX INFO: renamed from: b */
    private void m47104b(long j3) {
        long j4 = this.f53828r + (this.f53829s * 3);
        if (this.f53823m > j4) {
            float fM52559a = AbstractC5117t2.m52559a(this.f53813c);
            this.f53823m = AbstractC4908rc.m51216a(j4, this.f53820j, this.f53823m - (((long) ((this.f53826p - 1.0f) * fM52559a)) + ((long) ((this.f53824n - 1.0f) * fM52559a))));
            return;
        }
        long jM53964b = AbstractC5288xp.m53964b(j3 - ((long) (Math.max(0.0f, this.f53826p - 1.0f) / this.f53814d)), this.f53823m, j4);
        this.f53823m = jM53964b;
        long j5 = this.f53822l;
        if (j5 == C16907C.TIME_UNSET || jM53964b <= j5) {
            return;
        }
        this.f53823m = j5;
    }

    /* JADX INFO: renamed from: b */
    private void m47105b(long j3, long j4) {
        long j5 = j3 - j4;
        long j6 = this.f53828r;
        if (j6 == C16907C.TIME_UNSET) {
            this.f53828r = j5;
            this.f53829s = 0L;
        } else {
            long jMax = Math.max(j5, m47103a(j6, j5, this.f53817g));
            this.f53828r = jMax;
            this.f53829s = m47103a(this.f53829s, Math.abs(j5 - jMax), this.f53817g);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m47106c() {
        long j3 = this.f53818h;
        if (j3 != C16907C.TIME_UNSET) {
            long j4 = this.f53819i;
            if (j4 != C16907C.TIME_UNSET) {
                j3 = j4;
            }
            long j5 = this.f53821k;
            if (j5 != C16907C.TIME_UNSET && j3 < j5) {
                j3 = j5;
            }
            long j6 = this.f53822l;
            if (j6 != C16907C.TIME_UNSET && j3 > j6) {
                j3 = j6;
            }
        } else {
            j3 = -9223372036854775807L;
        }
        if (this.f53820j == j3) {
            return;
        }
        this.f53820j = j3;
        this.f53823m = j3;
        this.f53828r = C16907C.TIME_UNSET;
        this.f53829s = C16907C.TIME_UNSET;
        this.f53827q = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4505jc
    /* JADX INFO: renamed from: a */
    public float mo47107a(long j3, long j4) {
        if (this.f53818h == C16907C.TIME_UNSET) {
            return 1.0f;
        }
        m47105b(j3, j4);
        if (this.f53827q != C16907C.TIME_UNSET && SystemClock.elapsedRealtime() - this.f53827q < this.f53813c) {
            return this.f53826p;
        }
        this.f53827q = SystemClock.elapsedRealtime();
        m47104b(j3);
        long j5 = j3 - this.f53823m;
        if (Math.abs(j5) < this.f53815e) {
            this.f53826p = 1.0f;
        } else {
            this.f53826p = AbstractC5288xp.m53910a((this.f53814d * j5) + 1.0f, this.f53825o, this.f53824n);
        }
        return this.f53826p;
    }

    @Override // com.applovin.impl.InterfaceC4505jc
    /* JADX INFO: renamed from: a */
    public void mo47108a() {
        long j3 = this.f53823m;
        if (j3 == C16907C.TIME_UNSET) {
            return;
        }
        long j4 = j3 + this.f53816f;
        this.f53823m = j4;
        long j5 = this.f53822l;
        if (j5 != C16907C.TIME_UNSET && j4 > j5) {
            this.f53823m = j5;
        }
        this.f53827q = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4505jc
    /* JADX INFO: renamed from: a */
    public void mo47109a(long j3) {
        this.f53819i = j3;
        m47106c();
    }

    @Override // com.applovin.impl.InterfaceC4505jc
    /* JADX INFO: renamed from: a */
    public void mo47110a(C4946sd.f fVar) {
        this.f53818h = AbstractC5117t2.m52559a(fVar.f58044a);
        this.f53821k = AbstractC5117t2.m52559a(fVar.f58045b);
        this.f53822l = AbstractC5117t2.m52559a(fVar.f58046c);
        float f3 = fVar.f58047d;
        if (f3 == -3.4028235E38f) {
            f3 = this.f53811a;
        }
        this.f53825o = f3;
        float f4 = fVar.f58048f;
        if (f4 == -3.4028235E38f) {
            f4 = this.f53812b;
        }
        this.f53824n = f4;
        m47106c();
    }

    @Override // com.applovin.impl.InterfaceC4505jc
    /* JADX INFO: renamed from: b */
    public long mo47111b() {
        return this.f53823m;
    }
}
