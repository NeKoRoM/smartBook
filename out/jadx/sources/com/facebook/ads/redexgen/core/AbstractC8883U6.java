package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.U6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8883U6 extends RelativeLayout implements InterfaceC8339LJ {
    public boolean A00;
    public final int A01;
    public final AbstractC8737Rj A02;
    public final boolean A03;
    public final boolean A04;
    public final AbstractC9379cD A05;
    public final C9237Zs A06;
    public final InterfaceC8208J7 A07;
    public final C8341LL A08;
    public final C8377Lv A09;
    public final InterfaceC8409MR A0A;
    public final InterfaceC8453N9 A0B;
    public final C8738Rk A0C;

    public abstract void A11();

    public abstract void A12();

    public abstract void A13(boolean z2);

    public abstract void A14(boolean z2);

    public abstract boolean A15();

    public abstract boolean A16();

    public abstract C8633Q3 getFullScreenAdStyle();

    public AbstractC8883U6(C9237Zs c9237Zs, InterfaceC8453N9 interfaceC8453N9, InterfaceC8208J7 interfaceC8208J7, AbstractC9379cD abstractC9379cD, int i3, boolean z2, boolean z3, InterfaceC8409MR interfaceC8409MR) {
        super(c9237Zs);
        this.A09 = new C8377Lv();
        this.A00 = false;
        this.A02 = new C8884U7(this);
        this.A01 = i3;
        this.A06 = c9237Zs;
        this.A04 = z2;
        this.A03 = z3;
        this.A0A = interfaceC8409MR;
        this.A0B = interfaceC8453N9;
        this.A05 = abstractC9379cD;
        this.A07 = interfaceC8208J7;
        this.A0C = new C8738Rk(this, 1, new WeakReference(this.A02), c9237Zs);
        this.A0C.A0W(abstractC9379cD.A0O());
        this.A0C.A0X(abstractC9379cD.A0P());
        this.A08 = C8341LL.A01(this.A06, this.A05, this);
    }

    public void A0z() {
        this.A08.A0B();
    }

    public final void A10() {
        if (!this.A00) {
            this.A0C.A0U();
            this.A00 = true;
        }
    }

    public void ACa() {
        this.A0A.A4P(this.A05.A0Y());
    }

    public AbstractC9379cD getAdDataBundle() {
        return this.A05;
    }

    public C8738Rk getAdViewabilityChecker() {
        return this.A0C;
    }

    public C8377Lv getTouchDataRecorder() {
        return this.A09;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
