package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.k3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C4533k3 implements InterfaceC5202vd, InterfaceC5202vd.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5202vd f55675a;

    /* JADX INFO: renamed from: b */
    private InterfaceC5202vd.a f55676b;

    /* JADX INFO: renamed from: c */
    private a[] f55677c = new a[0];

    /* JADX INFO: renamed from: d */
    private long f55678d;

    /* JADX INFO: renamed from: f */
    long f55679f;

    /* JADX INFO: renamed from: g */
    long f55680g;

    /* JADX INFO: renamed from: com.applovin.impl.k3$a */
    /* JADX INFO: loaded from: classes10.dex */
    private final class a implements InterfaceC4252cj {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4252cj f55681a;

        /* JADX INFO: renamed from: b */
        private boolean f55682b;

        public a(InterfaceC4252cj interfaceC4252cj) {
            this.f55681a = interfaceC4252cj;
        }

        @Override // com.applovin.impl.InterfaceC4252cj
        /* JADX INFO: renamed from: a */
        public int mo46188a(long j3) {
            if (C4533k3.this.m49213c()) {
                return -3;
            }
            return this.f55681a.mo46188a(j3);
        }

        @Override // com.applovin.impl.InterfaceC4252cj
        /* JADX INFO: renamed from: a */
        public int mo46189a(C4355f9 c4355f9, C4784o5 c4784o5, int i3) {
            if (C4533k3.this.m49213c()) {
                return -3;
            }
            if (this.f55682b) {
                c4784o5.m49370e(4);
                return -4;
            }
            int iMo46189a = this.f55681a.mo46189a(c4355f9, c4784o5, i3);
            if (iMo46189a == -5) {
                C4318e9 c4318e9 = (C4318e9) AbstractC4198b1.m46363a(c4355f9.f54389b);
                int i4 = c4318e9.f54130C;
                if (i4 != 0 || c4318e9.f54131D != 0) {
                    C4533k3 c4533k3 = C4533k3.this;
                    if (c4533k3.f55679f != 0) {
                        i4 = 0;
                    }
                    c4355f9.f54389b = c4318e9.m47506a().m47557e(i4).m47559f(c4533k3.f55680g == Long.MIN_VALUE ? c4318e9.f54131D : 0).m47549a();
                }
                return -5;
            }
            C4533k3 c4533k4 = C4533k3.this;
            long j3 = c4533k4.f55680g;
            if (j3 == Long.MIN_VALUE || ((iMo46189a != -4 || c4784o5.f57080f < j3) && !(iMo46189a == -3 && c4533k4.mo46168e() == Long.MIN_VALUE && !c4784o5.f57079d))) {
                return iMo46189a;
            }
            c4784o5.mo48190b();
            c4784o5.m49370e(4);
            this.f55682b = true;
            return -4;
        }

        @Override // com.applovin.impl.InterfaceC4252cj
        /* JADX INFO: renamed from: a */
        public void mo46190a() {
            this.f55681a.mo46190a();
        }

        /* JADX INFO: renamed from: b */
        public void m49214b() {
            this.f55682b = false;
        }

        @Override // com.applovin.impl.InterfaceC4252cj
        /* JADX INFO: renamed from: d */
        public boolean mo46191d() {
            return !C4533k3.this.m49213c() && this.f55681a.mo46191d();
        }
    }

    public C4533k3(InterfaceC5202vd interfaceC5202vd, boolean z2, long j3, long j4) {
        this.f55675a = interfaceC5202vd;
        this.f55678d = z2 ? j3 : C16907C.TIME_UNSET;
        this.f55679f = j3;
        this.f55680g = j4;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49209a(long j3, InterfaceC4391g8[] interfaceC4391g8Arr) {
        if (j3 != 0) {
            for (InterfaceC4391g8 interfaceC4391g8 : interfaceC4391g8Arr) {
                if (interfaceC4391g8 != null) {
                    C4318e9 c4318e9Mo47766g = interfaceC4391g8.mo47766g();
                    if (!AbstractC4435hf.m48534a(c4318e9Mo47766g.f54146m, c4318e9Mo47766g.f54143j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private C4512jj m49210b(long j3, C4512jj c4512jj) {
        long jM53964b = AbstractC5288xp.m53964b(c4512jj.f55544a, 0L, j3 - this.f55679f);
        long j4 = c4512jj.f55545b;
        long j5 = this.f55680g;
        long jM53964b2 = AbstractC5288xp.m53964b(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j3);
        return (jM53964b == c4512jj.f55544a && jM53964b2 == c4512jj.f55545b) ? c4512jj : new C4512jj(jM53964b, jM53964b2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public long mo46146a(long j3) {
        this.f55678d = C16907C.TIME_UNSET;
        boolean z2 = false;
        for (a aVar : this.f55677c) {
            if (aVar != null) {
                aVar.m49214b();
            }
        }
        long jMo46146a = this.f55675a.mo46146a(j3);
        if (jMo46146a == j3) {
            z2 = true;
        } else if (jMo46146a >= this.f55679f) {
            long j4 = this.f55680g;
            if (j4 == Long.MIN_VALUE || jMo46146a <= j4) {
                z2 = true;
            }
        }
        AbstractC4198b1.m46369b(z2);
        return jMo46146a;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public long mo46147a(long j3, C4512jj c4512jj) {
        long j4 = this.f55679f;
        if (j3 == j4) {
            return j4;
        }
        return this.f55675a.mo46147a(j3, m49210b(j3, c4512jj));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public long mo46148a(InterfaceC4391g8[] interfaceC4391g8Arr, boolean[] zArr, InterfaceC4252cj[] interfaceC4252cjArr, boolean[] zArr2, long j3) {
        long j4;
        boolean z2;
        this.f55677c = new a[interfaceC4252cjArr.length];
        InterfaceC4252cj[] interfaceC4252cjArr2 = new InterfaceC4252cj[interfaceC4252cjArr.length];
        int i3 = 0;
        while (true) {
            InterfaceC4252cj interfaceC4252cj = null;
            if (i3 >= interfaceC4252cjArr.length) {
                break;
            }
            a[] aVarArr = this.f55677c;
            a aVar = (a) interfaceC4252cjArr[i3];
            aVarArr[i3] = aVar;
            if (aVar != null) {
                interfaceC4252cj = aVar.f55681a;
            }
            interfaceC4252cjArr2[i3] = interfaceC4252cj;
            i3++;
        }
        long jMo46148a = this.f55675a.mo46148a(interfaceC4391g8Arr, zArr, interfaceC4252cjArr2, zArr2, j3);
        if (m49213c()) {
            long j5 = this.f55679f;
            if (j3 == j5 && m49209a(j5, interfaceC4391g8Arr)) {
                j4 = jMo46148a;
            } else {
                j4 = C16907C.TIME_UNSET;
            }
        } else {
            j4 = C16907C.TIME_UNSET;
        }
        this.f55678d = j4;
        if (jMo46148a != j3) {
            if (jMo46148a >= this.f55679f) {
                long j6 = this.f55680g;
                z2 = j6 == Long.MIN_VALUE || jMo46148a <= j6;
            }
        }
        AbstractC4198b1.m46369b(z2);
        for (int i4 = 0; i4 < interfaceC4252cjArr.length; i4++) {
            InterfaceC4252cj interfaceC4252cj2 = interfaceC4252cjArr2[i4];
            if (interfaceC4252cj2 == null) {
                this.f55677c[i4] = null;
            } else {
                a[] aVarArr2 = this.f55677c;
                a aVar2 = aVarArr2[i4];
                if (aVar2 == null || aVar2.f55681a != interfaceC4252cj2) {
                    aVarArr2[i4] = new a(interfaceC4252cj2);
                }
            }
            interfaceC4252cjArr[i4] = this.f55677c[i4];
        }
        return jMo46148a;
    }

    /* JADX INFO: renamed from: a */
    public void m49211a(long j3, long j4) {
        this.f55679f = j3;
        this.f55680g = j4;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public void mo46152a(long j3, boolean z2) {
        this.f55675a.mo46152a(j3, z2);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public void mo46159a(InterfaceC5202vd.a aVar, long j3) {
        this.f55676b = aVar;
        this.f55675a.mo46159a(this, j3);
    }

    @Override // com.applovin.impl.InterfaceC5202vd.a
    /* JADX INFO: renamed from: a */
    public void mo47224a(InterfaceC5202vd interfaceC5202vd) {
        ((InterfaceC5202vd.a) AbstractC4198b1.m46363a(this.f55676b)).mo47224a((InterfaceC5202vd) this);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: a */
    public boolean mo46160a() {
        return this.f55675a.mo46160a();
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: b */
    public C4840po mo46162b() {
        return this.f55675a.mo46162b();
    }

    @Override // com.applovin.impl.InterfaceC4835pj.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo47222a(InterfaceC5202vd interfaceC5202vd) {
        ((InterfaceC5202vd.a) AbstractC4198b1.m46363a(this.f55676b)).mo47222a((InterfaceC4835pj) this);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: b */
    public boolean mo46163b(long j3) {
        return this.f55675a.mo46163b(j3);
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: c */
    public void mo46165c(long j3) {
        this.f55675a.mo46165c(j3);
    }

    /* JADX INFO: renamed from: c */
    boolean m49213c() {
        return this.f55678d != C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: e */
    public long mo46168e() {
        long jMo46168e = this.f55675a.mo46168e();
        if (jMo46168e != Long.MIN_VALUE) {
            long j3 = this.f55680g;
            if (j3 == Long.MIN_VALUE || jMo46168e < j3) {
                return jMo46168e;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: f */
    public void mo46169f() {
        this.f55675a.mo46169f();
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: g */
    public long mo46170g() {
        long jMo46170g = this.f55675a.mo46170g();
        if (jMo46170g != Long.MIN_VALUE) {
            long j3 = this.f55680g;
            if (j3 == Long.MIN_VALUE || jMo46170g < j3) {
                return jMo46170g;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.applovin.impl.InterfaceC5202vd
    /* JADX INFO: renamed from: h */
    public long mo46171h() {
        if (m49213c()) {
            long j3 = this.f55678d;
            this.f55678d = C16907C.TIME_UNSET;
            long jMo46171h = mo46171h();
            return jMo46171h != C16907C.TIME_UNSET ? jMo46171h : j3;
        }
        long jMo46171h2 = this.f55675a.mo46171h();
        if (jMo46171h2 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        AbstractC4198b1.m46369b(jMo46171h2 >= this.f55679f);
        long j4 = this.f55680g;
        AbstractC4198b1.m46369b(j4 == Long.MIN_VALUE || jMo46171h2 <= j4);
        return jMo46171h2;
    }
}
