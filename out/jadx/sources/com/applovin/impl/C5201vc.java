package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.vc */
/* JADX INFO: loaded from: classes.dex */
public final class C5201vc implements InterfaceC5202vd, InterfaceC5202vd.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4174ae.a f59827a;

    /* JADX INFO: renamed from: b */
    private final long f59828b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4742n0 f59829c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4174ae f59830d;

    /* JADX INFO: renamed from: f */
    private InterfaceC5202vd f59831f;

    /* JADX INFO: renamed from: g */
    private InterfaceC5202vd.a f59832g;

    /* JADX INFO: renamed from: h */
    private long f59833h = C16907C.TIME_UNSET;

    public C5201vc(InterfaceC4174ae.a aVar, InterfaceC4742n0 interfaceC4742n0, long j3) {
        this.f59827a = aVar;
        this.f59829c = interfaceC4742n0;
        this.f59828b = j3;
    }

    /* JADX INFO: renamed from: d */
    private long m53149d(long j3) {
        long j4 = this.f59833h;
        return j4 != C16907C.TIME_UNSET ? j4 : j3;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public long mo46146a(long j3) {
        return ((InterfaceC5202vd) AbstractC5288xp.m53932a(this.f59831f)).mo46146a(j3);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public long mo46147a(long j3, C4512jj c4512jj) {
        return ((InterfaceC5202vd) AbstractC5288xp.m53932a(this.f59831f)).mo46147a(j3, c4512jj);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public long mo46148a(InterfaceC4391g8[] interfaceC4391g8Arr, boolean[] zArr, InterfaceC4252cj[] interfaceC4252cjArr, boolean[] zArr2, long j3) {
        long j4;
        long j5 = this.f59833h;
        if (j5 == C16907C.TIME_UNSET || j3 != this.f59828b) {
            j4 = j3;
        } else {
            this.f59833h = C16907C.TIME_UNSET;
            j4 = j5;
        }
        return ((InterfaceC5202vd) AbstractC5288xp.m53932a(this.f59831f)).mo46148a(interfaceC4391g8Arr, zArr, interfaceC4252cjArr, zArr2, j4);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public void mo46152a(long j3, boolean z2) {
        ((InterfaceC5202vd) AbstractC5288xp.m53932a(this.f59831f)).mo46152a(j3, z2);
    }

    /* JADX INFO: renamed from: a */
    public void m53150a(InterfaceC4174ae.a aVar) {
        long jM53149d = m53149d(this.f59828b);
        InterfaceC5202vd interfaceC5202vdMo46043a = ((InterfaceC4174ae) AbstractC4198b1.m46363a(this.f59830d)).mo46043a(aVar, this.f59829c, jM53149d);
        this.f59831f = interfaceC5202vdMo46043a;
        if (this.f59832g != null) {
            interfaceC5202vdMo46043a.mo46159a(this, jM53149d);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m53151a(InterfaceC4174ae interfaceC4174ae) {
        AbstractC4198b1.m46369b(this.f59830d == null);
        this.f59830d = interfaceC4174ae;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public void mo46159a(InterfaceC5202vd.a aVar, long j3) {
        this.f59832g = aVar;
        InterfaceC5202vd interfaceC5202vd = this.f59831f;
        if (interfaceC5202vd != null) {
            interfaceC5202vd.mo46159a(this, m53149d(this.f59828b));
        }
    }

    @Override // com.applovin.impl.InterfaceC5202vd.a
    /* JADX INFO: renamed from: a */
    public void mo47224a(InterfaceC5202vd interfaceC5202vd) {
        ((InterfaceC5202vd.a) AbstractC5288xp.m53932a(this.f59832g)).mo47224a((InterfaceC5202vd) this);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public boolean mo46160a() {
        InterfaceC5202vd interfaceC5202vd = this.f59831f;
        return interfaceC5202vd != null && interfaceC5202vd.mo46160a();
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: b */
    public C4840po mo46162b() {
        return ((InterfaceC5202vd) AbstractC5288xp.m53932a(this.f59831f)).mo46162b();
    }

    @Override // com.applovin.impl.InterfaceC4835pj.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo47222a(InterfaceC5202vd interfaceC5202vd) {
        ((InterfaceC5202vd.a) AbstractC5288xp.m53932a(this.f59832g)).mo47222a((InterfaceC4835pj) this);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: b */
    public boolean mo46163b(long j3) {
        InterfaceC5202vd interfaceC5202vd = this.f59831f;
        return interfaceC5202vd != null && interfaceC5202vd.mo46163b(j3);
    }

    /* JADX INFO: renamed from: c */
    public long m53153c() {
        return this.f59833h;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: c */
    public void mo46165c(long j3) {
        ((InterfaceC5202vd) AbstractC5288xp.m53932a(this.f59831f)).mo46165c(j3);
    }

    /* JADX INFO: renamed from: d */
    public long m53154d() {
        return this.f59828b;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: e */
    public long mo46168e() {
        return ((InterfaceC5202vd) AbstractC5288xp.m53932a(this.f59831f)).mo46168e();
    }

    /* JADX INFO: renamed from: e */
    public void m53155e(long j3) {
        this.f59833h = j3;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: f */
    public void mo46169f() {
        InterfaceC5202vd interfaceC5202vd = this.f59831f;
        if (interfaceC5202vd != null) {
            interfaceC5202vd.mo46169f();
            return;
        }
        InterfaceC4174ae interfaceC4174ae = this.f59830d;
        if (interfaceC4174ae != null) {
            interfaceC4174ae.mo46051b();
        }
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: g */
    public long mo46170g() {
        return ((InterfaceC5202vd) AbstractC5288xp.m53932a(this.f59831f)).mo46170g();
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: h */
    public long mo46171h() {
        return ((InterfaceC5202vd) AbstractC5288xp.m53932a(this.f59831f)).mo46171h();
    }

    /* JADX INFO: renamed from: i */
    public void m53156i() {
        if (this.f59831f != null) {
            ((InterfaceC4174ae) AbstractC4198b1.m46363a(this.f59830d)).mo46049a(this.f59831f);
        }
    }
}
