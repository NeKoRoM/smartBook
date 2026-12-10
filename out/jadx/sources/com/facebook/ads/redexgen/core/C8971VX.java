package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8971VX extends AbstractC73694t {
    public static String[] A01 = {"LeWmJ2AEMrGR8tgfwsG9m8UwM76zwmUz", "6Bm", "ck2sw", "Oj1Ntvfg6dck0NxJmQASjzaKZXVqT4Sf", "CtYf7ZmPdO", "plI1JnuA", "RZR4g54lk6KTwqItkRA6ECctcTUw", "cGd5igXf7vOVCpmuGQi5cRxrBgQCM2pW"};
    public final /* synthetic */ C73063r A00;

    public C8971VX(C73063r c73063r) {
        this.A00 = c73063r;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73694t
    public final void A0L(C7980FL c7980fl, int i3) {
        int iA23;
        InterfaceC8416MY interfaceC8416MY;
        super.A0L(c7980fl, i3);
        C9299at linearLayoutManager = this.A00.getLayoutManager();
        if (linearLayoutManager != null && (iA23 = linearLayoutManager.A23()) >= 0) {
            C73063r c73063r = this.A00;
            int scrollPosition = A01[3].charAt(13);
            if (scrollPosition == 48) {
                throw new RuntimeException();
            }
            A01[5] = "JmqJ93Os7fwoNBdh";
            if (c73063r.getAdapter() == null || iA23 >= this.A00.getAdapter().A0E() || (interfaceC8416MY = (InterfaceC8416MY) c7980fl.A1F(iA23)) == null) {
                return;
            }
            interfaceC8416MY.AGH();
        }
    }
}
