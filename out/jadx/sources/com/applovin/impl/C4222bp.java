package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.bp */
/* JADX INFO: loaded from: classes9.dex */
final class C4222bp {

    /* JADX INFO: renamed from: a */
    private final int f53459a;

    /* JADX INFO: renamed from: d */
    private boolean f53462d;

    /* JADX INFO: renamed from: e */
    private boolean f53463e;

    /* JADX INFO: renamed from: f */
    private boolean f53464f;

    /* JADX INFO: renamed from: b */
    private final C4444ho f53460b = new C4444ho(0);

    /* JADX INFO: renamed from: g */
    private long f53465g = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    private long f53466h = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: i */
    private long f53467i = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: c */
    private final C4177ah f53461c = new C4177ah();

    C4222bp(int i3) {
        this.f53459a = i3;
    }

    /* JADX INFO: renamed from: a */
    private int m46711a(InterfaceC4538k8 interfaceC4538k8) {
        this.f53461c.m46081a(AbstractC5288xp.f60492f);
        this.f53462d = true;
        interfaceC4538k8.mo45807b();
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private long m46712a(C4177ah c4177ah, int i3) {
        int iM46090e = c4177ah.m46090e();
        for (int iM46088d = c4177ah.m46088d(); iM46088d < iM46090e; iM46088d++) {
            if (c4177ah.m46087c()[iM46088d] == 71) {
                long jM47684a = AbstractC4334ep.m47684a(c4177ah, iM46088d, i3);
                if (jM47684a != C16907C.TIME_UNSET) {
                    return jM47684a;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: b */
    private int m46713b(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th, int i3) {
        int iMin = (int) Math.min(this.f53459a, interfaceC4538k8.mo45801a());
        long j3 = 0;
        if (interfaceC4538k8.mo45814f() != j3) {
            c5132th.f59257a = j3;
            return 1;
        }
        this.f53461c.m46089d(iMin);
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45811c(this.f53461c.m46087c(), 0, iMin);
        this.f53465g = m46712a(this.f53461c, i3);
        this.f53463e = true;
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private long m46714b(C4177ah c4177ah, int i3) {
        int iM46088d = c4177ah.m46088d();
        int iM46090e = c4177ah.m46090e();
        for (int i4 = iM46090e - 188; i4 >= iM46088d; i4--) {
            if (AbstractC4334ep.m47686a(c4177ah.m46087c(), iM46088d, iM46090e, i4)) {
                long jM47684a = AbstractC4334ep.m47684a(c4177ah, i4, i3);
                if (jM47684a != C16907C.TIME_UNSET) {
                    return jM47684a;
                }
            }
        }
        return C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: c */
    private int m46715c(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th, int i3) {
        long jMo45801a = interfaceC4538k8.mo45801a();
        int iMin = (int) Math.min(this.f53459a, jMo45801a);
        long j3 = jMo45801a - ((long) iMin);
        if (interfaceC4538k8.mo45814f() != j3) {
            c5132th.f59257a = j3;
            return 1;
        }
        this.f53461c.m46089d(iMin);
        interfaceC4538k8.mo45807b();
        interfaceC4538k8.mo45811c(this.f53461c.m46087c(), 0, iMin);
        this.f53466h = m46714b(this.f53461c, i3);
        this.f53464f = true;
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public int m46716a(InterfaceC4538k8 interfaceC4538k8, C5132th c5132th, int i3) {
        if (i3 <= 0) {
            return m46711a(interfaceC4538k8);
        }
        if (!this.f53464f) {
            return m46715c(interfaceC4538k8, c5132th, i3);
        }
        if (this.f53466h == C16907C.TIME_UNSET) {
            return m46711a(interfaceC4538k8);
        }
        if (!this.f53463e) {
            return m46713b(interfaceC4538k8, c5132th, i3);
        }
        long j3 = this.f53465g;
        if (j3 == C16907C.TIME_UNSET) {
            return m46711a(interfaceC4538k8);
        }
        long jM48597b = this.f53460b.m48597b(this.f53466h) - this.f53460b.m48597b(j3);
        this.f53467i = jM48597b;
        if (jM48597b < 0) {
            AbstractC4791oc.m50452d("TsDurationReader", "Invalid duration: " + this.f53467i + ". Using TIME_UNSET instead.");
            this.f53467i = C16907C.TIME_UNSET;
        }
        return m46711a(interfaceC4538k8);
    }

    /* JADX INFO: renamed from: a */
    public long m46717a() {
        return this.f53467i;
    }

    /* JADX INFO: renamed from: b */
    public C4444ho m46718b() {
        return this.f53460b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m46719c() {
        return this.f53462d;
    }
}
