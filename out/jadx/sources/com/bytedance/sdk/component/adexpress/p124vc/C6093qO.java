package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.aIu;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.qO */
/* JADX INFO: loaded from: classes7.dex */
public class C6093qO extends LinearLayout {
    private aIu AlY;
    private YFl DSW;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private TextView f64523Sg;
    private TextView YFl;
    private JSONObject YoT;

    /* JADX INFO: renamed from: eT */
    private int f64524eT;

    /* JADX INFO: renamed from: nc */
    private int f64525nc;
    private LinearLayout qsH;

    /* JADX INFO: renamed from: tN */
    private ImageView f64526tN;

    /* JADX INFO: renamed from: vc */
    private TextView f64527vc;

    /* JADX INFO: renamed from: wN */
    private TextView f64528wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.qO$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6093qO.this.f64526tN != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new Sg(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.component.adexpress.vc.qO.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        C6093qO.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vc.qO.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                C6093qO.this.f64526tN.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                C6093qO.this.f64526tN.startAnimation(rotateAnimation);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.qO$Sg */
    /* JADX INFO: loaded from: classes10.dex */
    private static class Sg implements Interpolator {
        private Sg() {
        }

        /* synthetic */ Sg(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f3) {
            if (f3 <= 0.25f) {
                return (f3 * (-2.0f)) + 0.5f;
            }
            if (f3 <= 0.5f) {
                return (f3 * 4.0f) - 1.0f;
            }
            return f3 <= 0.75f ? (f3 * (-4.0f)) + 3.0f : (f3 * 2.0f) - 1.5f;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.qO$YFl */
    /* JADX INFO: loaded from: classes2.dex */
    public interface YFl {
    }

    public C6093qO(Context context, View view, int i3, int i4, int i5, JSONObject jSONObject) {
        super(context);
        this.NjR = i3;
        this.f64525nc = i4;
        this.f64524eT = i5;
        this.YoT = jSONObject;
        YFl(context, view);
    }

    public void YFl() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        postDelayed(new AnonymousClass1(), 500L);
    }

    protected void YFl(Context context, View view) {
        addView(view);
        this.qsH = (LinearLayout) findViewById(2097610727);
        this.f64526tN = (ImageView) findViewById(2097610725);
        this.YFl = (TextView) findViewById(2097610724);
        this.f64523Sg = (TextView) findViewById(2097610726);
        this.f64528wN = (TextView) findViewById(2097610723);
        this.f64527vc = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.qsH.setBackground(gradientDrawable);
    }

    public LinearLayout getShakeLayout() {
        return this.qsH;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.AlY == null) {
                this.AlY = new aIu(getContext().getApplicationContext(), 1);
            }
            new Object() { // from class: com.bytedance.sdk.component.adexpress.vc.qO.2
            };
            this.AlY.onResume();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        aIu aiu = this.AlY;
        if (aiu == null || !z2) {
            return;
        }
        aiu.onResume();
    }

    public void setOnShakeViewListener(YFl yFl) {
        this.DSW = yFl;
    }

    public void setShakeText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f64528wN.setText(str);
        } else {
            this.f64528wN.setVisibility(8);
            this.f64527vc.setVisibility(8);
        }
    }
}
