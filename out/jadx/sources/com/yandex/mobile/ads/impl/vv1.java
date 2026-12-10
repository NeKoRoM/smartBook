package com.yandex.mobile.ads.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes14.dex */
abstract class vv1 {

    /* JADX INFO: renamed from: b */
    private ty1 f160311b;

    /* JADX INFO: renamed from: c */
    private i40 f160312c;

    /* JADX INFO: renamed from: d */
    private i81 f160313d;

    /* JADX INFO: renamed from: e */
    private long f160314e;

    /* JADX INFO: renamed from: f */
    private long f160315f;

    /* JADX INFO: renamed from: g */
    private long f160316g;

    /* JADX INFO: renamed from: h */
    private int f160317h;

    /* JADX INFO: renamed from: i */
    private int f160318i;

    /* JADX INFO: renamed from: k */
    private long f160320k;

    /* JADX INFO: renamed from: l */
    private boolean f160321l;

    /* JADX INFO: renamed from: m */
    private boolean f160322m;

    /* JADX INFO: renamed from: a */
    private final g81 f160310a = new g81();

    /* JADX INFO: renamed from: j */
    private C22657a f160319j = new C22657a();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vv1$a */
    /* JADX INFO: loaded from: classes12.dex */
    static class C22657a {

        /* JADX INFO: renamed from: a */
        k80 f160323a;

        /* JADX INFO: renamed from: b */
        z70.C22878a f160324b;

        C22657a() {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vv1$b */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C22658b implements i81 {
        private C22658b() {
        }

        @Override // com.yandex.mobile.ads.impl.i81
        /* JADX INFO: renamed from: a */
        public final long mo137378a(C21435cx c21435cx) {
            return -1L;
        }

        @Override // com.yandex.mobile.ads.impl.i81
        /* JADX INFO: renamed from: a */
        public final lq1 mo137379a() {
            return new lq1.C22017b(C16907C.TIME_UNSET, 0L);
        }

        @Override // com.yandex.mobile.ads.impl.i81
        /* JADX INFO: renamed from: a */
        public final void mo137380a(long j3) {
        }
    }

    /* JADX INFO: renamed from: a */
    final int m142244a(C21435cx c21435cx, od1 od1Var) throws IOException {
        if (this.f160311b == null) {
            throw new IllegalStateException();
        }
        int i3 = u12.f159069a;
        int i4 = this.f160317h;
        if (i4 == 0) {
            while (this.f160310a.m136623a(c21435cx)) {
                this.f160320k = c21435cx.mo135097a() - this.f160315f;
                if (!mo135343a(this.f160310a.m136624b(), this.f160315f, this.f160319j)) {
                    k80 k80Var = this.f160319j.f160323a;
                    this.f160318i = k80Var.f154437A;
                    if (!this.f160322m) {
                        this.f160311b.mo136066a(k80Var);
                        this.f160322m = true;
                    }
                    z70.C22878a c22878a = this.f160319j.f160324b;
                    if (c22878a != null) {
                        this.f160313d = c22878a;
                    } else if (c21435cx.mo135102b() == -1) {
                        this.f160313d = new C22658b();
                    } else {
                        h81 h81VarM136622a = this.f160310a.m136622a();
                        this.f160313d = new C22279px(this, this.f160315f, c21435cx.mo135102b(), h81VarM136622a.f153105d + h81VarM136622a.f153106e, h81VarM136622a.f153103b, (h81VarM136622a.f153102a & 4) != 0);
                    }
                    this.f160317h = 2;
                    this.f160310a.m136626d();
                    return 0;
                }
                this.f160315f = c21435cx.mo135097a();
            }
            this.f160317h = 3;
            return -1;
        }
        if (i4 == 1) {
            c21435cx.mo135098a((int) this.f160315f);
            this.f160317h = 2;
            return 0;
        }
        if (i4 != 2) {
            if (i4 == 3) {
                return -1;
            }
            throw new IllegalStateException();
        }
        long jMo137378a = this.f160313d.mo137378a(c21435cx);
        if (jMo137378a >= 0) {
            od1Var.f156251a = jMo137378a;
            return 1;
        }
        if (jMo137378a < -1) {
            mo135344c(-(jMo137378a + 2));
        }
        if (!this.f160321l) {
            lq1 lq1VarMo137379a = this.f160313d.mo137379a();
            if (lq1VarMo137379a == null) {
                throw new IllegalStateException();
            }
            this.f160312c.mo135629a(lq1VarMo137379a);
            this.f160321l = true;
        }
        if (this.f160320k <= 0 && !this.f160310a.m136623a(c21435cx)) {
            this.f160317h = 3;
            return -1;
        }
        this.f160320k = 0L;
        ca1 ca1VarM136624b = this.f160310a.m136624b();
        long jMo135341a = mo135341a(ca1VarM136624b);
        if (jMo135341a >= 0) {
            long j3 = this.f160316g;
            if (j3 + jMo135341a >= this.f160314e) {
                long jM142245a = m142245a(j3);
                this.f160311b.mo136064a(ca1VarM136624b.m134765e(), ca1VarM136624b);
                this.f160311b.mo136065a(jM142245a, 1, ca1VarM136624b.m134765e(), 0, null);
                this.f160314e = -1L;
            }
        }
        this.f160316g += jMo135341a;
        return 0;
    }

    /* JADX INFO: renamed from: a */
    protected final long m142245a(long j3) {
        return (j3 * 1000000) / ((long) this.f160318i);
    }

    /* JADX INFO: renamed from: a */
    protected abstract long mo135341a(ca1 ca1Var);

    /* JADX INFO: renamed from: a */
    final void m142246a(long j3, long j4) {
        this.f160310a.m136625c();
        if (j3 == 0) {
            mo135342a(!this.f160321l);
            return;
        }
        if (this.f160317h != 0) {
            long jM142248b = m142248b(j4);
            this.f160314e = jM142248b;
            i81 i81Var = this.f160313d;
            int i3 = u12.f159069a;
            i81Var.mo137380a(jM142248b);
            this.f160317h = 2;
        }
    }

    /* JADX INFO: renamed from: a */
    final void m142247a(i40 i40Var, ty1 ty1Var) {
        this.f160312c = i40Var;
        this.f160311b = ty1Var;
        mo135342a(true);
    }

    /* JADX INFO: renamed from: a */
    protected void mo135342a(boolean z2) {
        if (z2) {
            this.f160319j = new C22657a();
            this.f160315f = 0L;
            this.f160317h = 0;
        } else {
            this.f160317h = 1;
        }
        this.f160314e = -1L;
        this.f160316g = 0L;
    }

    @EnsuresNonNullIf
    /* JADX INFO: renamed from: a */
    protected abstract boolean mo135343a(ca1 ca1Var, long j3, C22657a c22657a) throws IOException;

    /* JADX INFO: renamed from: b */
    protected final long m142248b(long j3) {
        return (((long) this.f160318i) * j3) / 1000000;
    }

    /* JADX INFO: renamed from: c */
    protected void mo135344c(long j3) {
        this.f160316g = j3;
    }
}
