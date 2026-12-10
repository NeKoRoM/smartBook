package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9p */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76609p {
    public static String[] A04 = {"Veg1gBO6k29QtyD4vZdw900GGcMPz1j3", "13KTUcHull", "8hjxog7yRoDua4", "R7n4O4sXNkY4yft8i0spMty7BWheUJ18", "Ot95eW1qnf", "ZQcoPrIpqtUFXXAsJx1eZkXQCUYQ0RgB", "PQ8QH5HZKoFZNGL2XjgPKRTpne8ZG2Yz", "dUB4BePGXnuxintcKmdVTZ4nithyZW2s"};
    public int A00;
    public int A01;
    public C7671A1 A02;
    public boolean A03;

    public C76609p() {
    }

    public final void A03(int i3) {
        this.A01 += i3;
    }

    public final void A04(int i3) {
        if (this.A03 && this.A00 != 4) {
            AbstractC8120Hf.A03(i3 == 4);
        } else {
            this.A03 = true;
            this.A00 = i3;
        }
    }

    public final void A05(C7671A1 c7671a1) {
        this.A02 = c7671a1;
        this.A01 = 0;
        this.A03 = false;
    }

    public final boolean A06(C7671A1 c7671a1) {
        if (c7671a1 == this.A02) {
            int i3 = this.A01;
            if (A04[0].charAt(14) != 'D') {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[3] = "MoxGygSa7eAdiXsYbQTOC3oc872WMu3f";
            strArr[6] = "Prfy8pxVh5d23hEhLMx1SeaxRMez5PUO";
            if (i3 <= 0 && !this.A03) {
                return false;
            }
        }
        return true;
    }
}
