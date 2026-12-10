package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.QE */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8644QE {
    public final int[] A00(View view, int i3, int i4) {
        C73654p c73654p = (C73654p) view.getLayoutParams();
        int childHeightSpec = ViewGroup.getChildMeasureSpec(i3, view.getPaddingLeft() + view.getPaddingRight(), c73654p.width);
        int childWidthSpec = view.getPaddingTop();
        view.measure(childHeightSpec, ViewGroup.getChildMeasureSpec(i4, childWidthSpec + view.getPaddingBottom(), c73654p.height));
        int childWidthSpec2 = view.getMeasuredWidth();
        int childWidthSpec3 = view.getMeasuredHeight();
        return new int[]{childWidthSpec2 + c73654p.leftMargin + c73654p.rightMargin, childWidthSpec3 + c73654p.bottomMargin + c73654p.topMargin};
    }
}
