package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.VM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8961VM extends AbstractC8424Mg {
    public final C8511O5 A00;

    public C8961VM(C9237Zs c9237Zs, View.OnClickListener onClickListener) {
        super(c9237Zs, onClickListener);
        this.A00 = new C8511O5(c9237Zs);
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
    }

    public final C8961VM A0F(String str) {
        new AsyncTaskC8926Un(this.A00, this.A01).A05(this.A00.getHeight(), this.A00.getWidth()).A06(new C8962VN(this)).A07(str);
        A0C();
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8424Mg
    public int getMediaViewId() {
        return this.A00.getId();
    }
}
