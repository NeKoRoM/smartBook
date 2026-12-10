package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7782Bq extends C8822T7 {
    public C7782Bq(C9237Zs c9237Zs) {
        super(c9237Zs);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i3, int i4) {
        int newWidthSpec = View.MeasureSpec.getMode(i3);
        if (newWidthSpec == 1073741824) {
            i4 = i3;
        } else {
            int newWidthSpec2 = View.MeasureSpec.getMode(i4);
            if (newWidthSpec2 == 1073741824) {
                i3 = i4;
            }
        }
        super.onMeasure(i3, i4);
    }
}
