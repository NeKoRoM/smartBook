package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.BX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7765BX extends AbstractC8916Ud {
    public static byte[] A0G;
    public static String[] A0H = {"zra6hnpaifP7bxfZB5bQOHnqie2tQjg", "wy9og3M9LeWlDzkU0RS7zgtaq3xQKlMR", "jyAiwm88v9hsYzrfl9gFIABQTfRULZfl", "Wwy1p0nUO1H5ggrsb6VvEsAvpBZyxSvp", "wjN7zQjrZyyYli8cgu97rk5B2y3BycTh", "DSxnyYt0igg0K0GbJ5jSMl2rvJzineXI", "irrLwQMNjn2DglpbBC8hfvG7oGwbzPRC", "9jAewdJckPVrzkqluL1z0QkIRDh51Ovv"};
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public static final int A0M;
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public static final int A0T;
    public static final int A0U;
    public View A00;
    public View A01;
    public C9237Zs A02;
    public C8337LH A03;
    public AbstractC8408MQ A04;
    public C8902UP A05;
    public C8666Qa A06;
    public C8391M9 A07;
    public boolean A08;
    public boolean A09;
    public final InterfaceC8409MR A0A;
    public final InterfaceC8533OR A0B;
    public final C8534OS A0C;
    public final C8822T7 A0D;
    public final C8449N5 A0E;
    public final AtomicBoolean A0F;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 85);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A0G = new byte[]{-23, -117, 1, -6, Ascii.f52489SI, -2, Ascii.CAN, Ascii.f52482FF, Ascii.f52480CR, -6, Ascii.f52493VT, Ascii.f52480CR, 2, 7, 0, Ascii.CAN, -6, 7, 2, 6, -6, Ascii.f52480CR, 2, 8, 7, Ascii.f52482FF, Ascii.CAN, 9, 5, -6, Ascii.DC2, -2, -3, Ascii.SUB, Ascii.f52484GS, 33, 19, 45, 32, 19, 37, Ascii.f52489SI, 32, Ascii.DC2, 45, 33, 17, 32, 19, 19, Ascii.f52483FS, 45, 33, Ascii.SYN, Ascii.f52484GS, 37, Ascii.f52483FS, -7, -29, -11, 1, -25, -16, -26, 1, -27, -29, -12, -26, 1, -11, -22, -15, -7, -16, -17, -19, -33, -20, -35, -26, -29, -35, -27};
    }

    static {
        A09();
        A0L = (int) (AbstractC8345LP.A02 * 16.0f);
        A0T = (int) (AbstractC8345LP.A02 * 12.0f);
        A0I = (int) (AbstractC8345LP.A02 * 8.0f);
        A0J = (int) (AbstractC8345LP.A02 * 10.0f);
        A0O = (int) (AbstractC8345LP.A02 * 20.0f);
        A0P = (int) (AbstractC8345LP.A02 * 13.0f);
        A0M = (int) (AbstractC8345LP.A02 * 48.0f);
        A0S = (int) (AbstractC8345LP.A02 * 14.0f);
        A0Q = (int) (AbstractC8345LP.A02 * 12.0f);
        A0K = (int) (AbstractC8345LP.A02 * 8.0f);
        A0R = AbstractC72442p.A01(-1, 77);
        A0N = (int) (AbstractC8345LP.A02 * 16.0f);
        A0U = (int) (AbstractC8345LP.A02 * 12.0f);
    }

    public C7765BX(C8554Om c8554Om) {
        super(c8554Om, false);
        this.A0F = new AtomicBoolean(false);
        this.A09 = false;
        this.A08 = false;
        this.A02 = c8554Om.A05();
        this.A04 = c8554Om.A09();
        this.A01 = new View(this.A02);
        AbstractC8385M3.A0K(this.A01);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        layoutParams.addRule(13);
        addView(this.A01, layoutParams);
        A06();
        this.A0A = c8554Om.A0A();
        AbstractC8543Ob.A00(c8554Om.A05(), this, getAdInfo().A0E().A07());
        this.A0D = A01(c8554Om);
        getAdDetailsView().bringToFront();
        this.A0E = A02(c8554Om);
        if (getAdDataBundle().A1F()) {
            this.A0E.setVisibility(8);
            getAdDetailsView().setVisibility(8);
            A05();
        }
        A14();
        this.A06 = new C8666Qa(this.A02, c8554Om.A06(), getAdDataBundle());
        this.A0B = new C8914Ub(this);
        this.A0C = new C8534OS(c8554Om, getAdDataBundle(), this.A0D, this.A0E, getAdDetailsView(), this.A0A, this.A0B);
        C8340LK c8340lkA0A = super.A07.A0A(getAdDataBundle());
        this.A02.A0G().A00(c8340lkA0A.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(super.A07);
        if (c8340lkA0A.A00) {
            this.A0D.getVideoImplView().setOnClickListener(new ViewOnClickListenerC8557Op(this));
        } else if (C8187Im.A1E(getAdContextWrapper())) {
            AbstractC8517OB.A00(this.A0D.getVideoImplView(), C8187Im.A1F(getAdContextWrapper()), new ViewOnClickListenerC8558Oq(this));
        }
        if (c8554Om.A04().A1C()) {
            this.A05 = new C8902UP(c8554Om);
            View view = this.A05;
            ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            addView(view, layoutParams2);
            getAdDetailsView().setVisibility(8);
        }
    }

    private C8822T7 A01(C8554Om c8554Om) {
        C8822T7 c8822t7 = (C8822T7) c8554Om.A02();
        int iA13 = A13(c8554Om.A09());
        ImageView imageView = (ImageView) c8554Om.A03();
        int i3 = AbstractC8916Ud.A0F;
        int i4 = AbstractC8916Ud.A0F;
        int toolbarHeight = AbstractC8916Ud.A0F;
        imageView.setPadding(i3, i4, toolbarHeight, AbstractC8916Ud.A0F);
        int toolbarHeight2 = AbstractC8916Ud.A0G;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(toolbarHeight2, AbstractC8916Ud.A0G);
        int toolbarHeight3 = AbstractC8916Ud.A0E;
        layoutParams.setMargins(0, iA13, toolbarHeight3, 0);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        if (getAdDataBundle().A1F() && c8822t7 != null) {
            View videoView = c8822t7.getVideoView();
            int paddingLeft = c8822t7.getVideoView().getPaddingLeft();
            int paddingTop = c8822t7.getVideoView().getPaddingTop();
            int paddingRight = c8822t7.getVideoView().getPaddingRight();
            int toolbarHeight4 = c8822t7.getVideoView().getPaddingBottom();
            videoView.setPadding(paddingLeft, paddingTop, paddingRight, toolbarHeight4 + A0U);
        }
        layoutParams2.addRule(13);
        addView(c8822t7, layoutParams2);
        c8822t7.addView(imageView, layoutParams);
        return c8822t7;
    }

    private C8449N5 A02(C8554Om c8554Om) {
        C8449N5 c8449n5A0B = c8554Om.A0B();
        c8449n5A0B.A06(-1, AbstractC8916Ud.A0B);
        c8449n5A0B.setPadding(AbstractC8916Ud.A0J, AbstractC8916Ud.A0J, AbstractC8916Ud.A0J, AbstractC8916Ud.A0J);
        RelativeLayout.LayoutParams progressBarLayoutParams = new RelativeLayout.LayoutParams(-1, AbstractC8916Ud.A0I);
        progressBarLayoutParams.addRule(12);
        addView(c8449n5A0B, progressBarLayoutParams);
        return c8449n5A0B;
    }

    private void A04() {
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A0E();
            this.A0D.A0d(getAnimationPlugin());
        }
    }

    private void A05() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        A0A(relativeLayout);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, A0L, 0);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams appMetadataLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        appMetadataLayoutParams.setMargins(A0L, A0T, A0L, A0T);
        appMetadataLayoutParams.addRule(12);
        relativeLayout2.addView(relativeLayout, layoutParams2);
        ViewOnClickListenerC8921Ui ctaButton = getCtaButton();
        ctaButton.setTextSize(14.0f);
        ctaButton.setIncludeFontPadding(false);
        ctaButton.setTextColor(-1);
        layoutParams2.addRule(0, ctaButton.getId());
        if (!getAdDataBundle().A1D()) {
            ctaButton.setPadding(A0J, A0J, A0J, A0J);
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(6, relativeLayout.getId());
            layoutParams.addRule(8, relativeLayout.getId());
            ctaButton.setBackgroundColor(-12549889);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            AbstractC8385M3.A0S(ctaButton, AbstractC8385M3.A06(-16738826, A0I));
            ctaButton.setPadding(A0O, A0P, A0O, A0P);
            if (Build.VERSION.SDK_INT >= 21) {
                ctaButton.setStateListAnimator(null);
            }
            AbstractC8385M3.A0X(ctaButton);
        }
        layoutParams.addRule(11);
        relativeLayout2.addView(ctaButton, layoutParams);
        addView(relativeLayout2, appMetadataLayoutParams);
        relativeLayout2.bringToFront();
    }

    private void A06() {
        if (this.A04 == null) {
            return;
        }
        this.A07 = new C8391M9(this.A04, CommonGatewayClient.CODE_400, -this.A04.getToolbarHeight(), 0);
    }

    private void A07() {
        new C8216JF(getAdDataBundle().A1U(), getAdEventManager()).A04(EnumC8215JE.A0x, null);
        if (!getAdInfo().A0Q()) {
            return;
        }
        this.A0F.set(true);
        AbstractC8385M3.A0T(this);
        AbstractC8385M3.A0H(this.A0D);
        AbstractC8385M3.A0b(this.A0D, this.A0E, this.A0C, this.A00);
        AbstractC8385M3.A0L(this.A04);
        this.A00 = (View) this.A06.A03(getCtaButton()).second;
        switch ((EnumC8665QZ) r2.first) {
            case A03:
                getAdDetailsView().setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(0, A13(this.A04), 0, 0);
                layoutParams.addRule(2, getAdDetailsView().getId());
                addView(this.A00, layoutParams);
                break;
            case A02:
                AbstractC8385M3.A0b(getAdDetailsView());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams2.setMargins(AbstractC8916Ud.A0H, AbstractC8916Ud.A0H, AbstractC8916Ud.A0H, AbstractC8916Ud.A0H);
                addView(this.A00, layoutParams2);
                break;
        }
        if (getAdInfo().A0H().A00() >= 0) {
            this.A08 = true;
            if (this.A04 != null) {
                AbstractC8408MQ abstractC8408MQ = this.A04;
                if (A0H[4].charAt(31) != 'A') {
                    String[] strArr = A0H;
                    strArr[7] = "UaTQnuhxewL8mviYe9uecfBlI4rRsh4E";
                    strArr[5] = "UwFrvZ1NGiSQNsqiRCXgjyhu92nLe3Sn";
                    abstractC8408MQ.setToolbarActionMode(2);
                    this.A04.setProgressImmediate(0.0f);
                } else {
                    throw new RuntimeException();
                }
            }
            this.A03 = new C8337LH((int) getAdInfo().A0H().A00(), 20.0f, 20L, new Handler(Looper.getMainLooper()), new C8913Ua(this));
            this.A03.A07();
        }
    }

    private void A08() {
        if (this.A07 != null) {
            this.A07.A3u(true, false);
        }
        if (getAdDataBundle().A1F()) {
            return;
        }
        C8391M9 adDetailsAnimation = getAdDetailsAnimation();
        String[] strArr = A0H;
        if (strArr[7].charAt(16) == strArr[5].charAt(16)) {
            throw new RuntimeException();
        }
        A0H[1] = "1INNplzEPPEJhw482VYN3vhqC3uVrete";
        if (adDetailsAnimation != null) {
            getAdDetailsAnimation().A3u(true, false);
        }
    }

    private void A0A(RelativeLayout relativeLayout) {
        int i3;
        String formattingRatingCount;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A0M, A0M);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        C8536OU c8536ou = new C8536OU(this.A02);
        AbstractC8385M3.A0M(c8536ou, 0);
        AbstractC8385M3.A0K(c8536ou);
        new AsyncTaskC8926Un(c8536ou, this.A02).A05(A0M, A0M).A07(getAdDataBundle().A1S().A01());
        TextView textView = new TextView(this.A02);
        AbstractC8385M3.A0K(textView);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setTextColor(getAdDataBundle().A1O().A01().A06(true));
        textView.setText(getAdDataBundle().A1P().A0F().A08());
        textView.setTextSize(!getAdDataBundle().A1D() ? 16.0f : 17.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        C9237Zs c9237Zs = this.A02;
        if (!getAdDataBundle().A1D()) {
            i3 = A0S;
        } else {
            i3 = A0Q;
        }
        C8538OW c8538ow = new C8538OW(c9237Zs, i3, 5, A0R, -1);
        c8538ow.setGravity(16);
        LinearLayout.LayoutParams ratingCountParams = new LinearLayout.LayoutParams(-2, -1);
        TextView textView2 = new TextView(this.A02);
        textView2.setTextColor(getAdDataBundle().A1O().A01().A06(true));
        textView2.setGravity(16);
        textView2.setIncludeFontPadding(false);
        if (!getAdDataBundle().A1D()) {
            textView2.setTextSize(13.0f);
        }
        LinearLayout.LayoutParams starRatingContainerParams = new LinearLayout.LayoutParams(-2, -1);
        starRatingContainerParams.leftMargin = A0K;
        LinearLayout linearLayout = new LinearLayout(this.A02);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        RelativeLayout.LayoutParams ratingInfoContainerParams = new RelativeLayout.LayoutParams(-2, A0N);
        ratingInfoContainerParams.topMargin = A0K / 2;
        ratingInfoContainerParams.addRule(3, textView.getId());
        linearLayout.addView(c8538ow, ratingCountParams);
        linearLayout.addView(textView2, starRatingContainerParams);
        RelativeLayout.LayoutParams iconParams = new RelativeLayout.LayoutParams(-2, -2);
        iconParams.leftMargin = A0K;
        iconParams.addRule(1, c8536ou.getId());
        iconParams.addRule(15);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        relativeLayout2.addView(linearLayout, ratingInfoContainerParams);
        relativeLayout2.addView(textView);
        relativeLayout.addView(relativeLayout2, iconParams);
        relativeLayout.addView(c8536ou, layoutParams);
        if (TextUtils.isEmpty(getAdDataBundle().A1P().A0F().A05())) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        c8538ow.setRating(Float.parseFloat(getAdDataBundle().A1P().A0F().A05()));
        if (getAdDataBundle().A1P().A0F().A04() == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(A03(0, 1, 108));
        if (!getAdDataBundle().A1D()) {
            formattingRatingCount = NumberFormat.getNumberInstance().format(Integer.parseInt(getAdDataBundle().A1P().A0F().A04()));
        } else {
            formattingRatingCount = AbstractC8354LY.A01(Integer.parseInt(getAdDataBundle().A1P().A0F().A04()));
        }
        sb.append(formattingRatingCount);
        String formattingRatingCount2 = A03(1, 1, 13);
        sb.append(formattingRatingCount2);
        String formattingRatingCount3 = sb.toString();
        textView2.setText(formattingRatingCount3);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A0D(C76369R c76369r) {
        super.A0D(c76369r);
        A07();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A0E(C76339O c76339o) {
        super.A0E(c76339o);
        int iA00 = c76339o.A00();
        int videoLengthMs = this.A0D.getDuration();
        int videoLengthMs2 = videoLengthMs - iA00;
        if (getAnimationPlugin() != null && videoLengthMs2 < 3000 && getAnimationPlugin().A0J()) {
            getAnimationPlugin().A0F();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8916Ud, com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A0v() {
        super.A0v();
        A04();
        this.A04 = null;
        this.A05 = null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8916Ud, com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final void A10(C71461F c71461f, String str, double d3, Bundle bundle) {
        super.A10(c71461f, str, d3, bundle);
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!bundle.getBoolean(A03(2, 31, 100), false)) {
            A08();
        }
        if (bundle.getBoolean(A03(57, 18, 77), false)) {
            A07();
        }
        if (bundle.getBoolean(A03(33, 24, 121), false)) {
            this.A0C.A07(this);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A11() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public final boolean A12(boolean z2) {
        if (z2 && !this.A09 && !this.A0F.get()) {
            this.A0C.A07(this);
            return true;
        }
        if (!getAdInfo().A0Q()) {
            return false;
        }
        boolean z3 = this.A0F.get();
        if (A0H[4].charAt(31) == 'A') {
            throw new RuntimeException();
        }
        String[] strArr = A0H;
        strArr[3] = "EPxoCM5ZHywZjaL2iUUSFMk3WFd5m6XL";
        strArr[6] = "lTBjgNJWw5Z4CB7iubQhWZLtOmC1X7yD";
        if (!z3) {
            this.A0D.A0a(EnumC8679Qn.A08);
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8916Ud
    public final void A14() {
        super.A14();
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A9r(this.A0D);
        }
    }

    public final void A16() {
        getCtaButton().A09(A03(75, 9, 37));
    }

    public final void A17() {
        new C8216JF(((AbstractC8550Oi) this).A06.A04().A1U(), getAdEventManager()).A04(EnumC8215JE.A0f, null);
        if (((AbstractC8550Oi) this).A06.A09() != null) {
            AbstractC8408MQ abstractC8408MQA09 = ((AbstractC8550Oi) this).A06.A09();
            if (A0H[4].charAt(31) == 'A') {
                throw new RuntimeException();
            }
            A0H[2] = "qVUXWES3bTCAG5k5pbCpCu4g17099rEp";
            abstractC8408MQA09.setVisibility(8);
            removeView(((AbstractC8550Oi) this).A06.A09());
        }
        removeView(this.A05);
        removeView(this.A0D);
        A04();
        removeView(getAdDetailsView());
        removeView(this.A0E);
        A15();
    }

    public final void A18(C76379S c76379s) {
        if (this.A05 != null) {
            this.A05.A13(c76379s);
            this.A05.A0v();
            removeView(this.A05);
            this.A05 = null;
        }
        getAdDetailsView().setVisibility(0);
    }

    public final boolean A19() {
        return getAdInfo().A0Q();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8550Oi
    public int getCloseButtonStyle() {
        if (this.A08) {
            return 2;
        }
        if (A19() && !this.A0F.get()) {
            return 1;
        }
        return super.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8916Ud, com.facebook.ads.redexgen.core.AbstractC8550Oi, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A05 != null) {
            C8902UP c8902up = this.A05;
            if (A0H[0].length() == 5) {
                throw new RuntimeException();
            }
            A0H[4] = "EpyE2nRNkziEqwhglEeRfTluajKoT9IB";
            if (c8902up.getVisibility() == 0) {
                getAdDetailsView().setVisibility(8);
            }
        }
    }

    public void setVideoAdViewListener(InterfaceC8641QB interfaceC8641QB) {
        if (this.A05 != null) {
            this.A05.setVideoAdViewListener(interfaceC8641QB);
        }
    }
}
