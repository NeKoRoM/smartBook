package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.yq */
/* JADX INFO: loaded from: classes6.dex */
final class C5326yq extends AbstractC5284xl {

    /* JADX INFO: renamed from: b */
    private final C4177ah f60717b;

    /* JADX INFO: renamed from: c */
    private final C4177ah f60718c;

    /* JADX INFO: renamed from: d */
    private int f60719d;

    /* JADX INFO: renamed from: e */
    private boolean f60720e;

    /* JADX INFO: renamed from: f */
    private boolean f60721f;

    /* JADX INFO: renamed from: g */
    private int f60722g;

    public C5326yq(InterfaceC4883qo interfaceC4883qo) {
        super(interfaceC4883qo);
        this.f60717b = new C4177ah(AbstractC5315yf.f60657a);
        this.f60718c = new C4177ah(4);
    }

    @Override // com.applovin.impl.AbstractC5284xl
    /* JADX INFO: renamed from: a */
    protected boolean mo47652a(C4177ah c4177ah) throws AbstractC5284xl.a {
        int iM46111w = c4177ah.m46111w();
        int i3 = (iM46111w >> 4) & 15;
        int i4 = iM46111w & 15;
        if (i4 == 7) {
            this.f60722g = i3;
            return i3 != 5;
        }
        throw new AbstractC5284xl.a("Video format not supported: " + i4);
    }

    @Override // com.applovin.impl.AbstractC5284xl
    /* JADX INFO: renamed from: b */
    protected boolean mo47653b(C4177ah c4177ah, long j3) throws C4250ch {
        int iM46111w = c4177ah.m46111w();
        long jM46099k = j3 + (((long) c4177ah.m46099k()) * 1000);
        if (iM46111w == 0 && !this.f60720e) {
            C4177ah c4177ah2 = new C4177ah(new byte[c4177ah.m46076a()]);
            c4177ah.m46083a(c4177ah2.m46087c(), 0, c4177ah.m46076a());
            C5227w1 c5227w1M53297b = C5227w1.m53297b(c4177ah2);
            this.f60719d = c5227w1M53297b.f59937b;
            this.f60462a.mo46621a(new C4318e9.b().m47560f("video/avc").m47546a(c5227w1M53297b.f59941f).m47571q(c5227w1M53297b.f59938c).m47561g(c5227w1M53297b.f59939d).m47550b(c5227w1M53297b.f59940e).m47547a(c5227w1M53297b.f59936a).m47549a());
            this.f60720e = true;
            return false;
        }
        if (iM46111w != 1 || !this.f60720e) {
            return false;
        }
        int i3 = this.f60722g == 1 ? 1 : 0;
        if (!this.f60721f && i3 == 0) {
            return false;
        }
        byte[] bArrM46087c = this.f60718c.m46087c();
        bArrM46087c[0] = 0;
        bArrM46087c[1] = 0;
        bArrM46087c[2] = 0;
        int i4 = 4 - this.f60719d;
        int i5 = 0;
        while (c4177ah.m46076a() > 0) {
            c4177ah.m46083a(this.f60718c.m46087c(), i4, this.f60719d);
            this.f60718c.m46093f(0);
            int iM46072A = this.f60718c.m46072A();
            this.f60717b.m46093f(0);
            this.f60462a.mo46618a(this.f60717b, 4);
            this.f60462a.mo46618a(c4177ah, iM46072A);
            i5 = i5 + 4 + iM46072A;
        }
        this.f60462a.mo46617a(jM46099k, i3, i5, 0, null);
        this.f60721f = true;
        return true;
    }
}
