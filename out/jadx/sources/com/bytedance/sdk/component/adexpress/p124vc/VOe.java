package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes4.dex */
public class VOe extends View {

    /* JADX INFO: renamed from: tN */
    private static int f64476tN = 50;
    private ObjectAnimator AlY;

    /* JADX INFO: renamed from: Sg */
    private int f64477Sg;
    private Paint YFl;

    public VOe(Context context) {
        this(context, null);
    }

    public VOe(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public VOe(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f64477Sg = 10;
        m57366tN();
    }

    /* JADX INFO: renamed from: tN */
    private void m57366tN() {
        Paint paint = new Paint();
        this.YFl = paint;
        paint.setAntiAlias(true);
        this.YFl.setColor(Color.parseColor("#FFFFFFFF"));
        this.YFl.setStyle(Paint.Style.STROKE);
        this.YFl.setStrokeWidth(18.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.AlY = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(200L);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57367Sg() {
        clearAnimation();
    }

    public void YFl() {
        int iMin = ((int) Math.min(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f)) - 18;
        f64476tN = iMin;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(10, iMin);
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.0f, 0.2f, 0.3f, 1.0f));
        valueAnimatorOfInt.setDuration(800L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.vc.VOe.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                VOe.this.f64477Sg = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                VOe.this.invalidate();
            }
        });
        valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.vc.VOe.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                VOe.this.AlY.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                VOe.this.setVisibility(0);
                VOe.this.setAlpha(1.0f);
            }
        });
        valueAnimatorOfInt.start();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.YFl.setShader(new LinearGradient(getMeasuredWidth() / 2, 0.0f, getMeasuredWidth() / 2, getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, this.f64477Sg, this.YFl);
    }
}
