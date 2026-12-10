package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gp */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8068Gp {
    public final int A00;
    public final C8065Gm A01;
    public final Object A02;
    public final C7686AG[] A03;

    public C8068Gp(C7686AG[] c7686agArr, InterfaceC8064Gl[] interfaceC8064GlArr, Object obj) {
        this.A03 = c7686agArr;
        this.A01 = new C8065Gm(interfaceC8064GlArr);
        this.A02 = obj;
        this.A00 = c7686agArr.length;
    }

    public final boolean A00(int i3) {
        return this.A03[i3] != null;
    }

    public final boolean A01(C8068Gp c8068Gp) {
        if (c8068Gp == null || c8068Gp.A01.A01 != this.A01.A01) {
            return false;
        }
        for (int i3 = 0; i3 < this.A01.A01; i3++) {
            if (!A02(c8068Gp, i3)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A02(C8068Gp c8068Gp, int i3) {
        return c8068Gp != null && AbstractC8161IK.A0g(this.A03[i3], c8068Gp.A03[i3]) && AbstractC8161IK.A0g(this.A01.A00(i3), c8068Gp.A01.A00(i3));
    }
}
