package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.tN */
/* JADX INFO: loaded from: classes9.dex */
public class C6042tN extends C6043vc {

    /* JADX INFO: renamed from: Ne */
    private Runnable f64331Ne;

    /* JADX INFO: renamed from: Sg */
    ObjectAnimator f64332Sg;
    ObjectAnimator YFl;
    private int aIu;
    private boolean wXo;

    public C6042tN(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        this.aIu = 0;
        this.wXo = false;
        this.f64331Ne = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.tN.1
            @Override // java.lang.Runnable
            public void run() {
                C6042tN.this.YFl();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void YFl() {
        final View childAt;
        final View childAt2 = getChildAt(this.aIu);
        int i3 = this.aIu;
        if (i3 == 0) {
            this.wXo = false;
        }
        if (i3 + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.aIu + 1)).getChildCount() <= 0) {
            this.wXo = true;
            childAt = getChildAt(this.aIu - 1);
            this.YFl = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (this.DSW + getChildAt(this.aIu).getWidth()) / 2);
        } else {
            childAt = getChildAt(this.aIu + 1);
            this.YFl = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (-(this.DSW + getChildAt(this.aIu).getWidth())) / 2);
        }
        this.YFl.setInterpolator(new LinearInterpolator());
        this.YFl.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.tN.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        if (this.wXo) {
            this.f64332Sg = ObjectAnimator.ofFloat(childAt, "translationX", (-(this.DSW + childAt.getWidth())) / 2, 0.0f);
        } else {
            this.f64332Sg = ObjectAnimator.ofFloat(childAt, "translationX", (this.DSW + childAt.getWidth()) / 2, 0.0f);
        }
        this.f64332Sg.setInterpolator(new LinearInterpolator());
        this.f64332Sg.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.tN.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt.setVisibility(0);
            }
        });
        this.YFl.setDuration(500L);
        this.f64332Sg.setDuration(500L);
        this.YFl.start();
        this.f64332Sg.start();
        if (this.wXo) {
            this.aIu--;
        } else {
            this.aIu++;
        }
        postDelayed(this.f64331Ne, 2000L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC6029GS
    /* JADX INFO: renamed from: Sg */
    public void mo57304Sg() {
        removeCallbacks(this.f64331Ne);
        ObjectAnimator objectAnimator = this.YFl;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.YFl.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f64332Sg;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f64332Sg.cancel();
        }
        super.mo57304Sg();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6043vc, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.qsH - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i3 != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.f64331Ne, 2500L);
    }
}
