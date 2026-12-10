package com.bytedance.sdk.openadsdk.p188tN;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.eT */
/* JADX INFO: loaded from: classes11.dex */
public class C6944eT extends View {
    private final int YFl;

    public C6944eT(Context context) {
        this(context, Color.parseColor("#25000000"));
    }

    public C6944eT(Context context, int i3) {
        super(context);
        setBackgroundColor(i3);
        this.YFl = C6957GS.m60090tN(getContext(), 0.66f);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        setMeasuredDimension(getMeasuredWidth(), this.YFl);
    }
}
