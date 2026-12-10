package com.yandex.mobile.ads.impl;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.monetization.ads.exo.drm.C17573d;
import com.monetization.ads.exo.drm.InterfaceC17579g;

/* JADX INFO: loaded from: classes2.dex */
public final class zf1 extends AbstractC22131ni implements xf1.InterfaceC22757b {

    /* JADX INFO: renamed from: h */
    private final rr0 f161886h;

    /* JADX INFO: renamed from: i */
    private final rr0.C22400f f161887i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC21568et.a f161888j;

    /* JADX INFO: renamed from: k */
    private final wf1.InterfaceC22691a f161889k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC17579g f161890l;

    /* JADX INFO: renamed from: m */
    private final nn0 f161891m;

    /* JADX INFO: renamed from: n */
    private final int f161892n;

    /* JADX INFO: renamed from: o */
    private boolean f161893o;

    /* JADX INFO: renamed from: p */
    private long f161894p;

    /* JADX INFO: renamed from: q */
    private boolean f161895q;

    /* JADX INFO: renamed from: r */
    private boolean f161896r;

    /* JADX INFO: renamed from: s */
    @Nullable
    private uz1 f161897s;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf1$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C22890a implements ds0.InterfaceC21497a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC21568et.a f161898a;

        /* JADX INFO: renamed from: b */
        private wf1.InterfaceC22691a f161899b;

        /* JADX INFO: renamed from: c */
        private b10 f161900c;

        /* JADX INFO: renamed from: d */
        private nn0 f161901d;

        public C22890a(InterfaceC21568et.a aVar, final k40 k40Var) {
            this(aVar, new wf1.InterfaceC22691a() { // from class: com.yandex.mobile.ads.impl.rz2
                @Override // com.yandex.mobile.ads.impl.wf1.InterfaceC22691a
                /* JADX INFO: renamed from: a */
                public final wf1 mo140589a(lc1 lc1Var) {
                    return zf1.C22890a.m143553a(k40Var, lc1Var);
                }
            });
        }

        public C22890a(InterfaceC21568et.a aVar, wf1.InterfaceC22691a interfaceC22691a) {
            this(aVar, interfaceC22691a, new C17573d(), new C21890jx());
        }

        public C22890a(InterfaceC21568et.a aVar, wf1.InterfaceC22691a interfaceC22691a, C17573d c17573d, C21890jx c21890jx) {
            this.f161898a = aVar;
            this.f161899b = interfaceC22691a;
            this.f161900c = c17573d;
            this.f161901d = c21890jx;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ wf1 m143553a(k40 k40Var, lc1 lc1Var) {
            return new C21801ik(k40Var);
        }

        /* JADX INFO: renamed from: a */
        public final zf1 m143555a(rr0 rr0Var) {
            rr0Var.f157883c.getClass();
            Object obj = rr0Var.f157883c.f157937g;
            return new zf1(rr0Var, this.f161898a, this.f161899b, this.f161900c.mo116170a(rr0Var), this.f161901d, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        }
    }

    private zf1(rr0 rr0Var, InterfaceC21568et.a aVar, wf1.InterfaceC22691a interfaceC22691a, InterfaceC17579g interfaceC17579g, nn0 nn0Var, int i3) {
        this.f161887i = (rr0.C22400f) C21988le.m138527a(rr0Var.f157883c);
        this.f161886h = rr0Var;
        this.f161888j = aVar;
        this.f161889k = interfaceC22691a;
        this.f161890l = interfaceC17579g;
        this.f161891m = nn0Var;
        this.f161892n = i3;
        this.f161893o = true;
        this.f161894p = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: a */
    public final xr0 mo135544a(ds0.C21498b c21498b, InterfaceC22307qb interfaceC22307qb, long j3) {
        InterfaceC21568et interfaceC21568etMo135984a = this.f161888j.mo135984a();
        uz1 uz1Var = this.f161897s;
        if (uz1Var != null) {
            interfaceC21568etMo135984a.mo135983a(uz1Var);
        }
        return new xf1(this.f161887i.f157931a, interfaceC21568etMo135984a, this.f161889k.mo140589a(m139137c()), this.f161890l, m139130a(c21498b), this.f161891m, m139135b(c21498b), this, interfaceC22307qb, this.f161887i.f157935e, this.f161892n);
    }

    /* JADX INFO: renamed from: a */
    public final void m143552a(long j3, boolean z2, boolean z3) {
        if (j3 == C16907C.TIME_UNSET) {
            j3 = this.f161894p;
        }
        if (!this.f161893o && this.f161894p == j3 && this.f161895q == z2 && this.f161896r == z3) {
            return;
        }
        this.f161894p = j3;
        this.f161895q = z2;
        this.f161896r = z3;
        this.f161893o = false;
        long j4 = this.f161894p;
        is1 is1Var = new is1(j4, j4, this.f161895q, this.f161896r, this.f161886h);
        cy1 yf1Var = is1Var;
        if (this.f161893o) {
            yf1Var = new yf1(is1Var);
        }
        m139132a(yf1Var);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22131ni
    /* JADX INFO: renamed from: a */
    protected final void mo139133a(@Nullable uz1 uz1Var) {
        this.f161897s = uz1Var;
        this.f161890l.prepare();
        InterfaceC17579g interfaceC17579g = this.f161890l;
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        interfaceC17579g.mo116146a(looperMyLooper, m139137c());
        long j3 = this.f161894p;
        is1 is1Var = new is1(j3, j3, this.f161895q, this.f161896r, this.f161886h);
        cy1 yf1Var = is1Var;
        if (this.f161893o) {
            yf1Var = new yf1(is1Var);
        }
        m139132a(yf1Var);
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    /* JADX INFO: renamed from: a */
    public final void mo135551a(xr0 xr0Var) {
        ((xf1) xr0Var).m142758i();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22131ni
    /* JADX INFO: renamed from: e */
    protected final void mo139139e() {
        this.f161890l.release();
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    public final rr0 getMediaItem() {
        return this.f161886h;
    }

    @Override // com.yandex.mobile.ads.impl.ds0
    public final void maybeThrowSourceInfoRefreshError() {
    }
}
