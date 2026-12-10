package com.bytedance.sdk.openadsdk.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.GA */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public class C6449GA extends View {

    /* JADX INFO: renamed from: Sg */
    private View f65602Sg;
    private final YFl YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.common.GA$YFl */
    /* JADX INFO: loaded from: classes14.dex */
    public interface YFl {
        View YFl(Context context);
    }

    public C6449GA(Context context, YFl yFl) {
        super(context);
        this.YFl = yFl;
        YFl();
    }

    /* JADX INFO: renamed from: Sg */
    private View m58250Sg() {
        YFl yFl;
        if (this.f65602Sg == null && (yFl = this.YFl) != null) {
            this.f65602Sg = yFl.YFl(getContext());
            YFl(this.f65602Sg, (ViewGroup) getParent());
        }
        return this.f65602Sg;
    }

    private void YFl() {
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void YFl(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        View view = this.f65602Sg;
        if (view != null) {
            view.setVisibility(i3);
            return;
        }
        super.setVisibility(i3);
        if (i3 == 0 || i3 == 4) {
            m58250Sg();
        }
    }
}
