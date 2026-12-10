package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vy */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8998Vy extends AbstractRunnableC8294KY {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C8267K6 A01;
    public final /* synthetic */ C8270K9 A02;
    public final /* synthetic */ String A03;

    public C8998Vy(C8270K9 c8270k9, String str, long j3, C8267K6 c8267k6) {
        this.A02 = c8270k9;
        this.A03 = str;
        this.A00 = j3;
        this.A01 = c8267k6;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        this.A02.A0M(this.A03, this.A00, this.A01);
    }
}
