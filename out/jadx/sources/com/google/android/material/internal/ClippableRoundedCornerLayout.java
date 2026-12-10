package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class ClippableRoundedCornerLayout extends FrameLayout {

    /* JADX INFO: renamed from: b */
    private Path f83567b;

    /* JADX INFO: renamed from: c */
    private float f83568c;

    public ClippableRoundedCornerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public void m76778a() {
        this.f83567b = null;
        this.f83568c = 0.0f;
        invalidate();
    }

    /* JADX INFO: renamed from: b */
    public void m76779b(float f3, float f4, float f5, float f6, float f7) {
        m76781d(new RectF(f3, f4, f5, f6), f7);
    }

    /* JADX INFO: renamed from: c */
    public void m76780c(Rect rect, float f3) {
        m76779b(rect.left, rect.top, rect.right, rect.bottom, f3);
    }

    /* JADX INFO: renamed from: d */
    public void m76781d(RectF rectF, float f3) {
        if (this.f83567b == null) {
            this.f83567b = new Path();
        }
        this.f83568c = f3;
        this.f83567b.reset();
        this.f83567b.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        this.f83567b.close();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f83567b == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f83567b);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: e */
    public void m76782e(float f3) {
        m76779b(getLeft(), getTop(), getRight(), getBottom(), f3);
    }

    public float getCornerRadius() {
        return this.f83568c;
    }
}
