package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8902UP extends AbstractC8550Oi {
    public RelativeLayout A00;
    public RelativeLayout A01;
    public InterfaceC8641QB A02;
    public C8827TC A03;
    public C8822T7 A04;
    public C76379S A05;
    public final LinearLayout A06;
    public final LinearLayout A07;
    public final LinearLayout A08;
    public final LinearLayout A09;
    public final RelativeLayout A0A;
    public final C9237Zs A0B;
    public final C8554Om A0C;
    public final AbstractC8799Sj A0D;
    public final AbstractC8741Rn A0E;
    public static String[] A0F = {"dHduAtxHUODsuZJhGBZCL", "yuyhTKr6448pVSOhbbO3QanDkg1Btrke", "", "Gtku4tEVnL9u23uc2EIXKUUStEslbjmu", "uz", "Ug", "s4BqeuLW7FPjKDKoSZG73iWJUNxNcWet", "kGKRi0uYqdf74JFz2mP0bKfaoGbNkKkY"};
    public static final int A0V = (int) (AbstractC8345LP.A02 * 24.0f);
    public static final int A0U = (int) (AbstractC8345LP.A02 * 8.0f);
    public static final int A0N = (int) (AbstractC8345LP.A02 * 1.0f);
    public static final int A0O = (int) (AbstractC8345LP.A02 * 24.0f);
    public static final int A0T = (int) (AbstractC8345LP.A02 * 3.0f);
    public static final int A0I = (int) (AbstractC8345LP.A02 * 5.0f);
    public static final int A0W = (int) (AbstractC8345LP.A02 * 8.0f);
    public static final int A0J = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A0L = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A0K = (int) (AbstractC8345LP.A02 * 8.0f);
    public static final int A0M = (int) (AbstractC8345LP.A02 * 8.0f);
    public static final int A0P = (int) (AbstractC8345LP.A02 * 12.0f);
    public static final int A0H = (int) (AbstractC8345LP.A02 * 40.0f);
    public static final int A0S = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A0R = (int) (AbstractC8345LP.A02 * 24.0f);
    public static final int A0Q = (int) (AbstractC8345LP.A02 * 16.0f);
    public static final int A0G = (int) (AbstractC8345LP.A02 * 6.0f);

    public C8902UP(C8554Om c8554Om) {
        super(c8554Om, false);
        this.A0E = new C7764BW(this);
        this.A0D = new C7763BV(this);
        this.A0B = c8554Om.A05();
        this.A0C = c8554Om;
        this.A06 = new LinearLayout(this.A0B);
        this.A09 = new LinearLayout(this.A0B);
        this.A0A = new RelativeLayout(this.A0B);
        this.A08 = new LinearLayout(this.A0B);
        this.A07 = new LinearLayout(this.A0B);
        A08();
    }

    private LinearLayout A00() {
        LinearLayout linearLayout = new LinearLayout(this.A0B);
        linearLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        linearLayout.setWeightSum(3.0f);
        linearLayout.setPadding(A0U, A0U, A0U, A0U);
        String strA05 = this.A0C.A04().A1P().A0F().A05();
        String strA01 = this.A0C.A04().A1P().A0F().A01();
        String strA03 = this.A0C.A04().A1P().A0F().A03();
        if (!TextUtils.isEmpty(strA05)) {
            EnumC8393MB enumC8393MB = EnumC8393MB.RATINGS;
            AbstractC9379cD abstractC9379cDA04 = this.A0C.A04();
            String[] strArr = A0F;
            if (strArr[4].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A0F[2] = "";
            LinearLayout videoMetaDataLayout = A01(enumC8393MB, abstractC9379cDA04.A1P().A0F().A05());
            linearLayout.addView(videoMetaDataLayout);
        }
        if (!TextUtils.isEmpty(strA03)) {
            LinearLayout videoMetaDataLayout2 = A01(EnumC8393MB.APP_DOWNLOAD_ICON, this.A0C.A04().A1P().A0F().A03());
            linearLayout.addView(videoMetaDataLayout2);
        }
        if (!TextUtils.isEmpty(strA01)) {
            LinearLayout videoMetaDataLayout3 = A01(EnumC8393MB.APP_SIZE_ICON, this.A0C.A04().A1P().A0F().A01());
            linearLayout.addView(videoMetaDataLayout3);
        }
        layoutParams.addRule(12);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setGravity(1);
        return linearLayout;
    }

    private LinearLayout A01(EnumC8393MB enumC8393MB, String str) {
        LinearLayout linearLayout = new LinearLayout(this.A0B);
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, A0V);
        layoutParams.weight = 1.0f;
        linearLayout.setGravity(17);
        layoutParams.setMargins(A0T, A0T, A0T, A0T);
        linearLayout.setLayoutParams(layoutParams);
        AbstractC8385M3.A0S(linearLayout, AbstractC8385M3.A06(Integer.MIN_VALUE, A0Q));
        C8530OO c8530oo = new C8530OO(this.A0C.A05(), 0, -1, enumC8393MB);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(A0P, A0P);
        layoutParams2.gravity = 16;
        c8530oo.setLayoutParams(layoutParams2);
        linearLayout.addView(c8530oo);
        TextView textView = new TextView(this.A0B);
        textView.setText(str);
        textView.setTextColor(-1);
        AbstractC8385M3.A0Y(textView, false, 12);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        layoutParams3.setMargins(A0W, 0, 0, 0);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        return linearLayout;
    }

    private final RelativeLayout A02(String str, int i3, EnumC8393MB enumC8393MB) {
        RelativeLayout relativeLayout = new RelativeLayout(this.A0B);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, A0H);
        relativeLayout.setPadding(A0J, 0, A0J, 0);
        AbstractC8385M3.A0S(relativeLayout, AbstractC8385M3.A06(i3, A0G));
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(this.A0B);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(9);
        textView.setText(str);
        textView.setTextColor(-1);
        AbstractC8385M3.A0Y(textView, true, 15);
        textView.setLayoutParams(layoutParams2);
        relativeLayout.addView(textView);
        C8530OO iconView = new C8530OO(this.A0C.A05(), 0, -1, enumC8393MB);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(A0P, A0P);
        layoutParams3.addRule(11);
        layoutParams3.setMargins(0, A0I, 0, 0);
        iconView.setLayoutParams(layoutParams3);
        relativeLayout.addView(iconView);
        return relativeLayout;
    }

    private TextView A03(String str, boolean z2, int i3, int i4, int i5) {
        TextView textView = new TextView(this.A0B);
        textView.setText(str);
        textView.setTextColor(i4);
        AbstractC8385M3.A0Y(textView, z2, i3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(A0K, 0, A0K, i5);
        textView.setGravity(1);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    private C8822T7 A05() {
        C8822T7 c8822t7 = new C8822T7(this.A0C.A05());
        AbstractC8385M3.A0S(c8822t7, AbstractC8385M3.A06(436207616, A0Q));
        c8822t7.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.A05 = new C76379S(this.A0B, getAdEventManager(), c8822t7, this.A0C.A04().A1U(), 0, 0, true, null, null);
        if (C8187Im.A1q(this.A0B)) {
            this.A03 = new C8827TC(this.A0B, getAdEventManager(), c8822t7, this.A0C.A04().A1U(), this.A05, null);
        } else {
            this.A03 = null;
        }
        return c8822t7;
    }

    private void A07() {
        this.A00 = A02(this.A0C.A04().A0h(), -14977820, EnumC8393MB.RIGHT_ARROW_ICON);
        this.A01 = A02(this.A0C.A04().A0k(), -13816531, EnumC8393MB.SKIP_ARROW);
        View divider = getDivider();
        LinearLayout linearLayout = this.A09;
        View divider2 = this.A00;
        linearLayout.addView(divider2);
        this.A09.addView(divider);
        LinearLayout linearLayout2 = this.A09;
        View divider3 = this.A01;
        linearLayout2.addView(divider3);
        this.A00.setOnClickListener(new ViewOnClickListenerC8578PA(this));
        this.A01.setOnClickListener(new ViewOnClickListenerC8579PB(this));
    }

    private void A08() {
        new C8216JF(this.A0C.A04().A1U(), getAdEventManager()).A04(EnumC8215JE.A0d, null);
        AbstractC8543Ob.A00(this.A0C.A05(), this, this.A0C.A04().A1P().A0E().A07());
        int iA00 = this.A0C.A00();
        this.A09.setOrientation(1);
        A09();
        A0A(iA00);
        addView(this.A06);
        A0B(iA00);
        RelativeLayout relativeLayout = this.A0A;
        int orientation = A0Q;
        AbstractC8385M3.A0S(relativeLayout, AbstractC8385M3.A06(436207616, orientation));
        A0C(iA00);
        this.A04 = A05();
        this.A0A.addView(this.A04);
        this.A0A.addView(A00());
        this.A06.addView(this.A0A);
        A07();
        this.A06.addView(this.A09);
        this.A04.setVideoURI(this.A0C.A04().A1P().A0E().A08());
        this.A04.A0b(EnumC8684Qs.A02, 20);
        this.A04.getEventBus().A03(this.A0E, this.A0D);
    }

    private void A09() {
        this.A08.setOrientation(1);
        this.A07.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        this.A08.setLayoutParams(layoutParams);
        layoutParams.weight = 1.0f;
        A0D(this.A08);
        A0D(this.A07);
        this.A06.addView(this.A08);
        this.A09.addView(this.A07);
    }

    private void A0A(int i3) {
        int height;
        int width;
        this.A06.setOrientation(i3 == 1 ? 1 : 0);
        if (this.A0B.A0D() == null || this.A0B.A0D().getWindowManager() == null) {
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.A0B.A0D().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int marginHorizontal = displayMetrics.widthPixels;
        int i4 = displayMetrics.heightPixels;
        if (i3 == 1) {
            height = marginHorizontal / 6;
            width = i4 / 8;
            this.A06.setWeightSum(6.0f);
        } else {
            height = marginHorizontal / 8;
            width = i4 / 6;
            this.A06.setWeightSum(2.0f);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(height, width, height, width);
        layoutParams.addRule(14);
        this.A06.setLayoutParams(layoutParams);
        setRewardDescContainerVisibility(i3);
    }

    private void A0B(int i3) {
        LinearLayout.LayoutParams layoutParams;
        if (i3 == 1) {
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
            layoutParams.setMargins(0, A0S, 0, 0);
            layoutParams.weight = 2.0f;
            this.A09.setGravity(0);
        } else {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
            layoutParams.setMargins(A0R, 0, 0, 0);
            layoutParams.weight = 1.0f;
            this.A09.setGravity(16);
        }
        this.A09.setLayoutParams(layoutParams);
    }

    private void A0C(int i3) {
        LinearLayout.LayoutParams layoutParams;
        if (i3 == 1) {
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
        } else {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
        }
        layoutParams.weight = i3 == 1 ? 3.0f : 1.0f;
        this.A0A.setLayoutParams(layoutParams);
    }

    private void A0D(LinearLayout linearLayout) {
        TextView summaryView = A03(this.A0C.A04().A0j(), true, 24, -657931, A0M);
        TextView titleView = A03(this.A0C.A04().A0i(), false, 15, -1, A0L);
        linearLayout.addView(summaryView);
        linearLayout.addView(titleView);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A0v() {
        super.A0v();
        if (this.A03 != null) {
            this.A03.A05();
        }
        if (this.A05 != null) {
            this.A05.A0o();
        }
        this.A04.getEventBus().A04(this.A0E, this.A0D);
        this.A00 = null;
        this.A01 = null;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A11() {
        return true;
    }

    public final void A13(C76379S c76379s) {
        if (this.A05 != null) {
            this.A05.A0n(c76379s);
        }
    }

    private View getDivider() {
        View view = new View(this.A0B);
        view.setBackgroundColor(-10131605);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, A0N);
        layoutParams.setMargins(0, A0O, 0, A0O);
        view.setLayoutParams(layoutParams);
        return view;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        A0A(configuration.orientation);
        A0B(configuration.orientation);
        A0C(configuration.orientation);
        requestLayout();
    }

    private void setRewardDescContainerVisibility(int i3) {
        if (i3 == 1) {
            this.A08.setVisibility(0);
            this.A07.setVisibility(8);
        } else {
            this.A08.setVisibility(8);
            this.A07.setVisibility(0);
        }
    }

    public void setVideoAdViewListener(InterfaceC8641QB interfaceC8641QB) {
        this.A02 = interfaceC8641QB;
    }
}
