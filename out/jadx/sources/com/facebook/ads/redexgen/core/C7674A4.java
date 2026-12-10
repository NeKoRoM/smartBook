package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.A4 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7674A4 extends AbstractC8867Tq {
    public static String[] A06 = {"opNTFb7MfNeLnBf1OFt8H8u3IMVbRu1d", "IWQCWQwp5ID5RPcOdaIzYqbwlbVDrClG", "KvkPuVSJhScWrt17epNc", "F0ODCmRg5uMMagWpVfR8fmvJ1OUGt5pq", "F5r", "wG3QjEZJL94bFBL8PiZK", "A8E1xGSXICDDUeWE8x490gS0hcqgXwJC", "2T9PYA9x4VF1QbksNYikemvLXt0jGXOu"};
    public AbstractC8550Oi A00;
    public final ImageView A01;
    public final InterfaceC74085W A02;
    public final AtomicBoolean A03;
    public final AtomicBoolean A04;
    public final AtomicBoolean A05;

    public C7674A4(C9237Zs c9237Zs, InterfaceC8453N9 interfaceC8453N9, InterfaceC8208J7 interfaceC8208J7, AbstractC9379cD abstractC9379cD, C74786f c74786f, InterfaceC8409MR interfaceC8409MR) {
        super(c9237Zs, interfaceC8453N9, interfaceC8208J7, abstractC9379cD, c74786f, interfaceC8409MR);
        this.A02 = new C8862Tl(this);
        this.A04 = new AtomicBoolean(false);
        this.A03 = new AtomicBoolean(false);
        this.A05 = new AtomicBoolean(false);
        this.A01 = new ImageView(getContext());
        this.A01.setScaleType(ImageView.ScaleType.CENTER);
        this.A01.setAdjustViewBounds(true);
        new AsyncTaskC8926Un(this.A01, super.A03).A05(super.A01.A1P().A0E().A00(), super.A01.A1P().A0E().A01()).A06(new C8861Tk(this)).A07(super.A01.A1P().A0E().A07());
    }

    private AbstractC8550Oi A01(int i3) {
        if (this.A01.getParent() != null) {
            AbstractC8385M3.A0J(this.A01);
        }
        return AbstractC8551Oj.A00(new C8553Ol(super.A03, super.A04, this.A08, super.A01, this.A01, this.A0A, this.A06).A0F(this.A07.getToolbarHeight()).A0J(this.A07).A0E(i3).A0M(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (this.A04.get() && this.A03.get()) {
            A0V();
        }
    }

    private void A06(int i3) {
        AbstractC8385M3.A0J(this.A00);
        this.A00 = A01(i3);
        C71551O colors = this.A00.getColors();
        AbstractC8385M3.A0M(this, colors.A07(this.A00 != null && (this.A00.A11() || (this.A00 instanceof AbstractC8916Ud))));
        this.A07.setFullscreen(this.A00.A11());
        this.A07.A09(colors, ViewOnClickListenerC8921Ui.A08(super.A01));
        addView(this.A00, 0, AbstractC8867Tq.A0E);
        setUpFullscreenMode(this.A00 != null && this.A00.A11());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8867Tq
    public final void A0W() {
        AbstractC8385M3.A0L(this.A00);
        AbstractC8385M3.A0L(this.A07);
        this.A03.set(true);
        A05();
        int iA03 = super.A01.A1P().A0E().A03();
        if (iA03 > 0) {
            if (this.A00 != null) {
                this.A00.A0z();
            }
            A0X(iA03, new C8860Tj(this));
        } else {
            this.A05.set(true);
            AbstractC8408MQ abstractC8408MQ = this.A07;
            int unskippableSeconds = getCloseButtonStyle();
            abstractC8408MQ.setToolbarActionMode(unskippableSeconds);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8867Tq
    public final void A0Y(C74025Q c74025q) {
        c74025q.A0A(this.A02);
        int orientation = c74025q.A05().getResources().getConfiguration().orientation;
        A06(orientation);
        addView(this.A07, new FrameLayout.LayoutParams(-1, this.A07.getToolbarHeight()));
        AbstractC8385M3.A0H(this.A00);
        AbstractC8385M3.A0H(this.A07);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8867Tq
    public final boolean A0Z() {
        if (this.A00 == null) {
            return false;
        }
        AbstractC8550Oi abstractC8550Oi = this.A00;
        if (A06[4].length() != 3) {
            throw new RuntimeException();
        }
        A06[4] = "kMg";
        return abstractC8550Oi.A12(false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ACz(boolean z2) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void ADN(boolean z2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCloseButtonStyle() {
        if (this.A00 != null) {
            return this.A00.getCloseButtonStyle();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8867Tq, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!super.A01.A1P().A0P()) {
            A06(configuration.orientation);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8867Tq, com.facebook.ads.redexgen.core.InterfaceC8410MS
    public final void onDestroy() {
        if (C8187Im.A1p(super.A03)) {
            super.A03.A0A().AHC(this.A01);
        }
        if (this.A00 != null) {
            AbstractC8550Oi abstractC8550Oi = this.A00;
            String[] strArr = A06;
            if (strArr[6].charAt(10) != strArr[1].charAt(10)) {
                throw new RuntimeException();
            }
            A06[4] = "hIQ";
            abstractC8550Oi.A0v();
        }
        super.onDestroy();
    }
}
