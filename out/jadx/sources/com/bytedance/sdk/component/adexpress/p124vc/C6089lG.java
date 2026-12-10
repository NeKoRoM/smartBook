package com.bytedance.sdk.component.adexpress.p124vc;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.lG */
/* JADX INFO: loaded from: classes4.dex */
public class C6089lG extends View {
    private float AlY;
    private boolean DSW;

    /* JADX INFO: renamed from: Sg */
    private Paint f64510Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private RectF f64511tN;

    /* JADX INFO: renamed from: vc */
    private int f64512vc;

    /* JADX INFO: renamed from: wN */
    private ValueAnimator f64513wN;

    public C6089lG(Context context) {
        super(context);
        this.f64512vc = 1500;
        this.YFl = context;
        Paint paint = new Paint();
        this.f64510Sg = paint;
        paint.setAntiAlias(true);
        this.f64510Sg.setStyle(Paint.Style.STROKE);
        this.f64510Sg.setStrokeWidth(10.0f);
        this.f64510Sg.setColor(Color.parseColor("#80FFFFFF"));
        this.f64511tN = new RectF();
    }

    /* JADX INFO: renamed from: Sg */
    public void m57376Sg() {
        ValueAnimator valueAnimator = this.f64513wN;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void YFl() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f64513wN = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f64512vc);
        this.f64513wN.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.vc.lG.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C6089lG.this.AlY = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C6089lG.this.requestLayout();
            }
        });
        this.f64513wN.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.DSW) {
            return;
        }
        canvas.drawArc(this.f64511tN, 270.0f, this.AlY, false, this.f64510Sg);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.f64511tN.set(5.0f, 5.0f, i3 - 5, i4 - 5);
    }

    public void setDuration(int i3) {
        this.f64512vc = i3;
    }

    /* JADX INFO: renamed from: tN */
    public void m57377tN() {
        this.DSW = true;
        invalidate();
    }
}
