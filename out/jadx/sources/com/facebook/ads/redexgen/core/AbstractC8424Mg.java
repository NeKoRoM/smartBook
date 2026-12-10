package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mg */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8424Mg extends RelativeLayout {
    public boolean A00;
    public final C9237Zs A01;
    public final C8423Mf A02;
    public static final int A04 = (int) (AbstractC8345LP.A02 * 4.0f);
    public static final int A05 = (int) (AbstractC8345LP.A02 * 40.0f);
    public static final int A03 = (int) (AbstractC8345LP.A02 * 24.0f);

    public abstract int getMediaViewId();

    public AbstractC8424Mg(C9237Zs c9237Zs, View.OnClickListener onClickListener) {
        super(c9237Zs);
        this.A00 = true;
        this.A01 = c9237Zs;
        this.A02 = new C8423Mf(this.A01);
        this.A02.setOnClickListener(onClickListener);
    }

    public final RelativeLayout.LayoutParams A00(boolean z2, boolean z3) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A05, A03);
        layoutParams.setMargins(A04, A04, A04, A04);
        if (this.A00) {
            layoutParams.addRule(z2 ? 12 : 10);
            layoutParams.addRule(z3 ? 11 : 9);
        } else {
            int mediaViewId = getMediaViewId();
            layoutParams.addRule(z2 ? 8 : 6, mediaViewId);
            layoutParams.addRule(z3 ? 7 : 5, mediaViewId);
        }
        return layoutParams;
    }

    public void A0A() {
    }

    public void A0B() {
    }

    public void A0C() {
        AbstractC8385M3.A0J(this.A02);
        this.A02.setLayoutParams(A00(false, true));
        addView(this.A02);
    }

    public boolean A0D() {
        return true;
    }

    public boolean A0E() {
        return true;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        boolean zA0E = A0E();
        boolean newShouldLayoutButtonsRelativeToParent = this.A00;
        if (zA0E != newShouldLayoutButtonsRelativeToParent) {
            this.A00 = zA0E;
            A0C();
        }
    }
}
