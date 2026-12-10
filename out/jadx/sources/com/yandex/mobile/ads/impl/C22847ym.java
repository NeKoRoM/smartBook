package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ym */
/* JADX INFO: loaded from: classes2.dex */
public final class C22847ym implements xr0, xr0.InterfaceC22778a {

    /* JADX INFO: renamed from: b */
    public final xr0 f161461b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private xr0.InterfaceC22778a f161462c;

    /* JADX INFO: renamed from: d */
    private a[] f161463d = new a[0];

    /* JADX INFO: renamed from: e */
    private long f161464e;

    /* JADX INFO: renamed from: f */
    long f161465f;

    /* JADX INFO: renamed from: g */
    long f161466g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ym$a */
    /* JADX INFO: loaded from: classes14.dex */
    private final class a implements wm1 {

        /* JADX INFO: renamed from: a */
        public final wm1 f161467a;

        /* JADX INFO: renamed from: b */
        private boolean f161468b;

        public a(wm1 wm1Var) {
            this.f161467a = wm1Var;
        }

        @Override // com.yandex.mobile.ads.impl.wm1
        /* JADX INFO: renamed from: a */
        public final int mo140213a(long j3) {
            if (C22847ym.this.f161464e != C16907C.TIME_UNSET) {
                return -3;
            }
            return this.f161467a.mo140213a(j3);
        }

        @Override // com.yandex.mobile.ads.impl.wm1
        /* JADX INFO: renamed from: a */
        public final int mo140214a(l80 l80Var, C21434cw c21434cw, int i3) {
            if (C22847ym.this.f161464e != C16907C.TIME_UNSET) {
                return -3;
            }
            if (this.f161468b) {
                c21434cw.m134516d(4);
                return -4;
            }
            int iMo140214a = this.f161467a.mo140214a(l80Var, c21434cw, i3);
            if (iMo140214a == -5) {
                k80 k80Var = l80Var.f155015b;
                k80Var.getClass();
                int i4 = k80Var.f154439C;
                if (i4 != 0 || k80Var.f154440D != 0) {
                    C22847ym c22847ym = C22847ym.this;
                    if (c22847ym.f161465f != 0) {
                        i4 = 0;
                    }
                    l80Var.f155015b = k80Var.m137954a().m138034d(i4).m138036e(c22847ym.f161466g == Long.MIN_VALUE ? k80Var.f154440D : 0).m138026a();
                }
                return -5;
            }
            C22847ym c22847ym2 = C22847ym.this;
            long j3 = c22847ym2.f161466g;
            if (j3 == Long.MIN_VALUE || ((iMo140214a != -4 || c21434cw.f151163f < j3) && !(iMo140214a == -3 && c22847ym2.getBufferedPositionUs() == Long.MIN_VALUE && !c21434cw.f151162e))) {
                return iMo140214a;
            }
            c21434cw.mo134512b();
            c21434cw.m134516d(4);
            this.f161468b = true;
            return -4;
        }

        @Override // com.yandex.mobile.ads.impl.wm1
        /* JADX INFO: renamed from: a */
        public final void mo140215a() throws IOException {
            this.f161467a.mo140215a();
        }

        @Override // com.yandex.mobile.ads.impl.wm1
        /* JADX INFO: renamed from: d */
        public final boolean mo140216d() {
            return C22847ym.this.f161464e == C16907C.TIME_UNSET && this.f161467a.mo140216d();
        }
    }

    public C22847ym(xr0 xr0Var, boolean z2, long j3, long j4) {
        this.f161461b = xr0Var;
        this.f161464e = z2 ? j3 : C16907C.TIME_UNSET;
        this.f161465f = j3;
        this.f161466g = j4;
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    /* JADX INFO: renamed from: a */
    public final long mo140801a(long j3, mq1 mq1Var) {
        long j4 = this.f161465f;
        if (j3 == j4) {
            return j4;
        }
        int i3 = u12.f159069a;
        long jMax = Math.max(0L, Math.min(mq1Var.f155621a, j3 - j4));
        long j5 = mq1Var.f155622b;
        long j6 = this.f161466g;
        long jMax2 = Math.max(0L, Math.min(j5, j6 == Long.MIN_VALUE ? Long.MAX_VALUE : j6 - j3));
        if (jMax != mq1Var.f155621a || jMax2 != mq1Var.f155622b) {
            mq1Var = new mq1(jMax, jMax2);
        }
        return this.f161461b.mo140801a(j3, mq1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007b, code lost:
    
        if (r1 > r3) goto L32;
     */
    @Override // com.yandex.mobile.ads.impl.xr0
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo140802a(o30[] o30VarArr, boolean[] zArr, wm1[] wm1VarArr, boolean[] zArr2, long j3) {
        this.f161463d = new a[wm1VarArr.length];
        wm1[] wm1VarArr2 = new wm1[wm1VarArr.length];
        int i3 = 0;
        while (true) {
            wm1 wm1Var = null;
            if (i3 >= wm1VarArr.length) {
                break;
            }
            a[] aVarArr = this.f161463d;
            a aVar = (a) wm1VarArr[i3];
            aVarArr[i3] = aVar;
            if (aVar != null) {
                wm1Var = aVar.f161467a;
            }
            wm1VarArr2[i3] = wm1Var;
            i3++;
        }
        long jMo140802a = this.f161461b.mo140802a(o30VarArr, zArr, wm1VarArr2, zArr2, j3);
        long j4 = this.f161464e;
        long j5 = C16907C.TIME_UNSET;
        if (j4 != C16907C.TIME_UNSET) {
            long j6 = this.f161465f;
            if (j3 == j6 && j6 != 0) {
                for (o30 o30Var : o30VarArr) {
                    if (o30Var != null) {
                        k80 k80VarMo139346e = o30Var.mo139346e();
                        if (!xv0.m142840a(k80VarMo139346e.f154455m, k80VarMo139346e.f154452j)) {
                            j5 = jMo140802a;
                            break;
                        }
                    }
                }
            }
        }
        this.f161464e = j5;
        if (jMo140802a != j3) {
            if (jMo140802a >= this.f161465f) {
                long j7 = this.f161466g;
                if (j7 != Long.MIN_VALUE) {
                }
            }
            throw new IllegalStateException();
        }
        for (int i4 = 0; i4 < wm1VarArr.length; i4++) {
            wm1 wm1Var2 = wm1VarArr2[i4];
            if (wm1Var2 == null) {
                this.f161463d[i4] = null;
            } else {
                a[] aVarArr2 = this.f161463d;
                a aVar2 = aVarArr2[i4];
                if (aVar2 == null || aVar2.f161467a != wm1Var2) {
                    aVarArr2[i4] = new a(wm1Var2);
                }
            }
            wm1VarArr[i4] = this.f161463d[i4];
        }
        return jMo140802a;
    }

    /* JADX INFO: renamed from: a */
    public final void m143266a(long j3) {
        this.f161465f = 0L;
        this.f161466g = j3;
    }

    @Override // com.yandex.mobile.ads.impl.tq1.InterfaceC22518a
    /* JADX INFO: renamed from: a */
    public final void mo133766a(tq1 tq1Var) {
        xr0.InterfaceC22778a interfaceC22778a = this.f161462c;
        interfaceC22778a.getClass();
        interfaceC22778a.mo133766a(this);
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    /* JADX INFO: renamed from: a */
    public final void mo140806a(xr0.InterfaceC22778a interfaceC22778a, long j3) {
        this.f161462c = interfaceC22778a;
        this.f161461b.mo140806a(this, j3);
    }

    @Override // com.yandex.mobile.ads.impl.xr0.InterfaceC22778a
    /* JADX INFO: renamed from: a */
    public final void mo133767a(xr0 xr0Var) {
        xr0.InterfaceC22778a interfaceC22778a = this.f161462c;
        interfaceC22778a.getClass();
        interfaceC22778a.mo133767a((xr0) this);
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final boolean continueLoading(long j3) {
        return this.f161461b.continueLoading(j3);
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final void discardBuffer(long j3, boolean z2) {
        this.f161461b.discardBuffer(j3, z2);
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final long getBufferedPositionUs() {
        long bufferedPositionUs = this.f161461b.getBufferedPositionUs();
        if (bufferedPositionUs != Long.MIN_VALUE) {
            long j3 = this.f161466g;
            if (j3 == Long.MIN_VALUE || bufferedPositionUs < j3) {
                return bufferedPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final long getNextLoadPositionUs() {
        long nextLoadPositionUs = this.f161461b.getNextLoadPositionUs();
        if (nextLoadPositionUs != Long.MIN_VALUE) {
            long j3 = this.f161466g;
            if (j3 == Long.MIN_VALUE || nextLoadPositionUs < j3) {
                return nextLoadPositionUs;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final sy1 getTrackGroups() {
        return this.f161461b.getTrackGroups();
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final boolean isLoading() {
        return this.f161461b.isLoading();
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final void maybeThrowPrepareError() throws IOException {
        this.f161461b.maybeThrowPrepareError();
    }

    @Override // com.yandex.mobile.ads.impl.xr0
    public final long readDiscontinuity() {
        long j3 = this.f161464e;
        if (j3 != C16907C.TIME_UNSET) {
            this.f161464e = C16907C.TIME_UNSET;
            long discontinuity = readDiscontinuity();
            return discontinuity != C16907C.TIME_UNSET ? discontinuity : j3;
        }
        long discontinuity2 = this.f161461b.readDiscontinuity();
        if (discontinuity2 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        if (discontinuity2 < this.f161465f) {
            throw new IllegalStateException();
        }
        long j4 = this.f161466g;
        if (j4 == Long.MIN_VALUE || discontinuity2 <= j4) {
            return discontinuity2;
        }
        throw new IllegalStateException();
    }

    @Override // com.yandex.mobile.ads.impl.tq1
    public final void reevaluateBuffer(long j3) {
        this.f161461b.reevaluateBuffer(j3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (r0 > r6) goto L17;
     */
    @Override // com.yandex.mobile.ads.impl.xr0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long seekToUs(long j3) {
        this.f161464e = C16907C.TIME_UNSET;
        for (a aVar : this.f161463d) {
            if (aVar != null) {
                aVar.f161468b = false;
            }
        }
        long jSeekToUs = this.f161461b.seekToUs(j3);
        if (jSeekToUs != j3) {
            if (jSeekToUs >= this.f161465f) {
                long j4 = this.f161466g;
                if (j4 != Long.MIN_VALUE) {
                }
            }
            throw new IllegalStateException();
        }
        return jSeekToUs;
    }
}
