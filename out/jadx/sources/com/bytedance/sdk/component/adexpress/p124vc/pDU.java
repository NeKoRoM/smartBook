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

/* JADX INFO: loaded from: classes9.dex */
public class pDU extends FrameLayout {
    private AnimatorSet AlY;

    /* JADX INFO: renamed from: Sg */
    private ImageView f64519Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private AlY f64520tN;

    /* JADX INFO: renamed from: vc */
    private TextView f64521vc;

    /* JADX INFO: renamed from: wN */
    private boolean f64522wN;

    public pDU(Context context) {
        super(context);
        this.f64522wN = true;
        this.YFl = context;
        this.AlY = new AnimatorSet();
        m57380tN();
        AlY();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.pDU.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pDU.this.f64519Sg.getLayoutParams();
                layoutParams.topMargin = ((int) ((pDU.this.f64520tN.getMeasuredHeight() / 2.0f) - qsH.YFl(pDU.this.getContext(), 5.0f))) + ((int) qsH.YFl(pDU.this.YFl, 20.0f));
                layoutParams.leftMargin = ((int) ((pDU.this.f64520tN.getMeasuredWidth() / 2.0f) - qsH.YFl(pDU.this.getContext(), 5.0f))) + ((int) qsH.YFl(pDU.this.YFl, 20.0f));
                layoutParams.bottomMargin = (int) (((-pDU.this.f64520tN.getMeasuredHeight()) / 2.0f) + qsH.YFl(pDU.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-pDU.this.f64520tN.getMeasuredWidth()) / 2.0f) + qsH.YFl(pDU.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                pDU.this.f64519Sg.setLayoutParams(layoutParams);
            }
        });
    }

    private void AlY() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f64519Sg, "scaleX", 1.0f, 0.8f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.vc.pDU.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (pDU.this.f64522wN) {
                    pDU.this.f64520tN.YFl();
                    pDU.this.f64520tN.setAlpha(1.0f);
                } else {
                    pDU.this.f64520tN.m57351Sg();
                    pDU.this.f64520tN.setAlpha(0.0f);
                }
                pDU pdu = pDU.this;
                pdu.f64522wN = !pdu.f64522wN;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(pDU.this.f64519Sg, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                pDU.this.f64519Sg.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f64519Sg, "scaleY", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.AlY.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    /* JADX INFO: renamed from: tN */
    private void m57380tN() {
        this.f64520tN = new AlY(this.YFl);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 80.0f), (int) qsH.YFl(this.YFl, 80.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) qsH.YFl(this.YFl, 20.0f);
        int iYFl = (int) qsH.YFl(this.YFl, 20.0f);
        layoutParams.leftMargin = iYFl;
        layoutParams.setMarginStart(iYFl);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.f64520tN, layoutParams);
        this.f64520tN.YFl();
        this.f64519Sg = new ImageView(this.YFl);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 80.0f), (int) qsH.YFl(this.YFl, 80.0f));
        this.f64519Sg.setImageResource(C6133qO.AlY(this.YFl, "tt_splash_hand"));
        addView(this.f64519Sg, layoutParams2);
        TextView textView = new TextView(this.YFl);
        this.f64521vc = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) qsH.YFl(this.YFl, 10.0f);
        addView(this.f64521vc, layoutParams3);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57381Sg() {
        AnimatorSet animatorSet = this.AlY;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AlY alY = this.f64520tN;
        if (alY != null) {
            alY.m57351Sg();
        }
    }

    public void YFl() {
        this.AlY.start();
    }

    public void setGuideText(String str) {
        this.f64521vc.setText(str);
    }

    public void setGuideTextColor(int i3) {
        this.f64521vc.setTextColor(i3);
    }
}
