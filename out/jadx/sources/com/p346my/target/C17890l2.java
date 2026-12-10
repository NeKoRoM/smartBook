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

/* JADX INFO: renamed from: com.my.target.l2 */
/* JADX INFO: loaded from: classes14.dex */
public class C17890l2 extends View {

    /* JADX INFO: renamed from: a */
    public final Rect f128433a;

    /* JADX INFO: renamed from: b */
    public final Paint f128434b;

    /* JADX INFO: renamed from: c */
    public final ColorFilter f128435c;

    /* JADX INFO: renamed from: d */
    public final float f128436d;

    /* JADX INFO: renamed from: e */
    public int f128437e;

    /* JADX INFO: renamed from: f */
    public Bitmap f128438f;

    /* JADX INFO: renamed from: g */
    public int f128439g;

    /* JADX INFO: renamed from: h */
    public int f128440h;

    public C17890l2(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f128434b = paint;
        paint.setFilterBitmap(true);
        this.f128436d = C17881ka.m117153a();
        this.f128437e = C17881ka.m117156a(10, context);
        this.f128433a = new Rect();
        this.f128435c = new LightingColorFilter(-3355444, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m117207a(Bitmap bitmap, boolean z2) {
        int width;
        this.f128438f = bitmap;
        if (bitmap != null) {
            if (z2) {
                float f3 = this.f128436d > 1.0f ? 2.0f : 1.0f;
                this.f128440h = (int) ((bitmap.getHeight() / f3) * this.f128436d);
                width = (int) ((this.f128438f.getWidth() / f3) * this.f128436d);
            } else {
                this.f128439g = bitmap.getWidth();
                this.f128440h = this.f128438f.getHeight();
            }
            requestLayout();
        }
        width = 0;
        this.f128440h = 0;
        this.f128439g = width;
        requestLayout();
    }

    public int getPadding() {
        return this.f128437e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f128438f != null) {
            Rect rect = this.f128433a;
            int i3 = this.f128437e;
            rect.left = i3;
            rect.top = i3;
            rect.right = getMeasuredWidth() - this.f128437e;
            this.f128433a.bottom = getMeasuredHeight() - this.f128437e;
            canvas.drawBitmap(this.f128438f, (Rect) null, this.f128433a, this.f128434b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int i7 = this.f128437e * 2;
        int i8 = size - i7;
        int i9 = size2 - i7;
        if (this.f128438f == null || (i5 = this.f128439g) <= 0 || (i6 = this.f128440h) <= 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        float f3 = i5;
        float f4 = i6;
        float f5 = f3 / f4;
        if (mode == 1073741824 && mode2 == 1073741824) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (mode == 0 && mode2 == 0) {
            i8 = i5;
            i9 = i6;
        } else if (mode == 0) {
            i8 = (int) (i9 * f5);
        } else {
            float f6 = i8;
            if (mode2 == 0) {
                i9 = (int) (f6 / f5);
            } else {
                float f7 = f6 / f3;
                float f8 = i9;
                if (Math.min(f7, f8 / f4) != f7 || f5 <= 0.0f) {
                    i8 = (int) (f8 * f5);
                } else {
                    i9 = (int) (f6 / f5);
                }
            }
        }
        int i10 = this.f128437e * 2;
        setMeasuredDimension(i8 + i10, i9 + i10);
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
            paint = this.f128434b;
            colorFilter = null;
        } else {
            paint = this.f128434b;
            colorFilter = this.f128435c;
        }
        paint.setColorFilter(colorFilter);
        invalidate();
        return true;
    }

    public void setPadding(int i3) {
        this.f128437e = i3;
    }
}
