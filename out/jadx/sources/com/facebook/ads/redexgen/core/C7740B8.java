package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.B8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7740B8 extends AbstractC8883U6 {
    public static final RelativeLayout.LayoutParams A07 = new RelativeLayout.LayoutParams(-1, -1);
    public C8337LH A00;
    public AbstractC8550Oi A01;
    public final int A02;
    public final ImageView A03;
    public final AbstractC8408MQ A04;
    public final InterfaceC8634Q4 A05;
    public final AtomicBoolean A06;

    public C7740B8(C9237Zs c9237Zs, InterfaceC8453N9 interfaceC8453N9, int i3, InterfaceC8208J7 interfaceC8208J7, AbstractC9379cD abstractC9379cD, InterfaceC8409MR interfaceC8409MR, FullScreenAdToolbar fullScreenAdToolbar, boolean z2, boolean z3, InterfaceC8634Q4 interfaceC8634Q4, int i4) {
        super(c9237Zs, interfaceC8453N9, interfaceC8208J7, abstractC9379cD, i3, z2, z3, interfaceC8409MR);
        this.A06 = new AtomicBoolean(false);
        this.A02 = i4;
        this.A05 = interfaceC8634Q4;
        this.A03 = new ImageView(getContext());
        this.A04 = fullScreenAdToolbar;
        this.A03.setScaleType(ImageView.ScaleType.CENTER);
        this.A03.setAdjustViewBounds(true);
        new AsyncTaskC8926Un(this.A03, c9237Zs).A05(abstractC9379cD.A1P().A0E().A00(), abstractC9379cD.A1P().A0E().A01()).A06(new C8882U5(this)).A07(abstractC9379cD.A1P().A0E().A07());
        A05(c9237Zs.getResources().getConfiguration().orientation);
    }

    private AbstractC8550Oi A01(int i3) {
        if (this.A03.getParent() != null) {
            AbstractC8385M3.A0J(this.A03);
        }
        return AbstractC8551Oj.A00(new C8553Ol(super.A06, this.A07, this.A0A, super.A05, this.A03, this.A0C, this.A09).A0F(this.A04.getToolbarHeight()).A0J(this.A04).A0E(i3).A0L(i3 != 2).A0M(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (this.A06.get()) {
            A10();
        }
    }

    private void A05(int i3) {
        AbstractC8385M3.A0J(this.A01);
        this.A01 = A01(i3);
        addView(this.A01, 0, A07);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A0z() {
        if (C8187Im.A1p(super.A06)) {
            super.A06.A0A().AHC(this.A03);
        }
        if (this.A01 != null) {
            this.A01.A0v();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A11() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A12() {
        if (this.A02 > 0) {
            this.A00 = new C8337LH(this.A02, 100.0f, 100L, new Handler(Looper.getMainLooper()), new C8881U4(this));
            this.A00.A07();
        } else {
            this.A05.ADa(false);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A13(boolean z2) {
        if (this.A00 != null && this.A00.A05()) {
            this.A00.A06();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final void A14(boolean z2) {
        if (this.A00 != null && !this.A00.A04()) {
            this.A00.A07();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final boolean A15() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public final boolean A16() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6
    public C8633Q3 getFullScreenAdStyle() {
        C71551O colors = this.A01.getColors();
        return new C8633Q3(this.A01.A11(), C8633Q3.A07, colors, ViewOnClickListenerC8921Ui.A08(super.A05), colors.A07(this.A01.A11() || (this.A01 instanceof AbstractC8916Ud)), null);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8883U6, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!super.A05.A1P().A0P()) {
            A05(configuration.orientation);
        }
    }
}
