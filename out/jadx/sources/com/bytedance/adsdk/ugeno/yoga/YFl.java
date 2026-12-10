package com.bytedance.adsdk.ugeno.yoga;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes8.dex */
public class YFl extends ViewGroup {
    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof YFl) {
            throw null;
        }
        YoT yoTYFl = AbstractC5901GA.YFl();
        qsH.YFl(new qsH.YFl(layoutParams), yoTYFl, view);
        yoTYFl.YFl(view);
        yoTYFl.YFl((NjR) new qsH.C5906Sg());
        throw null;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof qsH.YFl;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new qsH.YFl(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new qsH.YFl(layoutParams);
    }

    public YoT getYogaNode() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }
}
