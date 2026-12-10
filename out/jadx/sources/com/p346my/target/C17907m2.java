package com.p346my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.my.target.m2 */
/* JADX INFO: loaded from: classes4.dex */
public class C17907m2 extends View {

    /* JADX INFO: renamed from: a */
    public final Rect f128518a;

    /* JADX INFO: renamed from: b */
    public final Paint f128519b;

    /* JADX INFO: renamed from: c */
    public final ColorFilter f128520c;

    /* JADX INFO: renamed from: d */
    public final float f128521d;

    /* JADX INFO: renamed from: e */
    public final int f128522e;

    /* JADX INFO: renamed from: f */
    public Bitmap f128523f;

    /* JADX INFO: renamed from: g */
    public int f128524g;

    /* JADX INFO: renamed from: h */
    public int f128525h;

    public C17907m2(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f128519b = paint;
        paint.setFilterBitmap(true);
        this.f128521d = C17881ka.m117153a();
        this.f128522e = C17881ka.m117156a(10, context);
        this.f128518a = new Rect();
        this.f128520c = new LightingColorFilter(-3355444, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m117307a(Bitmap bitmap, boolean z2) {
        int width;
        this.f128523f = bitmap;
        if (bitmap != null) {
            if (z2) {
                float f3 = this.f128521d > 1.0f ? 2.0f : 1.0f;
                this.f128525h = (int) ((bitmap.getHeight() / f3) * this.f128521d);
                width = (int) ((this.f128523f.getWidth() / f3) * this.f128521d);
            } else {
                this.f128524g = bitmap.getWidth();
                this.f128525h = this.f128523f.getHeight();
            }
            int i3 = this.f128524g;
            int i4 = this.f128522e * 2;
            setMeasuredDimension(i3 + i4, this.f128525h + i4);
            requestLayout();
        }
        width = 0;
        this.f128525h = 0;
        this.f128524g = width;
        int i5 = this.f128524g;
        int i6 = this.f128522e * 2;
        setMeasuredDimension(i5 + i6, this.f128525h + i6);
        requestLayout();
    }

    public int getPadding() {
        return this.f128522e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.f128523f;
        if (bitmap != null) {
            Rect rect = this.f128518a;
            int i3 = this.f128522e;
            rect.left = i3;
            rect.top = i3;
            rect.right = this.f128524g + i3;
            rect.bottom = this.f128525h + i3;
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.f128519b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Paint paint;
        ColorFilter colorFilter;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 3) {
                    return super.onTouchEvent(motionEvent);
                }
            } else if (motionEvent.getX() >= 0.0f && motionEvent.getX() <= getMeasuredWidth() && motionEvent.getY() >= 0.0f && motionEvent.getY() <= getMeasuredHeight()) {
                performClick();
            }
            paint = this.f128519b;
            colorFilter = null;
        } else {
            paint = this.f128519b;
            colorFilter = this.f128520c;
        }
        paint.setColorFilter(colorFilter);
        invalidate();
        return true;
    }
}
