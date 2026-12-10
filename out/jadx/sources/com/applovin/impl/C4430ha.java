package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;

/* JADX INFO: renamed from: com.applovin.impl.ha */
/* JADX INFO: loaded from: classes11.dex */
public final class C4430ha implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: a */
    private final C4761nj f54897a;

    /* JADX INFO: renamed from: b */
    private String f54898b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4883qo f54899c;

    /* JADX INFO: renamed from: d */
    private a f54900d;

    /* JADX INFO: renamed from: e */
    private boolean f54901e;

    /* JADX INFO: renamed from: l */
    private long f54908l;

    /* JADX INFO: renamed from: f */
    private final boolean[] f54902f = new boolean[3];

    /* JADX INFO: renamed from: g */
    private final C5278xf f54903g = new C5278xf(32, 128);

    /* JADX INFO: renamed from: h */
    private final C5278xf f54904h = new C5278xf(33, 128);

    /* JADX INFO: renamed from: i */
    private final C5278xf f54905i = new C5278xf(34, 128);

    /* JADX INFO: renamed from: j */
    private final C5278xf f54906j = new C5278xf(39, 128);

    /* JADX INFO: renamed from: k */
    private final C5278xf f54907k = new C5278xf(40, 128);

    /* JADX INFO: renamed from: m */
    private long f54909m = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: n */
    private final C4177ah f54910n = new C4177ah();

    /* JADX INFO: renamed from: com.applovin.impl.ha$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC4883qo f54911a;

        /* JADX INFO: renamed from: b */
        private long f54912b;

        /* JADX INFO: renamed from: c */
        private boolean f54913c;

        /* JADX INFO: renamed from: d */
        private int f54914d;

        /* JADX INFO: renamed from: e */
        private long f54915e;

        /* JADX INFO: renamed from: f */
        private boolean f54916f;

        /* JADX INFO: renamed from: g */
        private boolean f54917g;

        /* JADX INFO: renamed from: h */
        private boolean f54918h;

        /* JADX INFO: renamed from: i */
        private boolean f54919i;

        /* JADX INFO: renamed from: j */
        private boolean f54920j;

        /* JADX INFO: renamed from: k */
        private long f54921k;

        /* JADX INFO: renamed from: l */
        private long f54922l;

        /* JADX INFO: renamed from: m */
        private boolean f54923m;

        public a(InterfaceC4883qo interfaceC4883qo) {
            this.f54911a = interfaceC4883qo;
        }

        /* JADX INFO: renamed from: a */
        private static boolean m48458a(int i3) {
            return (32 <= i3 && i3 <= 35) || i3 == 39;
        }

        /* JADX INFO: renamed from: b */
        private static boolean m48459b(int i3) {
            return i3 < 32 || i3 == 40;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: c */
        private void m48460c(int i3) {
            long j3 = this.f54922l;
            if (j3 == C16907C.TIME_UNSET) {
                return;
            }
            boolean z2 = this.f54923m;
            this.f54911a.mo46617a(j3, z2 ? 1 : 0, (int) (this.f54912b - this.f54921k), i3, null);
        }

        /* JADX INFO: renamed from: a */
        public void m48461a() {
            this.f54916f = false;
            this.f54917g = false;
            this.f54918h = false;
            this.f54919i = false;
            this.f54920j = false;
        }

        /* JADX INFO: renamed from: a */
        public void m48462a(long j3, int i3, int i4, long j4, boolean z2) {
            this.f54917g = false;
            this.f54918h = false;
            this.f54915e = j4;
            this.f54914d = 0;
            this.f54912b = j3;
            if (!m48459b(i4)) {
                if (this.f54919i && !this.f54920j) {
                    if (z2) {
                        m48460c(i3);
                    }
                    this.f54919i = false;
                }
                if (m48458a(i4)) {
                    this.f54918h = !this.f54920j;
                    this.f54920j = true;
                }
            }
            boolean z3 = i4 >= 16 && i4 <= 21;
            this.f54913c = z3;
            this.f54916f = z3 || i4 <= 9;
        }

        /* JADX INFO: renamed from: a */
        public void m48463a(long j3, int i3, boolean z2) {
            if (this.f54920j && this.f54917g) {
                this.f54923m = this.f54913c;
                this.f54920j = false;
            } else if (this.f54918h || this.f54917g) {
                if (z2 && this.f54919i) {
                    m48460c(i3 + ((int) (j3 - this.f54912b)));
                }
                this.f54921k = this.f54912b;
                this.f54922l = this.f54915e;
                this.f54923m = this.f54913c;
                this.f54919i = true;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48464a(byte[] bArr, int i3, int i4) {
            if (this.f54916f) {
                int i5 = this.f54914d;
                int i6 = (i3 + 2) - i5;
                if (i6 >= i4) {
                    this.f54914d = i5 + (i4 - i3);
                } else {
                    this.f54917g = (bArr[i6] & 128) != 0;
                    this.f54916f = false;
                }
            }
        }
    }

    public C4430ha(C4761nj c4761nj) {
        this.f54897a = c4761nj;
    }

    /* JADX INFO: renamed from: a */
    private static C4318e9 m48451a(String str, C5278xf c5278xf, C5278xf c5278xf2, C5278xf c5278xf3) {
        int i3 = c5278xf.f60435e;
        byte[] bArr = new byte[c5278xf2.f60435e + i3 + c5278xf3.f60435e];
        System.arraycopy(c5278xf.f60434d, 0, bArr, 0, i3);
        System.arraycopy(c5278xf2.f60434d, 0, bArr, c5278xf.f60435e, c5278xf2.f60435e);
        System.arraycopy(c5278xf3.f60434d, 0, bArr, c5278xf.f60435e + c5278xf2.f60435e, c5278xf3.f60435e);
        C4214bh c4214bh = new C4214bh(c5278xf2.f60434d, 0, c5278xf2.f60435e);
        c4214bh.m46585d(44);
        int iM46582b = c4214bh.m46582b(3);
        c4214bh.m46588g();
        c4214bh.m46585d(88);
        c4214bh.m46585d(8);
        int i4 = 0;
        for (int i5 = 0; i5 < iM46582b; i5++) {
            if (c4214bh.m46584c()) {
                i4 += 89;
            }
            if (c4214bh.m46584c()) {
                i4 += 8;
            }
        }
        c4214bh.m46585d(i4);
        if (iM46582b > 0) {
            c4214bh.m46585d((8 - iM46582b) * 2);
        }
        c4214bh.m46587f();
        int iM46587f = c4214bh.m46587f();
        if (iM46587f == 3) {
            c4214bh.m46588g();
        }
        int iM46587f2 = c4214bh.m46587f();
        int iM46587f3 = c4214bh.m46587f();
        if (c4214bh.m46584c()) {
            int iM46587f4 = c4214bh.m46587f();
            int iM46587f5 = c4214bh.m46587f();
            int iM46587f6 = c4214bh.m46587f();
            int iM46587f7 = c4214bh.m46587f();
            iM46587f2 -= ((iM46587f == 1 || iM46587f == 2) ? 2 : 1) * (iM46587f4 + iM46587f5);
            iM46587f3 -= (iM46587f == 1 ? 2 : 1) * (iM46587f6 + iM46587f7);
        }
        c4214bh.m46587f();
        c4214bh.m46587f();
        int iM46587f8 = c4214bh.m46587f();
        for (int i6 = c4214bh.m46584c() ? 0 : iM46582b; i6 <= iM46582b; i6++) {
            c4214bh.m46587f();
            c4214bh.m46587f();
            c4214bh.m46587f();
        }
        c4214bh.m46587f();
        c4214bh.m46587f();
        c4214bh.m46587f();
        c4214bh.m46587f();
        c4214bh.m46587f();
        c4214bh.m46587f();
        if (c4214bh.m46584c() && c4214bh.m46584c()) {
            m48453a(c4214bh);
        }
        c4214bh.m46585d(2);
        if (c4214bh.m46584c()) {
            c4214bh.m46585d(8);
            c4214bh.m46587f();
            c4214bh.m46587f();
            c4214bh.m46588g();
        }
        m48456b(c4214bh);
        if (c4214bh.m46584c()) {
            for (int i7 = 0; i7 < c4214bh.m46587f(); i7++) {
                c4214bh.m46585d(iM46587f8 + 5);
            }
        }
        c4214bh.m46585d(2);
        float f3 = 1.0f;
        if (c4214bh.m46584c()) {
            if (c4214bh.m46584c()) {
                int iM46582b2 = c4214bh.m46582b(8);
                if (iM46582b2 == 255) {
                    int iM46582b3 = c4214bh.m46582b(16);
                    int iM46582b4 = c4214bh.m46582b(16);
                    if (iM46582b3 != 0 && iM46582b4 != 0) {
                        f3 = iM46582b3 / iM46582b4;
                    }
                } else {
                    float[] fArr = AbstractC5315yf.f60658b;
                    if (iM46582b2 < fArr.length) {
                        f3 = fArr[iM46582b2];
                    } else {
                        AbstractC4791oc.m50452d("H265Reader", "Unexpected aspect_ratio_idc value: " + iM46582b2);
                    }
                }
            }
            if (c4214bh.m46584c()) {
                c4214bh.m46588g();
            }
            if (c4214bh.m46584c()) {
                c4214bh.m46585d(4);
                if (c4214bh.m46584c()) {
                    c4214bh.m46585d(24);
                }
            }
            if (c4214bh.m46584c()) {
                c4214bh.m46587f();
                c4214bh.m46587f();
            }
            c4214bh.m46588g();
            if (c4214bh.m46584c()) {
                iM46587f3 *= 2;
            }
        }
        c4214bh.m46580a(c5278xf2.f60434d, 0, c5278xf2.f60435e);
        c4214bh.m46585d(24);
        return new C4318e9.b().m47554c(str).m47560f("video/hevc").m47546a(AbstractC4782o3.m50359a(c4214bh)).m47571q(iM46587f2).m47561g(iM46587f3).m47550b(f3).m47547a(Collections.singletonList(bArr)).m47549a();
    }

    /* JADX INFO: renamed from: a */
    private void m48452a(long j3, int i3, int i4, long j4) {
        this.f54900d.m48463a(j3, i3, this.f54901e);
        if (!this.f54901e) {
            this.f54903g.m53845a(i4);
            this.f54904h.m53845a(i4);
            this.f54905i.m53845a(i4);
            if (this.f54903g.m53844a() && this.f54904h.m53844a() && this.f54905i.m53844a()) {
                this.f54899c.mo46621a(m48451a(this.f54898b, this.f54903g, this.f54904h, this.f54905i));
                this.f54901e = true;
            }
        }
        if (this.f54906j.m53845a(i4)) {
            C5278xf c5278xf = this.f54906j;
            this.f54910n.m46082a(this.f54906j.f60434d, AbstractC5315yf.m54164c(c5278xf.f60434d, c5278xf.f60435e));
            this.f54910n.m46095g(5);
            this.f54897a.m50284a(j4, this.f54910n);
        }
        if (this.f54907k.m53845a(i4)) {
            C5278xf c5278xf2 = this.f54907k;
            this.f54910n.m46082a(this.f54907k.f60434d, AbstractC5315yf.m54164c(c5278xf2.f60434d, c5278xf2.f60435e));
            this.f54910n.m46095g(5);
            this.f54897a.m50284a(j4, this.f54910n);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48453a(C4214bh c4214bh) {
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = 0;
            while (i4 < 6) {
                int i5 = 1;
                if (c4214bh.m46584c()) {
                    int iMin = Math.min(64, 1 << ((i3 << 1) + 4));
                    if (i3 > 1) {
                        c4214bh.m46586e();
                    }
                    for (int i6 = 0; i6 < iMin; i6++) {
                        c4214bh.m46586e();
                    }
                } else {
                    c4214bh.m46587f();
                }
                if (i3 == 3) {
                    i5 = 3;
                }
                i4 += i5;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48454a(byte[] bArr, int i3, int i4) {
        this.f54900d.m48464a(bArr, i3, i4);
        if (!this.f54901e) {
            this.f54903g.m53843a(bArr, i3, i4);
            this.f54904h.m53843a(bArr, i3, i4);
            this.f54905i.m53843a(bArr, i3, i4);
        }
        this.f54906j.m53843a(bArr, i3, i4);
        this.f54907k.m53843a(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    private void m48455b(long j3, int i3, int i4, long j4) {
        this.f54900d.m48462a(j3, i3, i4, j4, this.f54901e);
        if (!this.f54901e) {
            this.f54903g.m53847b(i4);
            this.f54904h.m53847b(i4);
            this.f54905i.m53847b(i4);
        }
        this.f54906j.m53847b(i4);
        this.f54907k.m53847b(i4);
    }

    /* JADX INFO: renamed from: b */
    private static void m48456b(C4214bh c4214bh) {
        int iM46587f = c4214bh.m46587f();
        boolean zM46584c = false;
        int i3 = 0;
        for (int i4 = 0; i4 < iM46587f; i4++) {
            if (i4 != 0) {
                zM46584c = c4214bh.m46584c();
            }
            if (zM46584c) {
                c4214bh.m46588g();
                c4214bh.m46587f();
                for (int i5 = 0; i5 <= i3; i5++) {
                    if (c4214bh.m46584c()) {
                        c4214bh.m46588g();
                    }
                }
            } else {
                int iM46587f2 = c4214bh.m46587f();
                int iM46587f3 = c4214bh.m46587f();
                int i6 = iM46587f2 + iM46587f3;
                for (int i7 = 0; i7 < iM46587f2; i7++) {
                    c4214bh.m46587f();
                    c4214bh.m46588g();
                }
                for (int i8 = 0; i8 < iM46587f3; i8++) {
                    c4214bh.m46587f();
                    c4214bh.m46588g();
                }
                i3 = i6;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m48457c() {
        AbstractC4198b1.m46368b(this.f54899c);
        AbstractC5288xp.m53932a(this.f54900d);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f54908l = 0L;
        this.f54909m = C16907C.TIME_UNSET;
        AbstractC5315yf.m54160a(this.f54902f);
        this.f54903g.m53846b();
        this.f54904h.m53846b();
        this.f54905i.m53846b();
        this.f54906j.m53846b();
        this.f54907k.m53846b();
        a aVar = this.f54900d;
        if (aVar != null) {
            aVar.m48461a();
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f54909m = j3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        m48457c();
        while (c4177ah.m46076a() > 0) {
            int iM46088d = c4177ah.m46088d();
            int iM46090e = c4177ah.m46090e();
            byte[] bArrM46087c = c4177ah.m46087c();
            this.f54908l += (long) c4177ah.m46076a();
            this.f54899c.mo46618a(c4177ah, c4177ah.m46076a());
            while (iM46088d < iM46090e) {
                int iM54157a = AbstractC5315yf.m54157a(bArrM46087c, iM46088d, iM46090e, this.f54902f);
                if (iM54157a == iM46090e) {
                    m48454a(bArrM46087c, iM46088d, iM46090e);
                    return;
                }
                int iM54155a = AbstractC5315yf.m54155a(bArrM46087c, iM54157a);
                int i3 = iM54157a - iM46088d;
                if (i3 > 0) {
                    m48454a(bArrM46087c, iM46088d, iM54157a);
                }
                int i4 = iM46090e - iM54157a;
                long j3 = this.f54908l - ((long) i4);
                m48452a(j3, i4, i3 < 0 ? -i3 : 0, this.f54909m);
                m48455b(j3, i4, iM54155a, this.f54909m);
                iM46088d = iM54157a + 3;
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f54898b = dVar.m47384b();
        InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(dVar.m47385c(), 2);
        this.f54899c = interfaceC4883qoMo46151a;
        this.f54900d = new a(interfaceC4883qoMo46151a);
        this.f54897a.m50285a(interfaceC4575l8, dVar);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }
}
