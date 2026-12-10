package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.dh */
/* JADX INFO: loaded from: classes6.dex */
public final class C4289dh implements InterfaceC4402gj {

    /* JADX INFO: renamed from: a */
    private C4318e9 f53988a;

    /* JADX INFO: renamed from: b */
    private C4444ho f53989b;

    /* JADX INFO: renamed from: c */
    private InterfaceC4883qo f53990c;

    public C4289dh(String str) {
        this.f53988a = new C4318e9.b().m47560f(str).m47549a();
    }

    /* JADX INFO: renamed from: a */
    private void m47342a() {
        AbstractC4198b1.m46368b(this.f53989b);
        AbstractC5288xp.m53932a(this.f53990c);
    }

    @Override // com.applovin.impl.InterfaceC4402gj
    /* JADX INFO: renamed from: a */
    public void mo47014a(C4177ah c4177ah) {
        m47342a();
        long jM48596b = this.f53989b.m48596b();
        long jM48598c = this.f53989b.m48598c();
        if (jM48596b == C16907C.TIME_UNSET || jM48598c == C16907C.TIME_UNSET) {
            return;
        }
        C4318e9 c4318e9 = this.f53988a;
        if (jM48598c != c4318e9.f54150q) {
            C4318e9 c4318e9M47549a = c4318e9.m47506a().m47542a(jM48598c).m47549a();
            this.f53988a = c4318e9M47549a;
            this.f53990c.mo46621a(c4318e9M47549a);
        }
        int iM46076a = c4177ah.m46076a();
        this.f53990c.mo46618a(c4177ah, iM46076a);
        this.f53990c.mo46617a(jM48596b, 1, iM46076a, 0, null);
    }

    @Override // com.applovin.impl.InterfaceC4402gj
    /* JADX INFO: renamed from: a */
    public void mo47015a(C4444ho c4444ho, InterfaceC4575l8 interfaceC4575l8, InterfaceC4297dp.d dVar) {
        this.f53989b = c4444ho;
        dVar.m47383a();
        InterfaceC4883qo interfaceC4883qoMo46151a = interfaceC4575l8.mo46151a(dVar.m47385c(), 5);
        this.f53990c = interfaceC4883qoMo46151a;
        interfaceC4883qoMo46151a.mo46621a(this.f53988a);
    }
}
