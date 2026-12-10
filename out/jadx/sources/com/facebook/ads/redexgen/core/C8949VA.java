package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8949VA extends RelativeLayout implements InterfaceC8410MS {
    public static byte[] A0b;
    public static String[] A0c = {"HOR7o31Iej4cYWuhQXExnEuENMywT0cc", "lMe4cl58LNQGNUAHyasApQ9JUE0svDiV", "D3sd2x1kxAGmbwUwbgSwAdGIbJmc5gOO", "0qcoppWNPh", "IKOWodR4Z8ze5gnDmb", "KTSiIx6w", "wnW3I4EzpNnUTo4gipPMifUFglZZiY67", "f8O"};
    public static final int A0d;
    public static final int A0e;
    public static final int A0f;
    public static final int A0g;
    public static final int A0h;
    public static final int A0i;
    public static final int A0j;
    public static final int A0k;
    public static final int A0l;
    public static final int A0m;
    public static final int A0n;
    public static final int A0o;
    public static final int A0p;
    public static final RelativeLayout.LayoutParams A0q;
    public View A00;
    public RelativeLayout A01;
    public RelativeLayout A02;
    public Toast A03;
    public C74025Q A04;
    public C8337LH A05;
    public ViewOnClickListenerC8921Ui A06;
    public C8661QV A07;
    public C8668Qc A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public final AbstractC9379cD A0I;
    public final C71681b A0J;
    public final InterfaceC74085W A0K;
    public final C9237Zs A0L;
    public final InterfaceC8208J7 A0M;
    public final C8216JF A0N;
    public final C8337LH A0O;
    public final ViewOnSystemUiVisibilityChangeListenerC8372Lq A0P;
    public final InterfaceC8409MR A0Q;
    public final InterfaceC8453N9 A0R;
    public final InterfaceC8533OR A0S;
    public final C8534OS A0T;
    public final C8666Qa A0U;
    public final AtomicBoolean A0V;
    public final AtomicBoolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final AbstractC8408MQ A0a;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public C8949VA(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, AbstractC9379cD abstractC9379cD, String str, InterfaceC8453N9 interfaceC8453N9, boolean z2) {
        super(c9237Zs);
        String strA0D = A0D(0, 0, 113);
        this.A0A = strA0D;
        this.A09 = strA0D;
        this.A0K = new C8956VH(this);
        this.A0W = new AtomicBoolean(false);
        this.A0V = new AtomicBoolean(false);
        this.A0F = false;
        this.A0H = true;
        this.A0C = false;
        this.A0B = false;
        this.A0Z = z2;
        this.A0L = c9237Zs;
        this.A0Q = interfaceC8409MR;
        this.A0M = interfaceC8208J7;
        this.A0I = abstractC9379cD;
        this.A0J = abstractC9379cD.A1P().A0E().A06();
        this.A0N = new C8216JF(this.A0I.A1U(), this.A0M);
        this.A0R = interfaceC8453N9;
        this.A08 = new C8668Qc(c9237Zs, this.A0R, str, this.A0Q);
        if (abstractC9379cD.A1P().A0E().A06() != null) {
            this.A0D = abstractC9379cD.A1P().A0E().A06().A0M();
            this.A0A = abstractC9379cD.A1P().A0E().A06().A0H();
            this.A09 = abstractC9379cD.A1P().A0E().A06().A0G();
        }
        this.A0E = this.A0I.A1P().A0O() && this.A0I.A1P().A0E().A02() > 0;
        this.A0Y = this.A0I.A1P().A0E().A0A();
        if (this.A0J == null) {
            this.A0Q.A4P(this.A0R.A7M());
            this.A0Q.A4P(this.A0R.A7I());
        }
        int iA02 = this.A0J != null ? !this.A0J.A0O() ? (this.A0E && this.A0Y) ? this.A0I.A1P().A0E().A02() : this.A0J.A07() : this.A0J.A08() : 0;
        this.A0W.set(!this.A0J.A0L());
        C8956VH c8956vh = null;
        this.A0O = new C8337LH(iA02, new C8951VC(this, c8956vh));
        this.A0X = C8187Im.A0l(this.A0L);
        this.A0a = A07();
        if (this.A0J.A0O()) {
            this.A0a.A05();
        }
        this.A0U = new C8666Qa(this.A0L, this.A0M, this.A0I);
        AbstractC8543Ob.A00(c9237Zs, this, abstractC9379cD.A1P().A0E().A07());
        this.A0P = new ViewOnSystemUiVisibilityChangeListenerC8372Lq(this);
        this.A0P.A05(EnumC8371Lp.A02);
        if (C8187Im.A29(this.A0L)) {
            this.A0a.setProgressSpinnerInvisible(true);
        }
        HashMap map = new HashMap();
        map.put(A0D(56, 9, 90), this.A0R.A83());
        this.A07 = new C8661QV(this.A0L, this.A0I, this.A0J, this.A0M, new C8950VB(this, c8956vh), map);
        A0K();
        this.A0Q.A3q(this, new RelativeLayout.LayoutParams(-1, -1));
        A0H();
        this.A0S = new C8955VG(this);
        this.A0T = new C8534OS(this.A0L, this.A0a, this.A0I, (C8822T7) null, this.A0Q, this.A0S, this.A06, this.A01, this.A07);
    }

    public static String A0D(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0b, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 107);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0N() {
        A0b = new byte[]{124, 85, 123, 83, 69, 67, 83, 125, 49, 62, 59, 49, 57, Ascii.f52480CR, 61, 32, 59, 53, 59, 60, Ascii.f52489SI, 0, 5, Ascii.f52489SI, 7, 51, Ascii.f52492US, 3, Ascii.f52481EM, Ascii.f52488RS, Ascii.f52489SI, 9, 62, 57, 35, 50, 37, 36, 35, 62, 35, 62, 54, 59, 87, 88, 77, 80, 79, 92, 102, 90, 85, 80, 90, 82, 65, 93, 80, 82, 84, 92, 84, 95, 69, 104, Ascii.DEL, 109, 123, 104, 126, Ascii.DEL, 126, 69, 108, 115, 126, Ascii.DEL, 117, Ascii.f52488RS, Ascii.f52482FF, Ascii.f52493VT, Ascii.f52492US, 0, Ascii.f52482FF, Ascii.f52488RS, 54, 10, 5, 0, 10, 2};
    }

    static {
        A0N();
        A0o = (int) (AbstractC8345LP.A02 * 64.0f);
        A0g = (int) (AbstractC8345LP.A02 * 16.0f);
        A0p = (int) (AbstractC8345LP.A02 * 12.0f);
        A0e = (int) (AbstractC8345LP.A02 * 10.0f);
        A0q = new RelativeLayout.LayoutParams(-1, -1);
        A0h = (int) (AbstractC8345LP.A02 * 48.0f);
        A0i = (int) (AbstractC8345LP.A02 * 16.0f);
        A0n = (int) (AbstractC8345LP.A02 * 14.0f);
        A0l = (int) (AbstractC8345LP.A02 * 12.0f);
        A0m = AbstractC72442p.A01(-1, 77);
        A0d = (int) (AbstractC8345LP.A02 * 8.0f);
        A0j = (int) (AbstractC8345LP.A02 * 20.0f);
        A0k = (int) (AbstractC8345LP.A02 * 13.0f);
        A0f = (int) (AbstractC8345LP.A02 * 8.0f);
    }

    public C8949VA(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, InterfaceC8409MR interfaceC8409MR, AbstractC9379cD abstractC9379cD, String str, InterfaceC8453N9 interfaceC8453N9) {
        this(c9237Zs, interfaceC8208J7, interfaceC8409MR, abstractC9379cD, str, interfaceC8453N9, false);
    }

    private FullScreenAdToolbar A07() {
        FullScreenAdToolbar fullScreenAdToolbar = new FullScreenAdToolbar(this.A0L, this.A0Q, this.A0N, 0, this.A0I.A1J(), this.A0D);
        fullScreenAdToolbar.setFullscreen(true);
        fullScreenAdToolbar.A09(this.A0I.A1O().A01(), ViewOnClickListenerC8921Ui.A08(this.A0I));
        fullScreenAdToolbar.setPageDetailsVisible(false);
        fullScreenAdToolbar.setPageDetails(this.A0I.A1S(), this.A0I.A1U(), this.A0J.A07(), this.A0I.A1T());
        fullScreenAdToolbar.setToolbarListener(new C8952VD(this));
        return fullScreenAdToolbar;
    }

    private ViewOnClickListenerC8921Ui A09() {
        if (this.A07 == null || this.A07.getViewabilityChecker() == null || this.A07.getTouchDataRecorder() == null) {
            return null;
        }
        ViewOnClickListenerC8921Ui viewOnClickListenerC8921Ui = new ViewOnClickListenerC8921Ui(this.A0L, this.A0R.A6p(), this.A0I.A1O().A01(), this.A0M, this.A0Q, this.A07.getViewabilityChecker(), this.A07.getTouchDataRecorder(), this.A0I.A1Q());
        AbstractC8385M3.A0K(viewOnClickListenerC8921Ui);
        viewOnClickListenerC8921Ui.setText(this.A0I.A1P().A0G().A04());
        viewOnClickListenerC8921Ui.setTextSize(14.0f);
        viewOnClickListenerC8921Ui.setPadding(A0e, A0e, A0e, A0e);
        viewOnClickListenerC8921Ui.setOnClickListener(new ViewOnClickListenerC8434Mq(this));
        return viewOnClickListenerC8921Ui;
    }

    private C8542Oa A0B() {
        C9237Zs c9237Zs = this.A0L;
        C71551O c71551oA01 = this.A0I.A1O().A01();
        int i3 = !this.A0E ? 16 : 17;
        boolean z2 = this.A0E;
        String[] strArr = A0c;
        if (strArr[6].charAt(22) == strArr[1].charAt(22)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0c;
        strArr2[7] = "YLS";
        strArr2[4] = "sNsC3VBoYaF6TxGjee";
        C8542Oa c8542Oa = new C8542Oa(c9237Zs, c71551oA01, true, i3, !z2 ? 14 : 13, 0);
        c8542Oa.A03(this.A0I.A1P().A0F().A08(), this.A0I.A1P().A0F().A07(), null, false, true);
        TextView descriptionTv = c8542Oa.getDescriptionTextView();
        descriptionTv.setAlpha(0.8f);
        descriptionTv.setMaxLines(1);
        descriptionTv.setEllipsize(TextUtils.TruncateAt.END);
        TextView descriptionTv2 = c8542Oa.getTitleTextView();
        descriptionTv2.setMaxLines(1);
        descriptionTv2.setEllipsize(TextUtils.TruncateAt.END);
        return c8542Oa;
    }

    private void A0G() {
        String strA01;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A0h, A0h);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        C8536OU c8536ou = new C8536OU(this.A0L);
        AbstractC8385M3.A0M(c8536ou, 0);
        AbstractC8385M3.A0K(c8536ou);
        new AsyncTaskC8926Un(c8536ou, this.A0L).A05(A0h, A0h).A07(this.A0I.A1S().A01());
        TextView textView = new TextView(this.A0L);
        AbstractC8385M3.A0K(textView);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setTextColor(this.A0I.A1O().A01().A06(true));
        textView.setText(this.A0I.A1P().A0F().A08());
        textView.setTextSize(!this.A0D ? 16.0f : 17.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        C8538OW c8538ow = new C8538OW(this.A0L, !this.A0D ? A0n : A0l, 5, A0m, -1);
        c8538ow.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        TextView textView2 = new TextView(this.A0L);
        textView2.setTextColor(this.A0I.A1O().A01().A06(true));
        textView2.setGravity(16);
        textView2.setIncludeFontPadding(false);
        if (!this.A0D) {
            textView2.setTextSize(13.0f);
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams3.leftMargin = A0f;
        LinearLayout linearLayout = new LinearLayout(this.A0L);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, A0i);
        layoutParams4.topMargin = A0f / 2;
        layoutParams4.addRule(3, textView.getId());
        linearLayout.addView(c8538ow, layoutParams2);
        linearLayout.addView(textView2, layoutParams3);
        RelativeLayout.LayoutParams ratingInfoContainerParams = new RelativeLayout.LayoutParams(-2, -2);
        ratingInfoContainerParams.leftMargin = A0f;
        ratingInfoContainerParams.addRule(1, c8536ou.getId());
        ratingInfoContainerParams.addRule(15);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.addView(linearLayout, layoutParams4);
        relativeLayout.addView(textView);
        if (this.A02 != null) {
            this.A02.removeAllViews();
            this.A02.addView(relativeLayout, ratingInfoContainerParams);
            this.A02.addView(c8536ou, layoutParams);
        }
        if (TextUtils.isEmpty(this.A0I.A1P().A0F().A05())) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        c8538ow.setRating(Float.parseFloat(this.A0I.A1P().A0F().A05()));
        if (this.A0I.A1P().A0F().A04() == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(A0D(0, 1, 63));
        if (!this.A0D) {
            strA01 = NumberFormat.getNumberInstance().format(Integer.parseInt(this.A0I.A1P().A0F().A04()));
        } else {
            strA01 = AbstractC8354LY.A01(Integer.parseInt(this.A0I.A1P().A0F().A04()));
        }
        sb.append(strA01);
        sb.append(A0D(1, 1, 23));
        textView2.setText(sb.toString());
    }

    private void A0H() {
        if (this.A0J.A0L()) {
            A0J();
        } else {
            A0M();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.A0P.A05(EnumC8371Lp.A03);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I() {
        this.A0G = true;
        if (this.A0I.A1P().A0O()) {
            this.A08.A05();
            this.A0Q.A4Q(this.A0R.A6F(), new C76369R(0, 0));
        }
    }

    private void A0J() {
        C8637Q7 c8637q7A0F = new C8635Q5(this.A0L, this.A0I.A1P().A0F(), this.A0I.A1S()).A0A(this.A0I.A1O().A01()).A0D(this.A0J.A0J()).A0C(this.A0J.A0E()).A09(2000).A0E(this.A0D).A0B(this.A0A).A0F();
        AbstractC8218JH.A04(c8637q7A0F, this.A0N, EnumC8215JE.A0U);
        addView(c8637q7A0F, A0q);
        c8637q7A0F.A04(new C8954VF(this));
    }

    private void A0K() {
        RelativeLayout.LayoutParams layoutParams;
        this.A06 = A09();
        this.A01 = new RelativeLayout(getContext());
        AbstractC8385M3.A0K(this.A01);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(A0g, A0p, A0g, A0p);
        layoutParams2.addRule(12);
        this.A02 = new RelativeLayout(getContext());
        AbstractC8385M3.A0K(this.A02);
        if (this.A0X) {
            A0G();
        } else {
            RelativeLayout relativeLayout = this.A02;
            C8542Oa c8542OaA0B = A0B();
            RelativeLayout.LayoutParams appMetadataLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
            relativeLayout.addView(c8542OaA0B, appMetadataLayoutParams);
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(0, 0, A0g, 0);
        this.A01.addView(this.A02, layoutParams3);
        if (this.A06 != null) {
            ViewOnClickListenerC8921Ui viewOnClickListenerC8921Ui = this.A06;
            String[] strArr = A0c;
            if (strArr[6].charAt(22) == strArr[1].charAt(22)) {
                throw new RuntimeException();
            }
            A0c[3] = "f";
            layoutParams3.addRule(0, viewOnClickListenerC8921Ui.getId());
            if (!this.A0D) {
                layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(6, this.A02.getId());
                layoutParams.addRule(8, this.A02.getId());
            } else {
                layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                AbstractC8385M3.A0S(this.A06, AbstractC8385M3.A06(-16738826, A0d));
                if (Build.VERSION.SDK_INT >= 21) {
                    this.A06.setStateListAnimator(null);
                }
                this.A06.setPadding(A0j, A0k, A0j, A0k);
                AbstractC8385M3.A0X(this.A06);
            }
            layoutParams.addRule(11);
            this.A01.addView(this.A06, layoutParams);
        }
        AbstractC8385M3.A0K(this.A0a);
        RelativeLayout.LayoutParams adWebViewParams = new RelativeLayout.LayoutParams(-1, -2);
        adWebViewParams.addRule(10);
        RelativeLayout.LayoutParams iconAndMetaDataContainerParams = new RelativeLayout.LayoutParams(-1, -1);
        iconAndMetaDataContainerParams.setMargins(A0g, 0, A0g, 0);
        iconAndMetaDataContainerParams.addRule(3, this.A0a.getId());
        iconAndMetaDataContainerParams.addRule(2, this.A01.getId());
        this.A0a.setVisibility(4);
        this.A07.setVisibility(4);
        this.A01.setVisibility(4);
        addView(this.A0a, adWebViewParams);
        addView(this.A07, iconAndMetaDataContainerParams);
        addView(this.A01, layoutParams2);
        if (this.A0J.A0N()) {
            this.A07.A0B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0L() {
        new C8216JF(this.A0I.A1U(), this.A0M).A04(EnumC8215JE.A0x, null);
        this.A0V.set(true);
        AbstractC8385M3.A0T(this);
        AbstractC8385M3.A0H(this.A07);
        AbstractC8385M3.A0b(this.A0T, this.A00, this.A07);
        if (this.A0D) {
            if (this.A0X) {
                AbstractC8385M3.A0H(this.A0a);
            }
        } else {
            AbstractC8385M3.A0L(this.A0a);
        }
        AbstractC8385M3.A0L(this.A06);
        Pair<EnumC8665QZ, View> pairA03 = this.A0U.A03(this.A06);
        this.A00 = (View) pairA03.second;
        switch (C8435Mr.A00[((EnumC8665QZ) pairA03.first).ordinal()]) {
            case 1:
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(0, this.A0a.getToolbarHeight(), 0, 0);
                if (!this.A0D) {
                    AbstractC8385M3.A0L(this.A01);
                    RelativeLayout relativeLayout = this.A01;
                    String[] strArr = A0c;
                    if (strArr[6].charAt(22) == strArr[1].charAt(22)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0c;
                    strArr2[0] = "NCG6dD1sAPFbWTySRxInyY8ppXyMF33j";
                    strArr2[2] = "WdNFAV1bp8QAHjjZXwWCxzFqJ2u0nxRS";
                    if (relativeLayout != null) {
                        layoutParams.addRule(2, this.A01.getId());
                    }
                    addView(this.A00, layoutParams);
                    return;
                }
                addView(new C8632Q2(this.A0L, this.A0I.A1S(), this.A0I.A1P().A0F(), A09(), this.A09, new ViewOnClickListenerC8433Mp(this)), new RelativeLayout.LayoutParams(-1, -1));
                removeView(this.A0a);
                return;
            case 2:
                if (this.A01 != null) {
                    AbstractC8385M3.A0b(this.A01);
                }
                ViewGroup.LayoutParams infoParams = new RelativeLayout.LayoutParams(-1, -1);
                addView(this.A00, infoParams);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M() {
        AbstractC8385M3.A0T(this);
        if (!this.A0J.A0N()) {
            this.A07.A0B();
        }
        this.A0a.setVisibility(0);
        this.A07.setVisibility(0);
        if (this.A01 != null) {
            RelativeLayout relativeLayout = this.A01;
            String[] strArr = A0c;
            if (strArr[6].charAt(22) == strArr[1].charAt(22)) {
                throw new RuntimeException();
            }
            A0c[3] = "XO2ZpTY6Mgvz2u";
            relativeLayout.setVisibility(0);
        }
        if (this.A06 != null && this.A0I.A1M() > 0 && this.A05 == null) {
            this.A05 = new C8337LH(this.A0I.A1M(), new C8953VE(this));
            this.A05.A07();
        }
        this.A0O.A07();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0O(int i3) {
        String strValueOf = String.valueOf(i3);
        Toast toast = this.A03;
        String strA0D = this.A0J.A0D();
        String progress = A0D(2, 6, 75);
        AbstractC8385M3.A0Z(toast, strA0D.replace(progress, strValueOf), 49, 0, A0o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0U(boolean z2, String str) {
        this.A0C = true;
        HashMap map = new HashMap();
        map.put(A0D(8, 12, 57), z2 ? A0D(79, 13, 2) : A0D(44, 12, 82));
        map.put(A0D(20, 12, 7), str);
        new C8523OH(this.A0L, this.A0R.A6p(), this.A07.getViewabilityChecker(), this.A07.getTouchDataRecorder(), this.A0M, this.A0I.A1Q(), this.A0Q).A08(this.A0I.A1U(), this.A0I.A1P().A0G().A05(), map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0V() {
        return this.A0I.A0c().equals(A0D(65, 14, 113)) || (this.A0I.A0c().equals(A0D(32, 12, 60)) && this.A0I.A1P().A0Q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A0W() {
        return this.A0Y && !this.A0F && !this.A0H && this.A0J.A07() < this.A0I.A1P().A0E().A02();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void A9q(Intent intent, Bundle bundle, C74025Q c74025q) {
        this.A04 = c74025q;
        this.A04.A0A(this.A0K);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ACz(boolean z2) {
        this.A0O.A06();
        this.A0B = true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ADN(boolean z2) {
        if ((!this.A0Y || !this.A0H) && !this.A0F) {
            boolean z3 = this.A0W.get();
            String[] strArr = A0c;
            if (strArr[6].charAt(22) == strArr[1].charAt(22)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0c;
            strArr2[0] = "5YF9hd1VnayjDYXn8X9NIXHiJcVpNWhU";
            strArr2[2] = "6mHNY01g6eF3bUPoEn1oonlPgYyDS663";
            if (z3) {
                C8337LH c8337lh = this.A0O;
                String[] strArr3 = A0c;
                if (strArr3[6].charAt(22) != strArr3[1].charAt(22)) {
                    String[] strArr4 = A0c;
                    strArr4[7] = "SY9";
                    strArr4[4] = "T1jNCZgiG5fRSAcWDF";
                    if (c8337lh.A05()) {
                        return;
                    }
                } else {
                    String[] strArr5 = A0c;
                    strArr5[7] = "0UX";
                    strArr5[4] = "cSjXeSxWsZqlnq3791";
                    if (c8337lh.A05()) {
                        return;
                    }
                }
                this.A0O.A07();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void AFx(Bundle bundle) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public String getCurrentClientToken() {
        return this.A0I.A1U();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final boolean onActivityResult(int i3, int i4, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void onDestroy() {
        this.A0P.A03();
        if (this.A04 != null) {
            this.A04.A0B(this.A0K);
        }
        if (this.A07 != null) {
            if (!TextUtils.isEmpty(this.A0I.A1U())) {
                this.A0M.A9x(this.A0I.A1U(), new C8514O8().A03(this.A07.getViewabilityChecker()).A02(this.A07.getTouchDataRecorder()).A05());
            }
            this.A07.A0C();
        }
        this.A0O.A06();
        this.A0a.setToolbarListener(null);
        this.A03 = null;
        this.A04 = null;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            ADN(false);
        } else {
            ACz(false);
        }
    }

    public void setListener(InterfaceC8409MR interfaceC8409MR) {
    }

    public void setServerSideRewardHandler(C8668Qc c8668Qc) {
        this.A08 = c8668Qc;
    }
}
