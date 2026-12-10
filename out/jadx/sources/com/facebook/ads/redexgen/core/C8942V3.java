package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.V3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8942V3 extends AbstractC8458NE {
    public static String[] A03 = {"ps9u6Kn8p", "fRCCllxRFm9XYnsS5Nz0CDYYbd8rz98F", "veZY5LUK4HkumILqtvhVtf9OT9QK1Jmh", "8c6Edyt19YE2bwpDp37rWBgdyfN4I4si", "Dgwj6SSLqT", "biYcUlACC5CMDg3zbjwwDR7mq5XP76DA", "rp5V5gFYHfFnaijOqqdMDMWavMrEx7HP", "ycj43TNZcka4uMSCxDz6fuqQ2r9gi3g6"};
    public static final int A04 = (int) (AbstractC8345LP.A02 * 8.0f);
    public final RelativeLayout A00;
    public final C72212S A01;
    public final C9237Zs A02;

    public C8942V3(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, C71661Z c71661z, InterfaceC8410MS interfaceC8410MS, InterfaceC8409MR interfaceC8409MR) {
        super(c9237Zs, interfaceC8208J7, str, c71661z, interfaceC8410MS, interfaceC8409MR);
        this.A02 = c9237Zs;
        this.A01 = AbstractC72222T.A00(c9237Zs.A01());
        this.A00 = new RelativeLayout(getContext());
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        AbstractC8385M3.A0M(this.A00, -1728053248);
        this.A00.setOnClickListener(new ViewOnClickListenerC8463NJ(this));
    }

    public static RelativeLayout.LayoutParams A0B(boolean z2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, z2 ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private void A0C() {
        if (Build.VERSION.SDK_INT >= 21) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
            AbstractC8385M3.A0V(this, transitionSet);
            return;
        }
        AbstractC8385M3.A0T(this);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0L() {
        C72252W c72252wA0A = this.A01.A0A();
        C8473NT c8473nt = new C8473NT(this.A02);
        c8473nt.setInfo(EnumC8393MB.HIDE_AD, this.A01.A0H(), this.A01.A0G());
        c8473nt.setOnClickListener(new ViewOnClickListenerC8464NK(this));
        C72252W c72252wA0B = this.A01.A0B();
        C8473NT c8473nt2 = new C8473NT(this.A02);
        c8473nt2.setInfo(EnumC8393MB.REPORT_AD, this.A01.A0L(), this.A01.A0K());
        c8473nt2.setOnClickListener(new ViewOnClickListenerC8465NL(this));
        C8473NT c8473nt3 = new C8473NT(this.A02);
        c8473nt3.setInfo(EnumC8393MB.AD_CHOICES_ICON, this.A01.A0M(), "");
        c8473nt3.setOnClickListener(new ViewOnClickListenerC8466NM(this));
        LinearLayout.LayoutParams itemParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A04 * 2, A04, A04 * 2, A04);
        AbstractC8385M3.A0M(linearLayout, -1);
        if (!c72252wA0A.A05().isEmpty()) {
            linearLayout.addView(c8473nt, itemParams);
        }
        if (!c72252wA0B.A05().isEmpty()) {
            linearLayout.addView(c8473nt2, itemParams);
        }
        linearLayout.addView(c8473nt3, itemParams);
        A0C();
        this.A00.removeAllViews();
        this.A00.addView(linearLayout, A0B(false));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0M() {
        AbstractC8385M3.A0I(this);
        this.A00.removeAllViews();
        AbstractC8385M3.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0N(C72252W c72252w, EnumC72232U enumC72232U) {
        String strA0E;
        int i3;
        String strA01;
        if (enumC72232U == EnumC72232U.A05) {
            return;
        }
        boolean z2 = enumC72232U == EnumC72232U.A06;
        C8456NC c8456nc = new C8456NC(this.A02, this.A0B);
        if (z2) {
            C72212S c72212s = this.A01;
            if (A03[4].length() != 10) {
                throw new RuntimeException();
            }
            A03[6] = "KfE81dulHFmzGO7NxqDM7oaE1pV2dKkX";
            strA0E = c72212s.A0F();
        } else {
            strA0E = this.A01.A0E();
        }
        C8456NC c8456ncA0E = c8456nc.A0I(strA0E).A0H(this.A01.A0D()).A0F(c72252w.A04()).A0E(z2 ? EnumC8393MB.REPORT_AD : EnumC8393MB.HIDE_AD);
        if (z2) {
            i3 = -552389;
        } else {
            i3 = -13272859;
        }
        C8456NC c8456ncA0D = c8456ncA0E.A0D(i3);
        if (this.A0A != null) {
            C71661Z c71661z = this.A0A;
            if (A03[1].charAt(11) != 'X') {
                strA01 = c71661z.A01();
            } else {
                A03[0] = "vLdx3pZGf";
                strA01 = c71661z.A01();
            }
        } else {
            strA01 = "";
        }
        C8457ND adHiddenView = c8456ncA0D.A0G(strA01).A0M();
        AbstractC8385M3.A0M(adHiddenView, -1);
        AbstractC8385M3.A0T(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A0B(true));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final void A0O(C72252W c72252w, EnumC72232U enumC72232U) {
        String strA0H;
        boolean z2 = enumC72232U == EnumC72232U.A06;
        C9237Zs c9237Zs = this.A02;
        InterfaceC8460NG interfaceC8460NG = this.A0B;
        if (z2) {
            strA0H = this.A01.A0L();
        } else {
            strA0H = this.A01.A0H();
        }
        C8476NW c8476nw = new C8476NW(c9237Zs, c72252w, interfaceC8460NG, strA0H, z2 ? EnumC8393MB.REPORT_AD : EnumC8393MB.HIDE_AD);
        c8476nw.setClickable(true);
        AbstractC8385M3.A0M(c8476nw, -1);
        c8476nw.setPadding(A04 * 2, A04, A04 * 2, A04);
        A0C();
        this.A00.removeAllViews();
        RelativeLayout relativeLayout = this.A00;
        String[] strArr = A03;
        if (strArr[3].charAt(9) == strArr[5].charAt(9)) {
            throw new RuntimeException();
        }
        A03[1] = "OoQvJ70CiRWXlhIiWSDPNsGTFrOY4nX1";
        relativeLayout.addView(c8476nw, A0B(false));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8458NE
    public final boolean A0P() {
        return false;
    }
}
