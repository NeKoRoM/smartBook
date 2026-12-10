package com.facebook.ads.redexgen.core;

import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.NE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8458NE extends FrameLayout {
    public static String[] A0C = {"5RNIIKEidNz4CxH4JgV5654XoKm2WCRJ", "1p9zA", "TyFhTVOKfwCiarLUW0", "qGg1KSsP6zNQFhXHIMmjZGXDOHal5qmq", "ysvkaelauuCqE6L7ICudiIGq1Ejo0wOd", "BlsqFJOSCgQfST", "dpiEaUs9Aor9er1WGZ", "tfv9H94"};
    public int A00;
    public EnumC72232U A01;
    public C72242V A02;
    public C72252W A03;
    public final C72212S A04;
    public final C9237Zs A05;
    public final InterfaceC8208J7 A06;
    public final InterfaceC8409MR A07;
    public final InterfaceC8410MS A08;
    public final String A09;
    public final C71661Z A0A;
    public final InterfaceC8460NG A0B;

    public abstract void A0L();

    public abstract void A0M();

    public abstract void A0N(C72252W c72252w, EnumC72232U enumC72232U);

    public abstract void A0O(C72252W c72252w, EnumC72232U enumC72232U);

    public abstract boolean A0P();

    public AbstractC8458NE(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str) {
        this(c9237Zs, interfaceC8208J7, str, null, null, null);
    }

    public AbstractC8458NE(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, C71661Z c71661z, InterfaceC8410MS interfaceC8410MS, InterfaceC8409MR interfaceC8409MR) {
        super(c9237Zs);
        this.A00 = 0;
        this.A01 = EnumC72232U.A05;
        this.A03 = null;
        this.A0B = new C8943V4(this);
        this.A05 = c9237Zs;
        this.A06 = interfaceC8208J7;
        this.A08 = interfaceC8410MS;
        this.A07 = interfaceC8409MR;
        this.A09 = str;
        this.A0A = c71661z;
        this.A04 = AbstractC72222T.A00(this.A05.A01());
    }

    public static /* synthetic */ int A00(AbstractC8458NE abstractC8458NE) {
        int i3 = abstractC8458NE.A00;
        abstractC8458NE.A00 = i3 + 1;
        return i3;
    }

    public static /* synthetic */ int A01(AbstractC8458NE abstractC8458NE) {
        int i3 = abstractC8458NE.A00;
        abstractC8458NE.A00 = i3 - 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B() {
        if (this.A02.A0A()) {
            this.A06.A9t(this.A09, this.A02.A02());
            this.A02.A03();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C() {
        this.A03 = null;
        this.A02.A05();
        A0L();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(C72252W c72252w) {
        this.A02.A08(this.A01);
        A0N(c72252w, this.A01);
        C71270w.A01(this.A05).A0L();
        if (A0P()) {
            A0B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(C72252W c72252w) {
        this.A03 = c72252w;
        this.A02.A09(this.A01, this.A00);
        A0O(c72252w, this.A01);
    }

    public final void A0J() {
        A0B();
    }

    public final void A0K() {
        this.A02 = new C72242V(new C8216JF(this.A09, this.A06));
        if (this.A08 != null) {
            InterfaceC8410MS interfaceC8410MS = this.A08;
            if (A0C[0].charAt(22) == 'O') {
                throw new RuntimeException();
            }
            A0C[7] = "FLAi4P2";
            interfaceC8410MS.ACz(true);
        }
        A0C();
    }
}
