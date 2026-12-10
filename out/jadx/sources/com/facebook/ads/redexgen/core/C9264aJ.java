package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aJ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9264aJ extends C72963h {
    public int A00;

    public C9264aJ(Context context) {
        super(context);
        this.A00 = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A00(int i3) {
        this.A00 = i3;
    }

    @Override // com.facebook.ads.redexgen.core.C72963h, android.view.View
    public final void onMeasure(int i3, int i4) {
        int h3 = this.A00;
        for (int i5 = 0; i5 < height; i5++) {
            View childAt = getChildAt(i5);
            int height = View.MeasureSpec.makeMeasureSpec(0, 0);
            childAt.measure(i3, height);
            int height2 = childAt.getMeasuredHeight();
            if (height2 > h3) {
                h3 = height2;
            }
        }
        int height3 = View.MeasureSpec.makeMeasureSpec(h3, 1073741824);
        super.onMeasure(i3, height3);
    }
}
