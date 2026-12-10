package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: loaded from: classes13.dex */
public class wXo extends FrameLayout {
    private ImageView AlY;
    private AnimatorSet DSW;
    private AnimatorSet NjR;

    /* JADX INFO: renamed from: Sg */
    private ImageView f64543Sg;
    private Context YFl;
    private AnimatorSet qsH;

    /* JADX INFO: renamed from: tN */
    private ImageView f64544tN;

    /* JADX INFO: renamed from: vc */
    private AnimatorSet f64545vc;

    /* JADX INFO: renamed from: wN */
    private TextView f64546wN;

    public wXo(Context context) {
        super(context);
        this.f64545vc = new AnimatorSet();
        this.DSW = new AnimatorSet();
        this.qsH = new AnimatorSet();
        this.NjR = new AnimatorSet();
        this.YFl = context;
        m57395tN();
    }

    private void AlY() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f64543Sg, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f64544tN, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f64544tN, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.AlY, "alpha", 0.0f, 1.0f);
        this.qsH.setDuration(300L);
        this.qsH.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f64543Sg, "translationX", 0.0f, qsH.YFl(getContext(), 90.0f));
        objectAnimatorOfFloat5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) qsH.YFl(getContext(), 90.0f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.vc.wXo.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wXo.this.AlY.getLayoutParams();
                layoutParams.width = num.intValue();
                wXo.this.AlY.setLayoutParams(layoutParams);
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f64544tN, "translationX", 0.0f, qsH.YFl(getContext(), 90.0f));
        objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.NjR.setDuration(1500L);
        this.NjR.playTogether(objectAnimatorOfFloat5, valueAnimatorOfInt, objectAnimatorOfFloat6);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.f64543Sg, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.AlY, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.f64544tN, "alpha", 1.0f, 0.0f);
        this.DSW.setDuration(50L);
        this.DSW.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
        this.f64545vc.playSequentially(this.qsH, this.NjR, this.DSW);
    }

    /* JADX INFO: renamed from: tN */
    private void m57395tN() {
        ImageView imageView = new ImageView(this.YFl);
        this.AlY = imageView;
        imageView.setBackgroundResource(C6133qO.AlY(this.YFl, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        layoutParams.leftMargin = (int) qsH.YFl(this.YFl, 30.0f);
        addView(this.AlY, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView2 = new ImageView(this.YFl);
        this.f64544tN = imageView2;
        imageView2.setImageResource(C6133qO.AlY(this.YFl, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 50.0f), (int) qsH.YFl(this.YFl, 50.0f));
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = (int) qsH.YFl(this.YFl, 30.0f);
        addView(this.f64544tN, layoutParams2);
        ImageView imageView3 = new ImageView(this.YFl);
        this.f64543Sg = imageView3;
        imageView3.setImageResource(C6133qO.AlY(this.YFl, "tt_splash_hand2"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) qsH.YFl(this.YFl, 80.0f), (int) qsH.YFl(this.YFl, 80.0f));
        layoutParams3.gravity = 48;
        layoutParams3.leftMargin = (int) qsH.YFl(this.YFl, 30.0f);
        addView(this.f64543Sg, layoutParams3);
        TextView textView = new TextView(this.YFl);
        this.f64546wN = textView;
        textView.setTextColor(-1);
        this.f64546wN.setSingleLine();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        addView(this.f64546wN, layoutParams4);
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.wXo.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) wXo.this.f64543Sg.getLayoutParams();
                layoutParams5.topMargin = (int) ((wXo.this.f64544tN.getMeasuredHeight() / 2.0f) - qsH.YFl(wXo.this.getContext(), 7.0f));
                int iYFl = (-wXo.this.f64544tN.getMeasuredWidth()) + ((int) qsH.YFl(wXo.this.YFl, 30.0f));
                layoutParams5.leftMargin = iYFl;
                layoutParams5.setMarginStart(iYFl);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                wXo.this.f64543Sg.setLayoutParams(layoutParams5);
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) wXo.this.AlY.getLayoutParams();
                layoutParams6.topMargin = (int) ((wXo.this.f64544tN.getMeasuredHeight() / 2.0f) - qsH.YFl(wXo.this.getContext(), 5.0f));
                layoutParams6.leftMargin = (int) ((wXo.this.f64544tN.getMeasuredWidth() / 2.0f) + ((int) qsH.YFl(wXo.this.YFl, 30.0f)));
                layoutParams5.setMarginStart(layoutParams5.leftMargin);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                wXo.this.AlY.setLayoutParams(layoutParams6);
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public void m57397Sg() {
        try {
            AnimatorSet animatorSet = this.f64545vc;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.qsH;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.NjR;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.DSW;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable unused) {
        }
    }

    public void YFl() {
        AlY();
        this.f64545vc.start();
        this.f64545vc.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.vc.wXo.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                wXo.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.wXo.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        wXo.this.f64545vc.start();
                    }
                }, 200L);
            }
        });
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
    }

    public void setGuideText(String str) {
        this.f64546wN.setText(str);
    }
}
