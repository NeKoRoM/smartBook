package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.EH */
/* JADX INFO: loaded from: classes11.dex */
public class C6076EH extends FrameLayout {
    private AnimatorSet AlY;

    /* JADX INFO: renamed from: Sg */
    private ImageView f64449Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private VOe f64450tN;

    /* JADX INFO: renamed from: wN */
    private boolean f64451wN;

    public C6076EH(Context context) {
        super(context);
        this.f64451wN = true;
        this.YFl = context;
        this.AlY = new AnimatorSet();
        m57355tN();
        AlY();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.EH.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) C6076EH.this.f64449Sg.getLayoutParams();
                layoutParams.topMargin = (int) ((C6076EH.this.f64450tN.getMeasuredHeight() / 2.0f) - qsH.YFl(C6076EH.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((C6076EH.this.f64450tN.getMeasuredWidth() / 2.0f) - qsH.YFl(C6076EH.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-C6076EH.this.f64450tN.getMeasuredHeight()) / 2.0f) + qsH.YFl(C6076EH.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-C6076EH.this.f64450tN.getMeasuredWidth()) / 2.0f) + qsH.YFl(C6076EH.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                C6076EH.this.f64449Sg.setLayoutParams(layoutParams);
            }
        });
    }

    private void AlY() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f64449Sg, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.vc.EH.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (C6076EH.this.f64451wN) {
                    C6076EH.this.f64450tN.YFl();
                }
                C6076EH c6076eh = C6076EH.this;
                c6076eh.f64451wN = !c6076eh.f64451wN;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(C6076EH.this.f64449Sg, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.start();
                C6076EH.this.f64449Sg.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f64449Sg, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(800L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.AlY.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: tN */
    private void m57355tN() {
        this.f64450tN = new VOe(this.YFl);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 40.0f), (int) qsH.YFl(this.YFl, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.f64450tN, layoutParams);
        this.f64449Sg = new ImageView(this.YFl);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 62.0f), (int) qsH.YFl(this.YFl, 62.0f));
        layoutParams2.gravity = 16;
        this.f64449Sg.setImageResource(C6133qO.AlY(this.YFl, "tt_splash_hand"));
        addView(this.f64449Sg, layoutParams2);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57357Sg() {
        AnimatorSet animatorSet = this.AlY;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        VOe vOe = this.f64450tN;
        if (vOe != null) {
            vOe.m57367Sg();
        }
        ImageView imageView = this.f64449Sg;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void YFl() {
        this.AlY.start();
    }
}
