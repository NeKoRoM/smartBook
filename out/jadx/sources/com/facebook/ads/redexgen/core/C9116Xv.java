package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xv */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9116Xv implements InterfaceC7865DB {
    public static String[] A02 = {"P6LxKoX3hqiFMmAIVR7OeJXIbWgxygGh", "pjME3bsyRopZ", "UEFZUDYTuEaf1GJh0Avn4lO8zugM0IPU", "QWMZsQufQnd6YIT4vE0", "2ZdVdRUPEYe784hkDnclgg", "W0NJjabFUAVEfXxfEuVWrnE41t6CnKuf", "UPQ2VibD02RiukY0QWB9ET1KfDzYUrsx", "MLswwOzvsn6Vmil0MDYnNWAJpg07qpL1"};
    public final C8144I3 A00 = new C8144I3(new byte[4]);
    public final /* synthetic */ C9114Xt A01;

    public C9116Xv(C9114Xt c9114Xt) {
        this.A01 = c9114Xt;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7865DB
    public final void A4n(C8145I4 c8145i4) {
        int tableId = c8145i4.A0E();
        if (tableId != 0) {
            return;
        }
        c8145i4.A0Z(7);
        int iA04 = c8145i4.A04();
        if (A02[5].charAt(15) == 'T') {
            throw new RuntimeException();
        }
        A02[5] = "xK6ZRV35PXGEsGGPsJooK7TgqadUik0x";
        int i3 = iA04 / 4;
        for (int i4 = 0; i4 < i3; i4++) {
            c8145i4.A0a(this.A00, 4);
            int i5 = this.A00.A04(16);
            this.A00.A08(3);
            if (i5 == 0) {
                this.A00.A08(13);
            } else {
                int iA05 = this.A00.A04(13);
                this.A01.A06.put(iA05, new C9119Xy(new C9115Xu(this.A01, iA05)));
                C9114Xt.A01(this.A01);
            }
        }
        int programCount = this.A01.A05;
        if (programCount != 2) {
            this.A01.A06.remove(0);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7865DB
    public final void A9F(C8157IG c8157ig, InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
    }
}
