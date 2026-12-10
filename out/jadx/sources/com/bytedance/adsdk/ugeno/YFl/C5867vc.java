package com.bytedance.adsdk.ugeno.YFl;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.YFl.vc */
/* JADX INFO: loaded from: classes10.dex */
public class C5867vc implements InterfaceC5868wN {
    private float AlY;

    /* JADX INFO: renamed from: Sg */
    private float f63610Sg;
    private View YFl;

    /* JADX INFO: renamed from: tN */
    private float f63611tN;

    public C5867vc(View view) {
        this.YFl = view;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56567Sg(float f3) {
        View view = this.YFl;
        if (view == null) {
            return;
        }
        this.f63611tN = f3;
        view.postInvalidate();
    }

    public float YFl() {
        return this.f63610Sg;
    }

    public void YFl(float f3) {
        View view = this.YFl;
        if (view == null) {
            return;
        }
        this.f63610Sg = f3;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f3);
        }
    }

    public void YFl(int i3) {
        View view = this.YFl;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i3);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i3);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.f63611tN;
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN
    public float getShine() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: tN */
    public void m56568tN(float f3) {
        View view = this.YFl;
        if (view == null) {
            return;
        }
        this.AlY = f3;
        view.postInvalidate();
    }
}
