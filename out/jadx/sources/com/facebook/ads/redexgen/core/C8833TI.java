package com.facebook.ads.redexgen.core;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.TI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8833TI extends C8537OV {
    public final ImageView A00;
    public final C9237Zs A01;

    public C8833TI(C9237Zs c9237Zs) {
        super(c9237Zs);
        this.A01 = c9237Zs;
        this.A00 = new ImageView(c9237Zs);
        this.A00.setAdjustViewBounds(true);
        addView(this.A00, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final void A00(String str) {
        AsyncTaskC8926Un downloadImageTask = new AsyncTaskC8926Un(this.A00, this.A01);
        downloadImageTask.A04();
        downloadImageTask.A07(str);
    }
}
