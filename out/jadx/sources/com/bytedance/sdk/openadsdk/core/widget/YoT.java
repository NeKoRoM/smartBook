package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.p176wN.C6824tN;

/* JADX INFO: loaded from: classes11.dex */
public class YoT extends C6824tN {
    public float YFl;

    public YoT(Context context) {
        this(context, null);
    }

    public YoT(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public YoT(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.YFl = 0.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.p176wN.C6824tN, android.widget.FrameLayout, android.view.View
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
    }

    public void setRatio(float f3) {
        this.YFl = f3;
    }
}
