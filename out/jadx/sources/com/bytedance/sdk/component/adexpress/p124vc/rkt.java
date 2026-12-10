package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: loaded from: classes11.dex */
public class rkt extends FrameLayout {
    private AnimatorSet AlY;

    /* JADX INFO: renamed from: Sg */
    private ImageView f64534Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private VOe f64535tN;

    /* JADX INFO: renamed from: vc */
    private TextView f64536vc;

    /* JADX INFO: renamed from: wN */
    private boolean f64537wN;

    public rkt(Context context) {
        super(context);
        this.f64537wN = true;
        this.YFl = context;
        this.AlY = new AnimatorSet();
        m57385tN();
        AlY();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.rkt.1
            @Override // java.lang.Runnable
            public void run() {
                int iYFl = (int) qsH.YFl(rkt.this.YFl, 50.0f);
                int iYFl2 = (int) qsH.YFl(rkt.this.YFl, 50.0f);
                if (rkt.this.f64535tN.getMeasuredHeight() > 0) {
                    iYFl = rkt.this.f64535tN.getMeasuredHeight();
                }
                if (rkt.this.f64535tN.getMeasuredWidth() > 0) {
                    iYFl2 = rkt.this.f64535tN.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) rkt.this.f64534Sg.getLayoutParams();
                layoutParams.topMargin = ((int) ((iYFl / 2.0f) - qsH.YFl(rkt.this.getContext(), 5.0f))) + ((int) qsH.YFl(rkt.this.YFl, 40.0f));
                layoutParams.leftMargin = ((int) ((iYFl2 / 2.0f) - qsH.YFl(rkt.this.getContext(), 5.0f))) + ((int) qsH.YFl(rkt.this.YFl, 20.0f));
                layoutParams.bottomMargin = (int) (((-iYFl) / 2.0f) + qsH.YFl(rkt.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-iYFl2) / 2.0f) + qsH.YFl(rkt.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                rkt.this.f64534Sg.setLayoutParams(layoutParams);
            }
        });
    }

    private void AlY() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f64534Sg, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.vc.rkt.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (rkt.this.f64537wN) {
                    rkt.this.f64535tN.YFl();
                }
                rkt rktVar = rkt.this;
                rktVar.f64537wN = !rktVar.f64537wN;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(rkt.this.f64534Sg, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                rkt.this.f64534Sg.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f64534Sg, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.AlY.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: tN */
    private void m57385tN() {
        this.f64535tN = new VOe(this.YFl);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 50.0f), (int) qsH.YFl(this.YFl, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) qsH.YFl(this.YFl, 40.0f);
        int iYFl = (int) qsH.YFl(this.YFl, 20.0f);
        layoutParams.leftMargin = iYFl;
        layoutParams.setMarginStart(iYFl);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.f64535tN, layoutParams);
        this.f64534Sg = new ImageView(this.YFl);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 78.0f), (int) qsH.YFl(this.YFl, 78.0f));
        this.f64534Sg.setImageResource(C6133qO.AlY(this.YFl, "tt_splash_hand"));
        addView(this.f64534Sg, layoutParams2);
        TextView textView = new TextView(this.YFl);
        this.f64536vc = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) qsH.YFl(this.YFl, 10.0f);
        addView(this.f64536vc, layoutParams3);
        this.f64536vc.setVisibility(8);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57386Sg() {
        AnimatorSet animatorSet = this.AlY;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        VOe vOe = this.f64535tN;
        if (vOe != null) {
            vOe.m57367Sg();
        }
        ImageView imageView = this.f64534Sg;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void YFl() {
        this.AlY.start();
    }

    public void setGuideText(String str) {
        this.f64536vc.setVisibility(0);
        this.f64536vc.setText(str);
    }

    public void setGuideTextColor(int i3) {
        this.f64536vc.setTextColor(i3);
    }
}
