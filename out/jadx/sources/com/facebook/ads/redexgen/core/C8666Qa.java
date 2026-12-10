package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qa */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8666Qa {
    public ViewOnClickListenerC8921Ui A00;
    public final C71421B A01;
    public final C71531M A02;
    public final C71571Q A03;
    public final C71661Z A04;
    public final C9237Zs A05;
    public final C8216JF A06;
    public static final int A09 = (int) (AbstractC8345LP.A02 * 4.0f);
    public static final int A07 = (int) (AbstractC8345LP.A02 * 72.0f);
    public static final int A08 = (int) (AbstractC8345LP.A02 * 8.0f);

    public C8666Qa(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, AbstractC9379cD abstractC9379cD) {
        this.A05 = c9237Zs;
        this.A06 = new C8216JF(abstractC9379cD.A1U(), interfaceC8208J7);
        this.A01 = abstractC9379cD.A1O();
        this.A02 = abstractC9379cD.A1P().A0F();
        this.A04 = abstractC9379cD.A1S();
        this.A03 = abstractC9379cD.A1P().A0H();
    }

    private View A00(ViewOnClickListenerC8921Ui viewOnClickListenerC8921Ui) {
        C8542Oa c8542Oa = new C8542Oa(this.A05, this.A01.A01(), true, false, false);
        c8542Oa.A03(this.A02.A08(), this.A02.A02(), null, false, true);
        c8542Oa.setAlignment(17);
        C8536OU c8536ou = new C8536OU(this.A05);
        AbstractC8385M3.A0M(c8536ou, 0);
        c8536ou.setRadius(50);
        new AsyncTaskC8926Un(c8536ou, this.A05).A04().A07(this.A04.A01());
        LinearLayout linearLayout = new LinearLayout(this.A05);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(c8536ou, new LinearLayout.LayoutParams(A07, A07));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A08, 0, A08);
        linearLayout.addView(c8542Oa, layoutParams);
        if (viewOnClickListenerC8921Ui != null) {
            AbstractC8385M3.A0J(viewOnClickListenerC8921Ui);
            linearLayout.addView(viewOnClickListenerC8921Ui, layoutParams);
            if (TextUtils.isEmpty(viewOnClickListenerC8921Ui.getText())) {
                AbstractC8385M3.A0H(viewOnClickListenerC8921Ui);
            }
        }
        return linearLayout;
    }

    private C7980FL A01() {
        C7980FL c7980fl = new C7980FL(this.A05);
        c7980fl.setLayoutManager(new C9299at(this.A05, 0, false));
        c7980fl.setAdapter(new C8834TJ(this.A05, this.A03.A01(), A09, this.A00));
        return c7980fl;
    }

    private final EnumC8665QZ A02() {
        if (!this.A03.A01().isEmpty()) {
            return EnumC8665QZ.A03;
        }
        return EnumC8665QZ.A02;
    }

    public final Pair<EnumC8665QZ, View> A03(ViewOnClickListenerC8921Ui viewOnClickListenerC8921Ui) {
        View viewA01;
        this.A00 = viewOnClickListenerC8921Ui;
        EnumC8665QZ enumC8665QZA02 = A02();
        switch (C8664QY.A00[enumC8665QZA02.ordinal()]) {
            case 1:
                viewA01 = A01();
                break;
            default:
                viewA01 = A00(this.A00);
                break;
        }
        AbstractC8218JH.A04(viewA01, this.A06, EnumC8215JE.A0S);
        return new Pair<>(enumC8665QZA02, viewA01);
    }
}
