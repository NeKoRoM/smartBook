package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.rf */
/* JADX INFO: loaded from: classes11.dex */
public final class C4911rf implements InterfaceC4823p7 {

    /* JADX INFO: renamed from: a */
    private final C4177ah f57783a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5093sf.a f57784b;

    /* JADX INFO: renamed from: c */
    private final String f57785c;

    /* JADX INFO: renamed from: d */
    private InterfaceC4883qo f57786d;

    /* JADX INFO: renamed from: e */
    private String f57787e;

    /* JADX INFO: renamed from: f */
    private int f57788f;

    /* JADX INFO: renamed from: g */
    private int f57789g;

    /* JADX INFO: renamed from: h */
    private boolean f57790h;

    /* JADX INFO: renamed from: i */
    private boolean f57791i;

    /* JADX INFO: renamed from: j */
    private long f57792j;

    /* JADX INFO: renamed from: k */
    private int f57793k;

    /* JADX INFO: renamed from: l */
    private long f57794l;

    public C4911rf() {
        this(null);
    }

    public C4911rf(String str) {
        this.f57788f = 0;
        C4177ah c4177ah = new C4177ah(4);
        this.f57783a = c4177ah;
        c4177ah.m46087c()[0] = -1;
        this.f57784b = new AbstractC5093sf.a();
        this.f57794l = C16907C.TIME_UNSET;
        this.f57785c = str;
    }

    /* JADX INFO: renamed from: b */
    private void m51222b(C4177ah c4177ah) {
        byte[] bArrM46087c = c4177ah.m46087c();
        int iM46090e = c4177ah.m46090e();
        for (int iM46088d = c4177ah.m46088d(); iM46088d < iM46090e; iM46088d++) {
            byte b3 = bArrM46087c[iM46088d];
            boolean z2 = (b3 & 255) == 255;
            boolean z3 = this.f57791i && (b3 & 224) == 224;
            this.f57791i = z2;
            if (z3) {
                c4177ah.m46093f(iM46088d + 1);
                this.f57791i = false;
                this.f57783a.m46087c()[1] = bArrM46087c[iM46088d];
                this.f57789g = 2;
                this.f57788f = 1;
                return;
            }
        }
        c4177ah.m46093f(iM46090e);
    }

    /* JADX INFO: renamed from: c */
    private void m51223c(C4177ah c4177ah) {
        int iMin = Math.min(c4177ah.m46076a(), this.f57793k - this.f57789g);
        this.f57786d.mo46618a(c4177ah, iMin);
        int i3 = this.f57789g + iMin;
        this.f57789g = i3;
        int i4 = this.f57793k;
        if (i3 < i4) {
            return;
        }
        long j3 = this.f57794l;
        if (j3 != C16907C.TIME_UNSET) {
            this.f57786d.mo46617a(j3, 1, i4, 0, null);
            this.f57794l += this.f57792j;
        }
        this.f57789g = 0;
        this.f57788f = 0;
    }

    /* JADX INFO: renamed from: d */
    private void m51224d(C4177ah c4177ah) {
        int iMin = Math.min(c4177ah.m46076a(), 4 - this.f57789g);
        c4177ah.m46083a(this.f57783a.m46087c(), this.f57789g, iMin);
        int i3 = this.f57789g + iMin;
        this.f57789g = i3;
        if (i3 < 4) {
            return;
        }
        this.f57783a.m46093f(0);
        if (!this.f57784b.m52511a(this.f57783a.m46098j())) {
            this.f57789g = 0;
            this.f57788f = 1;
            return;
        }
        AbstractC5093sf.a aVar = this.f57784b;
        this.f57793k = aVar.f58704c;
        if (!this.f57790h) {
            this.f57792j = (((long) aVar.f58708g) * 1000000) / ((long) aVar.f58705d);
            this.f57786d.mo46621a(new C4318e9.b().m47554c(this.f57787e).m47560f(this.f57784b.f58703b).m47563i(4096).m47553c(this.f57784b.f58706e).m47568n(this.f57784b.f58705d).m47558e(this.f57785c).m47549a());
            this.f57790h = true;
        }
        this.f57783a.m46093f(0);
        this.f57786d.mo46618a(this.f57783a, 4);
        this.f57788f = 2;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45850a() {
        this.f57788f = 0;
        this.f57789g = 0;
        this.f57791i = false;
        this.f57794l = C16907C.TIME_UNSET;
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45851a(long j3, int i3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f57794l = j3;
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45852a(C4177ah c4177ah) {
        AbstractC4198b1.m46368b(this.f57786d);
        while (c4177ah.m46076a() > 0) {
            int i3 = this.f57788f;
            if (i3 == 0) {
                m51222b(c4177ah);
            } else if (i3 == 1) {
                m51224d(c4177ah);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException();
                }
                m51223c(c4177ah);
            }
        }
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: a */
    public void mo45853a(InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        dVar.m47383a();
        this.f57787e = dVar.m47384b();
        this.f57786d = interfaceC4575l8.mo46151a(dVar.m47385c(), 1);
    }

    @Override // com.applovin.impl.InterfaceC4823p7
    /* JADX INFO: renamed from: b */
    public void mo45854b() {
    }
}
