package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.xb */
/* JADX INFO: loaded from: classes6.dex */
public final class C5274xb implements InterfaceC4501j8 {

    /* JADX INFO: renamed from: b */
    private InterfaceC4575l8 f60295b;

    /* JADX INFO: renamed from: c */
    private int f60296c;

    /* JADX INFO: renamed from: d */
    private int f60297d;

    /* JADX INFO: renamed from: e */
    private int f60298e;

    /* JADX INFO: renamed from: g */
    private C4720mf f60300g;

    /* JADX INFO: renamed from: h */
    private InterfaceC4538k8 f60301h;

    /* JADX INFO: renamed from: i */
    private C4293dl f60302i;

    /* JADX INFO: renamed from: j */
    private C4794of f60303j;

    /* JADX INFO: renamed from: a */
    private final C4177ah f60294a = new C4177ah(6);

    /* JADX INFO: renamed from: f */
    private long f60299f = -1;

    /* JADX INFO: renamed from: a */
    private static C4720mf m53770a(String str, long j3) {
        C4582lf c4582lfM48613a;
        if (j3 == -1 || (c4582lfM48613a = AbstractC4448hs.m48613a(str)) == null) {
            return null;
        }
        return c4582lfM48613a.m49542a(j3);
    }

    /* JADX INFO: renamed from: a */
    private void m53771a(C4175af.b... bVarArr) {
        ((InterfaceC4575l8) AbstractC4198b1.m46363a(this.f60295b)).mo46151a(1024, 4).mo46621a(new C4318e9.b().m47552b("image/jpeg").m47543a(new C4175af(bVarArr)).m47549a());
    }

    /* JADX INFO: renamed from: b */
    private void m53772b() {
        m53771a(new C4175af.b[0]);
        ((InterfaceC4575l8) AbstractC4198b1.m46363a(this.f60295b)).mo46164c();
        this.f60295b.mo46156a(new InterfaceC4476ij.b(C16907C.TIME_UNSET));
        this.f60296c = 6;
    }

    /* JADX INFO: renamed from: b */
    private void m53773b(InterfaceC4538k8 interfaceC4538k8) {
        this.f60294a.m46089d(2);
        interfaceC4538k8.mo45811c(this.f60294a.m46087c(), 0, 2);
        interfaceC4538k8.mo45810c(this.f60294a.m46074C() - 2);
    }

    /* JADX INFO: renamed from: c */
    private int m53774c(InterfaceC4538k8 interfaceC4538k8) {
        this.f60294a.m46089d(2);
        interfaceC4538k8.mo45811c(this.f60294a.m46087c(), 0, 2);
        return this.f60294a.m46074C();
    }

    /* JADX INFO: renamed from: c */
    private void m53775c() {
        m53771a((C4175af.b) AbstractC4198b1.m46363a(this.f60300g));
        this.f60296c = 5;
    }

    /* JADX INFO: renamed from: d */
    private void m53776d(InterfaceC4538k8 interfaceC4538k8) {
        this.f60294a.m46089d(2);
        interfaceC4538k8.mo45813d(this.f60294a.m46087c(), 0, 2);
        int iM46074C = this.f60294a.m46074C();
        this.f60297d = iM46074C;
        if (iM46074C == 65498) {
            if (this.f60299f != -1) {
                this.f60296c = 4;
                return;
            } else {
                m53772b();
                return;
            }
        }
        if ((iM46074C < 65488 || iM46074C > 65497) && iM46074C != 65281) {
            this.f60296c = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m53777e(InterfaceC4538k8 interfaceC4538k8) {
        String strM46108t;
        if (this.f60297d == 65505) {
            C4177ah c4177ah = new C4177ah(this.f60298e);
            interfaceC4538k8.mo45813d(c4177ah.m46087c(), 0, this.f60298e);
            if (this.f60300g == null && "http://ns.adobe.com/xap/1.0/".equals(c4177ah.m46108t()) && (strM46108t = c4177ah.m46108t()) != null) {
                C4720mf c4720mfM53770a = m53770a(strM46108t, interfaceC4538k8.mo45801a());
                this.f60300g = c4720mfM53770a;
                if (c4720mfM53770a != null) {
                    this.f60299f = c4720mfM53770a.f56782d;
                }
            }
        } else {
            interfaceC4538k8.mo45802a(this.f60298e);
        }
        this.f60296c = 0;
    }

    /* JADX INFO: renamed from: f */
    private void m53778f(InterfaceC4538k8 interfaceC4538k8) {
        this.f60294a.m46089d(2);
        interfaceC4538k8.mo45813d(this.f60294a.m46087c(), 0, 2);
        this.f60298e = this.f60294a.m46074C() - 2;
        this.f60296c = 2;
    }

    /* JADX INFO: renamed from: g */
    private void m53779g(InterfaceC4538k8 interfaceC4538k8) {
        if (!interfaceC4538k8.mo45809b(this.f60294a.m46087c(), 0, 1, true)) {
            m53772b();
            return;
        }
        interfaceC4538k8.mo45807b();
        if (this.f60303j == null) {
            this.f60303j = new C4794of();
        }
        C4293dl c4293dl = new C4293dl(interfaceC4538k8, this.f60299f);
        this.f60302i = c4293dl;
        if (!this.f60303j.mo47013a(c4293dl)) {
            m53772b();
        } else {
            this.f60303j.mo47012a(new C4330el(this.f60299f, (InterfaceC4575l8) AbstractC4198b1.m46363a(this.f60295b)));
            m53775c();
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public int mo47009a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th) {
        int i3 = this.f60296c;
        if (i3 == 0) {
            m53776d(interfaceC4538k8);
            return 0;
        }
        if (i3 == 1) {
            m53778f(interfaceC4538k8);
            return 0;
        }
        if (i3 == 2) {
            m53777e(interfaceC4538k8);
            return 0;
        }
        if (i3 == 4) {
            long jMo45814f = interfaceC4538k8.mo45814f();
            long j3 = this.f60299f;
            if (jMo45814f != j3) {
                c5132th.f59257a = j3;
                return 1;
            }
            m53779g(interfaceC4538k8);
            return 0;
        }
        if (i3 != 5) {
            if (i3 == 6) {
                return -1;
            }
            throw new IllegalStateException();
        }
        if (this.f60302i == null || interfaceC4538k8 != this.f60301h) {
            this.f60301h = interfaceC4538k8;
            this.f60302i = new C4293dl(interfaceC4538k8, this.f60299f);
        }
        int iMo47009a = ((C4794of) AbstractC4198b1.m46363a(this.f60303j)).mo47009a(this.f60302i, c5132th);
        if (iMo47009a == 1) {
            c5132th.f59257a += this.f60299f;
        }
        return iMo47009a;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47010a() {
        C4794of c4794of = this.f60303j;
        if (c4794of != null) {
            c4794of.mo47010a();
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47011a(long j3, long j4) {
        if (j3 == 0) {
            this.f60296c = 0;
            this.f60303j = null;
        } else if (this.f60296c == 5) {
            ((C4794of) AbstractC4198b1.m46363a(this.f60303j)).mo47011a(j3, j4);
        }
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public void mo47012a(InterfaceC4575l8 interfaceC4575l8) {
        this.f60295b = interfaceC4575l8;
    }

    @Override // com.applovin.impl.InterfaceC4501j8
    /* JADX INFO: renamed from: a */
    public boolean mo47013a(InterfaceC4538k8 interfaceC4538k8) {
        if (m53774c(interfaceC4538k8) != 65496) {
            return false;
        }
        int iM53774c = m53774c(interfaceC4538k8);
        this.f60297d = iM53774c;
        if (iM53774c == 65504) {
            m53773b(interfaceC4538k8);
            this.f60297d = m53774c(interfaceC4538k8);
        }
        if (this.f60297d != 65505) {
            return false;
        }
        interfaceC4538k8.mo45810c(2);
        this.f60294a.m46089d(6);
        interfaceC4538k8.mo45811c(this.f60294a.m46087c(), 0, 6);
        return this.f60294a.m46113y() == 1165519206 && this.f60294a.m46074C() == 0;
    }
}
