package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VJ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8958VJ extends AbstractC8424Mg {
    public C76379S A00;
    public boolean A01;
    public boolean A02;
    public final ViewGroup A03;
    public final C74786f A04;
    public final InterfaceC8208J7 A05;
    public final C8822T7 A06;
    public final AbstractC8799Sj A07;
    public final AbstractC8797Sh A08;
    public final C8580PC A09;
    public final ViewOnClickListenerC8519OD A0A;
    public final C8503Nx A0B;
    public final AbstractC8737Rj A0C;
    public final C8738Rk A0D;

    public C8958VJ(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, C74786f c74786f, C8216JF c8216jf, View.OnClickListener onClickListener) {
        super(c9237Zs, onClickListener);
        this.A02 = false;
        this.A01 = false;
        this.A07 = new C7785Bt(this);
        this.A08 = new C7784Bs(this);
        this.A05 = interfaceC8208J7;
        this.A04 = c74786f;
        this.A0C = A00();
        this.A0D = A07();
        this.A03 = new FrameLayout(c9237Zs);
        addView(this.A03, new RelativeLayout.LayoutParams(-1, -1));
        this.A06 = A01(c8216jf);
        this.A0A = A04();
        this.A09 = A03();
        this.A0B = A06(c8216jf);
        A0C();
    }

    private C8960VL A00() {
        return new C8960VL(this);
    }

    private C8822T7 A01(C8216JF c8216jf) {
        C8822T7 c8822t7 = new C8822T7(super.A01);
        AbstractC8385M3.A0K(c8822t7);
        c8822t7.setFunnelLoggingHandler(c8216jf);
        c8822t7.getEventBus().A03(this.A07, this.A08);
        if (C8187Im.A1O(super.A01)) {
            c8822t7.setVolume(0.0f);
        }
        if (!C8187Im.A1J(super.A01)) {
            c8822t7.setOnClickListener(new ViewOnClickListenerC8426Mi(this));
        }
        RelativeLayout.LayoutParams videoLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        videoLayoutParams.addRule(13);
        addView(c8822t7, videoLayoutParams);
        return c8822t7;
    }

    private C8580PC A03() {
        C8580PC c8580pc = new C8580PC(super.A01);
        c8580pc.setTextColor(-1);
        AbstractC8385M3.A0Y(c8580pc, false, 12);
        c8580pc.setGravity(17);
        this.A06.A0c(c8580pc);
        return c8580pc;
    }

    private ViewOnClickListenerC8519OD A04() {
        ViewOnClickListenerC8519OD viewOnClickListenerC8519OD = new ViewOnClickListenerC8519OD(super.A01);
        this.A06.A0c(viewOnClickListenerC8519OD);
        return viewOnClickListenerC8519OD;
    }

    private C8503Nx A06(C8216JF c8216jf) {
        C8503Nx c8503Nx = new C8503Nx(super.A01, c8216jf, true);
        c8503Nx.setBackgroundPaintColor(855638016);
        this.A06.A0c(c8503Nx);
        return c8503Nx;
    }

    private C8738Rk A07() {
        return new C8738Rk(this, 50, true, new WeakReference(this.A0C), super.A01);
    }

    private void A08() {
        if (getVisibility() == 0 && this.A01 && hasWindowFocus()) {
            this.A0D.A0U();
        } else {
            this.A0D.A0V();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8424Mg
    public final void A0A() {
        this.A0D.A0V();
        this.A06.getEventBus().A04(this.A07, this.A08);
        this.A06.A0V();
        AbstractC8385M3.A0J(this.A06);
        if (this.A00 != null) {
            this.A00.A0o();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8424Mg
    public final void A0B() {
        this.A0B.A09();
        this.A02 = true;
        this.A0D.A0U();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8424Mg
    public final void A0C() {
        super.A0C();
        if (C8187Im.A1P(super.A01)) {
            AbstractC8385M3.A0J(this.A0A);
            this.A0A.setLayoutParams(A00(true, false));
            addView(this.A0A);
        }
        if (C8187Im.A1L(super.A01)) {
            AbstractC8385M3.A0J(this.A09);
            this.A09.setLayoutParams(A00(true, true));
            addView(this.A09);
        }
        if (C8187Im.A1N(super.A01)) {
            AbstractC8385M3.A0J(this.A0B);
            this.A0B.setLayoutParams(A00(false, false));
            addView(this.A0B);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8424Mg
    public final boolean A0D() {
        return this.A06.A0h();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8424Mg
    public final boolean A0E() {
        if (getMeasuredWidth() <= 0 || this.A06.getMeasuredWidth() <= 0) {
            return true;
        }
        int measuredWidth = (int) (((double) (getMeasuredWidth() - this.A06.getMeasuredWidth())) / 2.0d);
        int i3 = AbstractC8424Mg.A05;
        int widthGap = AbstractC8424Mg.A04;
        return measuredWidth > i3 + (widthGap * 2);
    }

    public final C8958VJ A0F(String str, String str2, String str3, String str4, String str5) {
        this.A06.setVideoURI(this.A04.A0S(str2));
        this.A00 = new C76379S(super.A01, this.A05, this.A06, str);
        if (str3 != null && !TextUtils.isEmpty(str3)) {
            new AsyncTaskC8926Un(this.A03, super.A01).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new C8959VK(this)).A07(str3);
        }
        if (str5 != null) {
            this.A0A.setPlayAccessibilityLabel(str4);
        }
        if (str5 != null) {
            this.A0A.setPauseAccessibilityLabel(str5);
        }
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8424Mg
    public int getMediaViewId() {
        return this.A06.getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A01 = true;
        A08();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A01 = false;
        A08();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        A08();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        A08();
    }
}
