package com.p346my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;

/* JADX INFO: renamed from: com.my.target.l0 */
/* JADX INFO: loaded from: classes10.dex */
public class C17888l0 extends TextView {

    /* JADX INFO: renamed from: a */
    public final GradientDrawable f128429a;

    /* JADX INFO: renamed from: b */
    public final int f128430b;

    public C17888l0(Context context) {
        this(context, null);
    }

    public C17888l0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C17888l0(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f128429a = gradientDrawable;
        gradientDrawable.setStroke(0, -13421773);
        gradientDrawable.setColor(0);
        this.f128430b = (int) TypedValue.applyDimension(1, 2.0f, context.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: a */
    public void m117202a(int i3, int i4) {
        m117203a(i3, i4, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m117203a(int i3, int i4, int i5) {
        this.f128429a.setStroke(i3, i4);
        this.f128429a.setCornerRadius(i5);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        this.f128429a.setBounds(getPaddingLeft() - this.f128430b, getPaddingTop(), getWidth(), getHeight());
        this.f128429a.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        setMeasuredDimension(getMeasuredWidth() + (this.f128430b * 2), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        this.f128429a.setColor(i3);
        invalidate();
    }
}
