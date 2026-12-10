package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.C6133qO;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C6079Sg extends FrameLayout {
    private View AlY;
    private ImageView DSW;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private ObjectAnimator f64469Sg;
    private AnimatorSet YFl;

    /* JADX INFO: renamed from: nc */
    private Context f64470nc;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private boolean f64471tN;

    /* JADX INFO: renamed from: vc */
    private View f64472vc;

    /* JADX INFO: renamed from: wN */
    private View f64473wN;

    public C6079Sg(Context context, int i3, int i4) {
        super(context);
        this.f64471tN = false;
        this.YFl = new AnimatorSet();
        this.qsH = i3;
        this.NjR = i4;
        this.f64470nc = context;
        m57364tN();
        AlY();
    }

    private void AlY() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.AlY, "scaleX", 1.0f, 2.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.AlY, "scaleY", 1.0f, 2.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f64473wN, "scaleX", 1.0f, 2.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f64473wN, "scaleY", 1.0f, 2.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f64472vc, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f64472vc, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.DSW, "rotation", 0.0f, -20.0f, 0.0f);
        this.f64469Sg = objectAnimatorOfFloat7;
        objectAnimatorOfFloat7.setDuration(1000L);
        this.YFl.setDuration(1500L);
        this.YFl.setInterpolator(new AccelerateDecelerateInterpolator());
        this.YFl.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
        this.YFl.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.vc.Sg.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                C6079Sg.this.f64471tN = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (C6079Sg.this.f64471tN) {
                    return;
                }
                C6079Sg.this.f64469Sg.start();
                C6079Sg.this.YFl.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    private GradientDrawable YFl(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(1, Color.parseColor(str2));
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: tN */
    private void m57364tN() {
        View view = new View(this.f64470nc);
        this.AlY = view;
        view.setBackground(YFl("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (((double) this.qsH) * 0.45d), (int) (((double) this.NjR) * 0.45d));
        layoutParams.gravity = 17;
        this.AlY.setLayoutParams(layoutParams);
        addView(this.AlY);
        View view2 = new View(this.f64470nc);
        this.f64473wN = view2;
        view2.setBackground(YFl("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (((double) this.qsH) * 0.25d), (int) (((double) this.NjR) * 0.25d));
        layoutParams2.gravity = 17;
        this.f64473wN.setLayoutParams(layoutParams2);
        addView(this.f64473wN);
        View view3 = new View(this.f64470nc);
        this.f64472vc = view3;
        view3.setBackground(YFl("#807BBEFF", "#FF7BBEFF"));
        int i3 = this.qsH;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (((double) i3) * 0.25d), (int) (((double) i3) * 0.25d));
        layoutParams3.gravity = 17;
        this.f64472vc.setLayoutParams(layoutParams3);
        addView(this.f64472vc);
        ImageView imageView = new ImageView(this.f64470nc);
        this.DSW = imageView;
        imageView.setImageResource(C6133qO.AlY(getContext(), "tt_blue_hand"));
        this.DSW.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (((double) this.qsH) * 0.62d), (int) (((double) this.NjR) * 0.53d));
        layoutParams4.gravity = 17;
        layoutParams4.topMargin = (layoutParams4.width / 2) - 5;
        layoutParams4.leftMargin = (layoutParams4.height / 2) - 5;
        this.DSW.setLayoutParams(layoutParams4);
        addView(this.DSW);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57365Sg() {
        this.f64471tN = true;
        ObjectAnimator objectAnimator = this.f64469Sg;
        if (objectAnimator == null || this.YFl == null) {
            return;
        }
        objectAnimator.cancel();
        this.YFl.cancel();
    }

    public void YFl() {
        this.f64471tN = false;
        ObjectAnimator objectAnimator = this.f64469Sg;
        if (objectAnimator == null || this.YFl == null) {
            return;
        }
        objectAnimator.start();
        this.YFl.start();
    }
}
