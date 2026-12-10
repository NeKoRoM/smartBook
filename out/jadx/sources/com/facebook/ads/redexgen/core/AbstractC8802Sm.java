package com.facebook.ads.redexgen.core;

import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Sm */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8802Sm extends RelativeLayout implements InterfaceC8685Qt {
    public C8822T7 A00;

    public AbstractC8802Sm(C9237Zs c9237Zs) {
        super(c9237Zs);
    }

    public AbstractC8802Sm(C9237Zs c9237Zs, AttributeSet attributeSet, int i3) {
        super(c9237Zs, attributeSet, i3);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void A9r(C8822T7 c8822t7) {
        this.A00 = c8822t7;
        A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8685Qt
    public final void AHD(C8822T7 c8822t7) {
        A08();
        this.A00 = null;
    }

    public C8822T7 getVideoView() {
        return this.A00;
    }
}
