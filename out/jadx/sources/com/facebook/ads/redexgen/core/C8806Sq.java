package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8806Sq extends AbstractC72182P {
    public static String[] A01 = {"fiRjksZ3yw7JSRDAazoufq8a7uD", "u3tUM89z6uYb67j", "Rl4H2ZYrCN7pLsoJJLdD9Vt4SAEGdvGc", "YTFk6UVJyquy5QNre6ueBfUamEe5Wan1", "Riaj83RN3FeAw3G", "rlPGoQPH2BkYGNY9kEVT4Vh9", "Mujk32Gy5WXw0B7SIoNhbzQD40m", "Nhfc1bcVknD7BrIqv02M01IbahRuYbk"};
    public final /* synthetic */ C8804So A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8806Sq(C8804So c8804So, double d3, double d4, double d5, boolean z2) {
        super(d3, d4, d5, z2);
        this.A00 = c8804So;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC72182P
    public final void A00(boolean z2, boolean z3, C72202R c72202r) {
        if (z3 && !this.A00.A09) {
            this.A00.A09 = true;
            C8804So c8804So = this.A00;
            if (A01[2].charAt(10) != '7') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[0] = "Dz5rBlmEelgE9dCoXvE51EnAge1";
            strArr[6] = "re4Aq9I75kH1IpMJkrrN2CFPMbi";
            c8804So.A0Q(this.A00.A0J, this.A00.A0I(EnumC8678Qm.A03));
        }
    }
}
