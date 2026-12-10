package com.facebook.ads.redexgen.core;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8827TC implements InterfaceC8677Ql {
    public final C9237Zs A00;
    public final InterfaceC8208J7 A01;
    public final C8674Qi A02;
    public final C8822T7 A03;
    public final String A06;
    public final AbstractC8793Sd A05 = new AbstractC8793Sd() { // from class: com.facebook.ads.redexgen.X.9W
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.core.AbstractC76068x
        /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C76349P c76349p) {
            this.A00.A00.A0E().AG3();
            this.A00.A06();
        }
    };
    public final AbstractC8799Sj A04 = new AbstractC8799Sj() { // from class: com.facebook.ads.redexgen.X.9V
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.core.AbstractC76068x
        /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C76369R c76369r) {
            this.A00.A00.A0E().AG1();
            this.A00.A06();
        }
    };

    public C8827TC(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, C8822T7 c8822t7, String str, C8804So c8804So, Map<String, String> extraParams) {
        this.A00 = c9237Zs;
        this.A01 = interfaceC8208J7;
        this.A06 = str;
        this.A03 = c8822t7;
        this.A02 = new C8674Qi(c8822t7, str, extraParams);
        if (C8187Im.A21(this.A00)) {
            this.A00.A0E().AFy();
            c8804So.A0l(this);
        } else {
            this.A00.A0E().AFz();
            this.A03.getEventBus().A03(this.A05, this.A04);
        }
    }

    public final void A05() {
        C8828TD c8828td = new C8828TD(this);
        if (this.A03.A0m()) {
            ExecutorC8379Lx.A00(c8828td);
        } else {
            this.A03.getStateHandler().post(c8828td);
        }
    }

    public final synchronized void A06() {
        this.A01.AAR(this.A06, this.A02.A05());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8677Ql
    public final void ACZ() {
        this.A00.A0E().AG2();
        A06();
    }
}
