package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mn */
/* JADX INFO: loaded from: classes13.dex */
public class C6038mn extends C6043vc {

    /* JADX INFO: renamed from: Ne */
    private Runnable f64325Ne;

    /* JADX INFO: renamed from: Sg */
    ObjectAnimator f64326Sg;
    ObjectAnimator YFl;
    private int aIu;
    private boolean wXo;

    public C6038mn(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH qsh) {
        super(context, dynamicRootView, qsh);
        this.aIu = 0;
        this.wXo = false;
        this.f64325Ne = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mn.1
            @Override // java.lang.Runnable
            public void run() {
                C6038mn.this.YFl();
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
        boolean z2 = i3 + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.aIu + 1)).getChildCount() <= 0;
        if (this.f64347GA.m57167nc().m57294wN().YFl() || !z2) {
            View childAt3 = z2 ? getChildAt((this.aIu + 2) % getChildCount()) : getChildAt((this.aIu + 1) % getChildCount());
            this.YFl = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (-(this.qsH + getChildAt(this.aIu).getHeight())) / 2);
            if (z2) {
                this.aIu++;
            }
            childAt = childAt3;
        } else {
            this.wXo = true;
            childAt = getChildAt(this.aIu - 1);
            this.YFl = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (this.qsH + getChildAt(this.aIu).getHeight()) / 2);
        }
        this.YFl.setInterpolator(new LinearInterpolator());
        this.YFl.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mn.2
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
            this.f64326Sg = ObjectAnimator.ofFloat(childAt, "translationY", (-(this.qsH + childAt.getHeight())) / 2, 0.0f);
        } else {
            this.f64326Sg = ObjectAnimator.ofFloat(childAt, "translationY", (this.qsH + childAt.getHeight()) / 2, 0.0f);
        }
        this.f64326Sg.setInterpolator(new LinearInterpolator());
        this.f64326Sg.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.mn.3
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
        this.f64326Sg.setDuration(500L);
        this.YFl.start();
        this.f64326Sg.start();
        if (this.wXo) {
            this.aIu--;
        } else {
            int i4 = this.aIu + 1;
            this.aIu = i4;
            this.aIu = i4 % getChildCount();
        }
        postDelayed(this.f64325Ne, 3000L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AbstractC6044wN, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.InterfaceC6029GS
    /* JADX INFO: renamed from: Sg */
    public void mo57304Sg() {
        removeCallbacks(this.f64325Ne);
        ObjectAnimator objectAnimator = this.YFl;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.YFl.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f64326Sg;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f64326Sg.cancel();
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
        postDelayed(this.f64325Ne, 2500L);
    }
}
