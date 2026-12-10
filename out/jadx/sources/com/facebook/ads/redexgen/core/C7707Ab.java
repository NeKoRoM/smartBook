package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ab */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7707Ab extends AbstractC8883U6 {
    public static byte[] A0W;
    public static String[] A0X = {"uwiFFMiPjkxeIpnCelDmRbiHk5Vwnfgt", "wLfFuslsjBH4uPGwj2Xycf6hIgRvR8Oe", "HvNwre", "LU1P5nNd", "IrSP0rhp", "3tH6XBAURu1AudBFEixfPGQY1Q", "mKjuxDaulnRYw", "yhw0zrPGEZfB7fyQoDKXN69L0o"};
    public static final int A0Y;
    public static final int A0Z;
    public static final int A0a;
    public static final int A0b;
    public static final int A0c;
    public static final int A0d;
    public static final int A0e;
    public static final int A0f;
    public static final int A0g;
    public static final int A0h;
    public C71551O A00;
    public C8337LH A01;
    public EnumC8684Qs A02;
    public C8440Mw A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final C9237Zs A0C;
    public final AbstractC8520OE A0D;
    public final ViewOnClickListenerC8921Ui A0E;
    public final InterfaceC8634Q4 A0F;
    public final C8666Qa A0G;
    public final C8827TC A0H;
    public final C8822T7 A0I;
    public final C76379S A0J;
    public final AbstractC8799Sj A0K;
    public final AbstractC8797Sh A0L;
    public final AbstractC8793Sd A0M;
    public final AbstractC8741Rn A0N;
    public final AbstractC8701R9 A0O;
    public final AbstractC8700R8 A0P;
    public final C8646QG A0Q;
    public final C8503Nx A0R;
    public final C8449N5 A0S;
    public final C8391M9 A0T;
    public final boolean A0U;
    public final boolean A0V;

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0W, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0W = new byte[]{82, 94, 92, Ascii.f52492US, 87, 80, 82, 84, 83, 94, 94, 90, Ascii.f52492US, 80, 85, 66, Ascii.f52492US, 88, 95, 69, 84, 67, 66, 69, 88, 69, 88, 80, 93, Ascii.f52492US, 82, 93, 88, 82, 90, 84, 85, 54, 33, 51, 37, 54, 32, 33, 32, Ascii.ESC, 50, 45, 32, 33, 43, 105, 118, 123, 122, 112};
    }

    static {
        A0A();
        A0b = (int) (AbstractC8345LP.A02 * 48.0f);
        A0Z = AbstractC72442p.A01(-1, 77);
        A0g = (int) (AbstractC8345LP.A02 * 26.0f);
        A0h = (int) (AbstractC8345LP.A02 * 12.0f);
        A0d = (int) (AbstractC8345LP.A02 * 12.0f);
        A0e = (int) (AbstractC8345LP.A02 * 44.0f);
        A0c = (int) (AbstractC8345LP.A02 * 8.0f);
        A0f = (int) (AbstractC8345LP.A02 * 16.0f);
        A0a = AbstractC72442p.A01(A0Z, 90);
        A0Y = (int) (AbstractC8345LP.A02 * 4.0f);
    }

    public C7707Ab(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, AbstractC9379cD abstractC9379cD, C74786f c74786f, InterfaceC8453N9 interfaceC8453N9, int i3, InterfaceC8409MR interfaceC8409MR, C8216JF c8216jf, int i4, int i5, int i6, boolean z2, int i7, boolean z3, boolean z4, boolean z5, InterfaceC8634Q4 interfaceC8634Q4) {
        C71551O c71551oA00;
        super(c9237Zs, interfaceC8453N9, interfaceC8208J7, abstractC9379cD, i3, z4, z5, interfaceC8409MR);
        this.A04 = false;
        this.A05 = false;
        this.A07 = false;
        this.A0O = new C7737B5(this);
        this.A0N = new C7730Ay(this);
        this.A0M = new C7727Av(this);
        this.A0P = new C7710Ae(this);
        this.A0K = new C7709Ad(this);
        this.A0L = new C7708Ac(this);
        this.A0C = c9237Zs;
        this.A0R = new C8503Nx(this.A0C, c8216jf);
        this.A0S = new C8449N5(this.A0C);
        this.A0A = i7;
        this.A0V = z3;
        this.A09 = i4;
        this.A0B = i5;
        this.A0F = interfaceC8634Q4;
        this.A08 = i6;
        this.A0U = z2;
        this.A0G = new C8666Qa(this.A0C, interfaceC8208J7, super.A05);
        if (i5 == 1) {
            c71551oA00 = super.A05.A1O().A01();
        } else {
            c71551oA00 = super.A05.A1O().A00();
        }
        this.A00 = c71551oA00;
        this.A0I = new C8822T7(this.A0C);
        this.A0I.getEventBus().A03(this.A0O, this.A0N, this.A0M, this.A0P, this.A0K, this.A0L);
        this.A0J = new C76379S(c9237Zs, interfaceC8208J7, this.A0I, abstractC9379cD.A1U());
        A09();
        this.A0I.setVideoURI(c74786f.A0S(super.A05.A1P().A0E().A08()));
        A08();
        C8340LK c8340lkA0A = super.A08.A0A(abstractC9379cD);
        this.A0C.A0G().A00(c8340lkA0A.A01);
        this.A0D = A02();
        this.A0T = new C8391M9(this.A0D, CommonGatewayClient.CODE_400, 100, 0);
        this.A0T.A3u(true, false);
        this.A0Q = new C8646QG(true);
        A0B();
        this.A0E = this.A0D.getCTAButton();
        if (c8340lkA0A.A00) {
            this.A0I.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.Pq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A17(view);
                }
            });
        }
        AbstractC8385M3.A0G(1001, this.A0E);
        A07();
        A06();
        this.A0D.bringToFront();
        if (C8187Im.A1p(this.A0C)) {
            this.A0C.A0A().AHO(this.A0I, super.A05.A1U(), true);
        }
        if (C8187Im.A1q(this.A0C)) {
            this.A0H = new C8827TC(this.A0C, interfaceC8208J7, this.A0I, super.A05.A1U(), this.A0J, null);
        } else {
            this.A0H = null;
        }
    }

    private C8917Ue A02() {
        String strA05;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (super.A05.A0c().equals(A05(37, 14, 3))) {
            strA05 = EnumC8687Qv.A04.A03();
        } else {
            strA05 = A05(0, 37, 118);
        }
        C8917Ue c8917Ue = new C8917Ue(this.A0C, A0b, super.A05.A1P().A0F().A00() == EnumC71511K.A05, getColors(), super.A05.A1P().A0G().A06(), strA05, super.A07, super.A0A, super.A0C, super.A09, super.A05);
        c8917Ue.getCTAButton().getCtaActionHelper().A04(super.A05);
        c8917Ue.getCTAButton().setCreativeAsCtaLoggingHelper(super.A08);
        AbstractC8385M3.A0G(1008, c8917Ue);
        c8917Ue.A0D(this.A0B);
        addView(c8917Ue, layoutParams);
        c8917Ue.setInfo(super.A05.A1P().A0F(), super.A05.A1P().A0G(), super.A05.A1U(), super.A05.A1S().A01(), null, null);
        return c8917Ue;
    }

    private void A06() {
        this.A0S.A06(-1, A0Z);
        this.A0S.setPadding(A0h, A0h, A0h, A0h);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, A0g);
        layoutParams.addRule(12);
        addView(this.A0S, layoutParams);
    }

    private void A07() {
        this.A0R.setPadding(A0d, A0d, A0d, A0d);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A0e, A0e);
        layoutParams.setMargins(0, AbstractC8408MQ.A00, A0c, 0);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        ViewGroup.LayoutParams videoViewParams = new RelativeLayout.LayoutParams(-1, -1);
        addView(this.A0I, videoViewParams);
        addView(this.A0R, layoutParams);
    }

    private void A08() {
        postDelayed(new C8880U3(this), C8187Im.A0N(this.A0C));
    }

    private void A09() {
        this.A0I.A0c(this.A0S);
        this.A0I.A0c(this.A0R);
        if (!TextUtils.isEmpty(super.A05.A1P().A0E().A07())) {
            C75197V c75197v = new C75197V(this.A0C);
            this.A0I.A0c(c75197v);
            c75197v.setImage(super.A05.A1P().A0E().A07());
        }
        this.A0I.A0c(new C75127L(this.A0C));
    }

    private final void A0B() {
        View expandableLayout = this.A0D.getExpandableLayout();
        if (expandableLayout != null) {
            if (this.A03 != null) {
                C8646QG c8646qg = this.A0Q;
                C8440Mw c8440Mw = this.A03;
                String[] strArr = A0X;
                if (strArr[5].length() != strArr[7].length()) {
                    throw new RuntimeException();
                }
                A0X[1] = "yPUFQNIw4jpGFPLG5nXj9YsdQuCVJrWl";
                c8646qg.A0I(c8440Mw);
            }
            C71551O c71551oA01 = super.A05.A1O().A01();
            this.A0Q.A0I(new C8438Mu(this.A0D.getCTAButton(), 300, -1, c71551oA01.A09(true)));
            Drawable drawableA08 = AbstractC8385M3.A08(A0Z, A0a, A0Y);
            Drawable endDrawable = AbstractC8385M3.A05(c71551oA01.A08(true), A0Y);
            this.A0Q.A0I(new C8441Mx(this.A0D.getCTAButton(), 300, drawableA08, endDrawable));
            this.A0Q.A0I(new C8439Mv(expandableLayout, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, false));
            this.A0Q.A9r(this.A0I);
            this.A0Q.A0H(2300);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D(C76339O c76339o) {
        if (this.A0I.getState() == EnumC8735Rh.A02 && C8187Im.A1U(this.A0C)) {
            postDelayed(new C8879U2(this, c76339o), DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A0z() {
        super.A0z();
        if (this.A01 != null) {
            C8337LH c8337lh = this.A01;
            String[] strArr = A0X;
            if (strArr[4].length() != strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0X;
            strArr2[4] = "vVds5dTr";
            strArr2[3] = "mwltsewL";
            c8337lh.A06();
        }
        if (C8187Im.A1p(this.A0C)) {
            this.A0C.A0A().AHC(this.A0I);
        }
        if (this.A0H != null) {
            this.A0H.A05();
        }
        if (this.A0I != null) {
            this.A0I.getEventBus().A04(this.A0O, this.A0N, this.A0M, this.A0P, this.A0K, this.A0L);
            AbstractC8385M3.A0H(this.A0I);
            this.A0I.A0V();
        }
        this.A0J.A0o();
        AbstractC8385M3.A0b(this.A0I, this.A0S, this.A0R);
        super.A0C.A0V();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A11() {
        this.A0C.A0E().A4b();
        this.A04 = true;
        AbstractC8385M3.A0T(this);
        AbstractC8385M3.A0H(this.A0I);
        AbstractC8385M3.A0b(this.A0I, this.A0S, this.A0R);
        Pair<EnumC8665QZ, View> pairA03 = this.A0G.A03(this.A0E);
        View view = (View) pairA03.second;
        AbstractC8385M3.A0G(IronSourceConstants.RV_API_HAS_AVAILABILITY_TRUE, view);
        switch (C8621Pr.A00[((EnumC8665QZ) pairA03.first).ordinal()]) {
            case 1:
                this.A0D.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(0, AbstractC8408MQ.A00, 0, 0);
                layoutParams.addRule(2, this.A0D.getId());
                addView(view, layoutParams);
                break;
            case 2:
                AbstractC8385M3.A0b(this.A0D);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams2.setMargins(A0f, A0f, A0f, A0f);
                addView(view, layoutParams2);
                break;
        }
        if (this.A08 == 0 && this.A0U) {
            if (this.A0V) {
                this.A0F.AHI();
            }
            this.A01 = new C8337LH(this.A0A, 100.0f, 100L, new Handler(Looper.getMainLooper()), new C8878U1(this));
            this.A01.A07();
            return;
        }
        this.A05 = true;
        this.A0F.ADa(true);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A12() {
        this.A0I.setVolume(super.A05.A1P().A0E().A09() ? 0.0f : 1.0f);
        this.A0I.A0b(EnumC8684Qs.A02, 20);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A13(boolean z2) {
        if (this.A01 != null) {
            this.A01.A06();
        }
        if (this.A0I.A0j()) {
            return;
        }
        this.A02 = this.A0I.getVideoStartReason();
        this.A06 = z2;
        this.A0I.A0e(false, 13);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A14(boolean z2) {
        if (this.A01 != null && !this.A01.A05()) {
            this.A01.A07();
        }
        if (this.A04 || this.A0I.getState() == EnumC8735Rh.A06 || this.A02 == null) {
            return;
        }
        if (!this.A06 || z2) {
            this.A0I.A0b(this.A02, 19);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final boolean A15() {
        if (this.A08 != 2 && super.A05.A1P().A0Q() && !this.A04) {
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final boolean A16() {
        return this.A04;
    }

    public final /* synthetic */ void A17(View view) {
        this.A0E.A09(A05(51, 5, 88));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6, com.facebook.ads.redexgen.core.InterfaceC8339LJ
    public final void ACa() {
        super.A0A.A4P(super.A05.A0Y());
    }

    public C71551O getColors() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public C8633Q3 getFullScreenAdStyle() {
        return new C8633Q3(true, C8633Q3.A06, super.A05.A1O().A01(), ViewOnClickListenerC8921Ui.A08(super.A05), super.A05.A1O().A01().A07(true), super.A05.A1P().A0E().A07());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public C8377Lv getTouchDataRecorder() {
        return super.A09;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        C71551O c71551oA00;
        super.onConfigurationChanged(configuration);
        if (!this.A04) {
            if (configuration.orientation == 1) {
                c71551oA00 = super.A05.A1O().A01();
            } else {
                C71421B c71421bA1O = super.A05.A1O();
                String[] strArr = A0X;
                if (strArr[4].length() != strArr[3].length()) {
                    throw new RuntimeException();
                }
                A0X[1] = "ZWQFADQdeKHmDIXasxpY6pydlWSUwrFV";
                c71551oA00 = c71421bA1O.A00();
            }
            this.A00 = c71551oA00;
            this.A0E.setViewShowsOverMedia(true);
            this.A0E.setUpButtonColors(this.A00);
            this.A0D.A0D(configuration.orientation);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        View expandableLayout = this.A0D.getExpandableLayout();
        if (expandableLayout != null && z2 && this.A03 == null) {
            this.A03 = new C8440Mw(expandableLayout, 300, expandableLayout.getHeight(), 0);
            this.A0Q.A0I(this.A03);
            this.A0Q.A0G();
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            A14(false);
        } else {
            A13(false);
        }
    }
}
