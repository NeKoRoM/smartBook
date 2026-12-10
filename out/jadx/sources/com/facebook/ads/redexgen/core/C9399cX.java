package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9399cX extends AbstractC71230s {
    public static String[] A03 = {"bMkIe4HHzeEAIK", "wvvk6JXeoGYrQUt6QbLdYhjQYYfi53dR", "vUaO3wypQXV6NlpG4vA9ecCDTWnzdNvx", "btTnQ58GcbMs0xrA6ag", "uPcaf", "63yRelZMLNO9Px2VKweOh9y3", "uSQS7xV", "6B8EZAVNEh4nIf7eFA6RS1UfCbAYEEi0"};
    public final /* synthetic */ InterfaceC71280x A00;
    public final /* synthetic */ C8039GK A01;
    public final /* synthetic */ C7941Ei A02;

    public C9399cX(C8039GK c8039gk, C7941Ei c7941Ei, InterfaceC71280x interfaceC71280x) {
        this.A01 = c8039gk;
        this.A02 = c7941Ei;
        this.A00 = interfaceC71280x;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71230s
    public final void A00() {
        this.A02.A0E().A47(this.A00 != null);
        if (this.A00 != null) {
            InterfaceC71280x interfaceC71280x = this.A00;
            String[] strArr = A03;
            if (strArr[7].charAt(12) == strArr[2].charAt(12)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[7] = "cKnhjiPIAYzu4sHLc7xY44MJ7ERYjZpV";
            strArr2[2] = "VDOCXXkozOxHXBfHSThQ3rlqz7gvm39S";
            interfaceC71280x.ABP(this.A01);
        }
    }
}
