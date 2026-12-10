package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.px */
/* JADX INFO: loaded from: classes11.dex */
final class C22279px implements i81 {

    /* JADX INFO: renamed from: a */
    private final h81 f156997a;

    /* JADX INFO: renamed from: b */
    private final long f156998b;

    /* JADX INFO: renamed from: c */
    private final long f156999c;

    /* JADX INFO: renamed from: d */
    private final vv1 f157000d;

    /* JADX INFO: renamed from: e */
    private int f157001e;

    /* JADX INFO: renamed from: f */
    private long f157002f;

    /* JADX INFO: renamed from: g */
    private long f157003g;

    /* JADX INFO: renamed from: h */
    private long f157004h;

    /* JADX INFO: renamed from: i */
    private long f157005i;

    /* JADX INFO: renamed from: j */
    private long f157006j;

    /* JADX INFO: renamed from: k */
    private long f157007k;

    /* JADX INFO: renamed from: l */
    private long f157008l;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.px$a */
    private final class a implements lq1 {
        private a() {
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final lq1.C22016a mo133863b(long j3) {
            long jM142248b = C22279px.this.f157000d.m142248b(j3);
            C22279px c22279px = C22279px.this;
            long j4 = c22279px.f156998b;
            long j5 = c22279px.f156999c;
            int i3 = u12.f159069a;
            nq1 nq1Var = new nq1(j3, Math.max(j4, Math.min(((((j5 - j4) * jM142248b) / c22279px.f157002f) + j4) - 30000, j5 - 1)));
            return new lq1.C22016a(nq1Var, nq1Var);
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: b */
        public final boolean mo133864b() {
            return true;
        }

        @Override // com.yandex.mobile.ads.impl.lq1
        /* JADX INFO: renamed from: c */
        public final long mo133865c() {
            C22279px c22279px = C22279px.this;
            return c22279px.f157000d.m142245a(c22279px.f157002f);
        }
    }

    public C22279px(vv1 vv1Var, long j3, long j4, long j5, long j6, boolean z2) {
        C21988le.m138531a(j3 >= 0 && j4 > j3);
        this.f157000d = vv1Var;
        this.f156998b = j3;
        this.f156999c = j4;
        if (j5 == j4 - j3 || z2) {
            this.f157002f = j6;
            this.f157001e = 4;
        } else {
            this.f157001e = 0;
        }
        this.f156997a = new h81();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    @Override // com.yandex.mobile.ads.impl.i81
    /* JADX INFO: renamed from: a */
    public final long mo137378a(C21435cx c21435cx) throws IOException {
        long jMax;
        long j3;
        int i3 = this.f157001e;
        if (i3 == 0) {
            long jMo135097a = c21435cx.mo135097a();
            this.f157003g = jMo135097a;
            this.f157001e = 1;
            long j4 = this.f156999c - 65307;
            if (j4 > jMo135097a) {
                return j4;
            }
        } else if (i3 != 1) {
            if (i3 == 2) {
                if (this.f157005i == this.f157006j) {
                    jMax = -1;
                    j3 = -1;
                } else {
                    long jMo135097a2 = c21435cx.mo135097a();
                    if (this.f156997a.m136915a(c21435cx, this.f157006j)) {
                        this.f156997a.m136916a(c21435cx, false);
                        c21435cx.mo135108c();
                        long j5 = this.f157004h;
                        h81 h81Var = this.f156997a;
                        long j6 = h81Var.f153103b;
                        long j7 = j5 - j6;
                        int i4 = h81Var.f153105d + h81Var.f153106e;
                        if (0 > j7 || j7 >= 72000) {
                            if (j7 < 0) {
                                this.f157006j = jMo135097a2;
                                this.f157008l = j6;
                            } else {
                                this.f157005i = c21435cx.mo135097a() + ((long) i4);
                                this.f157007k = this.f156997a.f153103b;
                            }
                            long j8 = this.f157006j;
                            long j9 = this.f157005i;
                            if (j8 - j9 < 100000) {
                                this.f157006j = j9;
                                jMax = j9;
                            } else {
                                long jMo135097a3 = c21435cx.mo135097a() - (((long) i4) * (j7 <= 0 ? 2L : 1L));
                                long j10 = this.f157006j;
                                long j11 = this.f157005i;
                                int i5 = u12.f159069a;
                                jMax = Math.max(j11, Math.min(jMo135097a3 + (((j10 - j11) * j7) / (this.f157008l - this.f157007k)), j10 - 1));
                            }
                        } else {
                            jMax = -1;
                        }
                        j3 = -1;
                    } else {
                        jMax = this.f157005i;
                        if (jMax == jMo135097a2) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j3 = -1;
                    }
                }
                if (jMax != j3) {
                    return jMax;
                }
                this.f157001e = 3;
            } else {
                if (i3 != 3) {
                    if (i3 == 4) {
                        return -1L;
                    }
                    throw new IllegalStateException();
                }
                j3 = -1;
            }
            while (true) {
                this.f156997a.m136915a(c21435cx, j3);
                this.f156997a.m136916a(c21435cx, false);
                h81 h81Var2 = this.f156997a;
                if (h81Var2.f153103b > this.f157004h) {
                    c21435cx.mo135108c();
                    this.f157001e = 4;
                    return -(this.f157007k + 2);
                }
                c21435cx.mo135098a(h81Var2.f153105d + h81Var2.f153106e);
                this.f157005i = c21435cx.mo135097a();
                this.f157007k = this.f156997a.f153103b;
                j3 = -1;
            }
        }
        h81 h81Var3 = this.f156997a;
        h81Var3.f153102a = 0;
        h81Var3.f153103b = 0L;
        h81Var3.f153104c = 0;
        h81Var3.f153105d = 0;
        h81Var3.f153106e = 0;
        if (!h81Var3.m136915a(c21435cx, -1L)) {
            throw new EOFException();
        }
        this.f156997a.m136916a(c21435cx, false);
        h81 h81Var4 = this.f156997a;
        c21435cx.mo135098a(h81Var4.f153105d + h81Var4.f153106e);
        long j12 = this.f156997a.f153103b;
        while (true) {
            h81 h81Var5 = this.f156997a;
            if ((h81Var5.f153102a & 4) == 4 || !h81Var5.m136915a(c21435cx, -1L) || c21435cx.mo135097a() >= this.f156999c || !this.f156997a.m136916a(c21435cx, true)) {
                break;
            }
            h81 h81Var6 = this.f156997a;
            try {
                c21435cx.mo135098a(h81Var6.f153105d + h81Var6.f153106e);
                j12 = this.f156997a.f153103b;
            } catch (EOFException unused) {
            }
        }
        this.f157002f = j12;
        this.f157001e = 4;
        return this.f157003g;
    }

    @Override // com.yandex.mobile.ads.impl.i81
    @Nullable
    /* JADX INFO: renamed from: a */
    public final lq1 mo137379a() {
        if (this.f157002f != 0) {
            return new a();
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.i81
    /* JADX INFO: renamed from: a */
    public final void mo137380a(long j3) {
        long j4 = this.f157002f - 1;
        int i3 = u12.f159069a;
        this.f157004h = Math.max(0L, Math.min(j3, j4));
        this.f157001e = 2;
        this.f157005i = this.f156998b;
        this.f157006j = this.f156999c;
        this.f157007k = 0L;
        this.f157008l = this.f157002f;
    }
}
