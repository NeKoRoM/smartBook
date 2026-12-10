package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes11.dex */
public class Wwa extends View {
    private ValueAnimator AlY;
    private float DSW;
    private Animator.AnimatorListener NjR;

    /* JADX INFO: renamed from: Sg */
    private float f64478Sg;
    private float YFl;

    /* JADX INFO: renamed from: nc */
    private int f64479nc;
    private float qsH;

    /* JADX INFO: renamed from: tN */
    private ValueAnimator f64480tN;

    /* JADX INFO: renamed from: vc */
    private long f64481vc;

    /* JADX INFO: renamed from: wN */
    private Paint f64482wN;

    public Wwa(Context context, int i3) {
        super(context);
        this.f64481vc = 300L;
        this.DSW = 0.0f;
        this.f64479nc = i3;
        YFl();
    }

    /* JADX INFO: renamed from: Sg */
    public void m57368Sg() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.qsH);
        this.f64480tN = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f64481vc);
        this.f64480tN.setInterpolator(new LinearInterpolator());
        this.f64480tN.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.vc.Wwa.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Wwa.this.DSW = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Wwa.this.invalidate();
            }
        });
        this.f64480tN.start();
    }

    public void YFl() {
        Paint paint = new Paint(1);
        this.f64482wN = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f64482wN.setColor(this.f64479nc);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.YFl, this.f64478Sg, this.DSW, this.f64482wN);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.YFl = i3 / 2.0f;
        this.f64478Sg = i4 / 2.0f;
        this.qsH = (float) (Math.hypot(i3, i4) / 2.0d);
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.NjR = animatorListener;
    }

    /* JADX INFO: renamed from: tN */
    public void m57369tN() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.qsH, 0.0f);
        this.AlY = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f64481vc);
        this.AlY.setInterpolator(new LinearInterpolator());
        this.AlY.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.vc.Wwa.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Wwa.this.DSW = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Wwa.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.NjR;
        if (animatorListener != null) {
            this.AlY.addListener(animatorListener);
        }
        this.AlY.start();
    }
}
