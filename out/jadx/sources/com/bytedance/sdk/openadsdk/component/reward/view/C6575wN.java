package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.wN */
/* JADX INFO: loaded from: classes10.dex */
public class C6575wN extends com.bytedance.sdk.openadsdk.core.p176wN.AlY {
    private float YFl;

    public C6575wN(Context context) {
        this(context, null);
    }

    public C6575wN(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p176wN.AlY, android.widget.ImageView, android.view.View
    protected void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        int i5 = getLayoutParams().width;
        int i6 = getLayoutParams().height;
        float f3 = this.YFl;
        if (f3 > 0.0f) {
            if (i5 == -2) {
                size = (int) (size2 * f3);
                mode = 1073741824;
            } else if (i6 == -2) {
                size2 = (int) (size / f3);
                mode2 = 1073741824;
            }
        }
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
    }

    public void setRatio(float f3) {
        this.YFl = f3;
    }
}
