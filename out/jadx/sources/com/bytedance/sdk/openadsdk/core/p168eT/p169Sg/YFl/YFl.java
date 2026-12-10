package com.bytedance.sdk.openadsdk.core.p168eT.p169Sg.YFl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class YFl extends com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl {

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl f66511Sg;
    private final com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl YFl;

    public YFl(Context context) {
        super(context);
        com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl yFl = new com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl(context);
        this.YFl = yFl;
        addView(yFl, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl yFl2 = new com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl(context);
        this.f66511Sg = yFl2;
        yFl2.setBackgroundColor(0);
        addView(yFl2, new FrameLayout.LayoutParams(-1, -1));
    }

    public com.bytedance.adsdk.ugeno.NjR.p099Sg.YFl getVideoView() {
        return this.YFl;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.f66511Sg.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f66511Sg.setOnTouchListener(onTouchListener);
    }
}
