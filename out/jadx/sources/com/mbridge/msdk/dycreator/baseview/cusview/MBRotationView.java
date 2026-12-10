package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class MBRotationView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    Runnable f122325a;

    /* JADX INFO: renamed from: b */
    private Camera f122326b;

    /* JADX INFO: renamed from: c */
    private Matrix f122327c;

    /* JADX INFO: renamed from: d */
    private int f122328d;

    /* JADX INFO: renamed from: e */
    private int f122329e;

    /* JADX INFO: renamed from: f */
    private int f122330f;

    /* JADX INFO: renamed from: g */
    private int f122331g;

    /* JADX INFO: renamed from: h */
    private int f122332h;

    /* JADX INFO: renamed from: i */
    private int f122333i;

    /* JADX INFO: renamed from: j */
    private int f122334j;

    /* JADX INFO: renamed from: k */
    private int f122335k;

    /* JADX INFO: renamed from: l */
    private float f122336l;

    /* JADX INFO: renamed from: m */
    private float f122337m;

    /* JADX INFO: renamed from: n */
    private boolean f122338n;

    /* JADX INFO: renamed from: o */
    private boolean f122339o;

    /* JADX INFO: renamed from: p */
    private boolean f122340p;

    public MBRotationView(Context context) {
        super(context);
        this.f122330f = 40;
        this.f122331g = 20;
        this.f122332h = 0;
        this.f122333i = 0;
        this.f122335k = 0;
        this.f122336l = 0.5f;
        this.f122337m = 0.9f;
        this.f122338n = true;
        this.f122339o = false;
        this.f122340p = false;
        this.f122325a = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.m111749a(MBRotationView.this);
            }
        };
        m111746a();
    }

    public MBRotationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f122330f = 40;
        this.f122331g = 20;
        this.f122332h = 0;
        this.f122333i = 0;
        this.f122335k = 0;
        this.f122336l = 0.5f;
        this.f122337m = 0.9f;
        this.f122338n = true;
        this.f122339o = false;
        this.f122340p = false;
        this.f122325a = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.m111749a(MBRotationView.this);
            }
        };
        m111746a();
    }

    public MBRotationView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122330f = 40;
        this.f122331g = 20;
        this.f122332h = 0;
        this.f122333i = 0;
        this.f122335k = 0;
        this.f122336l = 0.5f;
        this.f122337m = 0.9f;
        this.f122338n = true;
        this.f122339o = false;
        this.f122340p = false;
        this.f122325a = new Runnable() { // from class: com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView.1
            @Override // java.lang.Runnable
            public void run() {
                MBRotationView.m111749a(MBRotationView.this);
            }
        };
        m111746a();
    }

    /* JADX INFO: renamed from: a */
    private int m111745a(int i3) {
        int i4;
        int i5;
        int i6;
        if (i3 == 0) {
            i4 = this.f122340p ? this.f122333i - 2 : this.f122333i + 2;
        } else if (i3 != 1) {
            if (i3 != 2) {
                i4 = i3 != 3 ? 0 : this.f122333i;
            } else if (this.f122340p) {
                i5 = this.f122333i;
                i4 = i5 - 1;
            } else {
                i6 = this.f122333i;
                i4 = i6 + 1;
            }
        } else if (this.f122340p) {
            i6 = this.f122333i;
            i4 = i6 + 1;
        } else {
            i5 = this.f122333i;
            i4 = i5 - 1;
        }
        int childCount = i4 % getChildCount();
        return childCount >= 0 ? childCount : childCount + getChildCount();
    }

    /* JADX INFO: renamed from: a */
    private void m111746a() {
        this.f122326b = new Camera();
        this.f122327c = new Matrix();
        setWillNotDraw(false);
    }

    /* JADX INFO: renamed from: a */
    private void m111747a(int i3, int i4, int i5) {
        float f3 = (-i3) / 2.0f;
        if (i5 == 0) {
            this.f122326b.translate(0.0f, f3, 0.0f);
            float f4 = -i4;
            this.f122326b.rotateX(f4);
            this.f122326b.translate(0.0f, f3, 0.0f);
            this.f122326b.translate(0.0f, f3, 0.0f);
            this.f122326b.rotateX(f4);
            this.f122326b.translate(0.0f, f3, 0.0f);
            return;
        }
        if (i5 == 1) {
            this.f122326b.translate(0.0f, f3, 0.0f);
            this.f122326b.rotateX(i4);
            this.f122326b.translate(0.0f, f3, 0.0f);
        } else if (i5 != 2) {
            if (i5 != 3) {
                return;
            }
            this.f122326b.rotateX(0.0f);
        } else {
            this.f122326b.translate(0.0f, f3, 0.0f);
            this.f122326b.rotateX(-i4);
            this.f122326b.translate(0.0f, f3, 0.0f);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111748a(Canvas canvas, int i3, int i4, int i5) {
        canvas.save();
        this.f122326b.save();
        this.f122327c.reset();
        float f3 = i3;
        this.f122326b.translate(0.0f, f3, 0.0f);
        this.f122326b.rotateX(this.f122332h);
        this.f122326b.translate(0.0f, f3, 0.0f);
        if (i3 == 0) {
            if (this.f122340p) {
                m111747a(this.f122328d, this.f122330f, i5);
            } else {
                m111747a(-this.f122328d, -this.f122330f, i5);
            }
        } else if (i3 > 0) {
            m111747a(this.f122328d, this.f122330f, i5);
        } else if (i3 < 0) {
            m111747a(-this.f122328d, -this.f122330f, i5);
        }
        this.f122326b.getMatrix(this.f122327c);
        this.f122326b.restore();
        this.f122327c.preTranslate((-getWidth()) / 2, -i4);
        this.f122327c.postTranslate(getWidth() / 2, i4);
        canvas.concat(this.f122327c);
        View childAt = getChildAt(m111745a(i5));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111749a(MBRotationView mBRotationView) {
        if (mBRotationView.getChildCount() == 0) {
            return;
        }
        int i3 = mBRotationView.f122332h - 1;
        mBRotationView.f122332h = i3;
        int i4 = mBRotationView.f122333i;
        mBRotationView.f122334j = i4;
        int i5 = mBRotationView.f122330f;
        int i6 = i4 - (i3 / i5);
        int i7 = i3 % i5;
        mBRotationView.f122332h = i7;
        mBRotationView.f122333i = i6;
        int iM111745a = Math.abs(i7) > mBRotationView.f122330f / 2 ? mBRotationView.m111745a(2) : mBRotationView.m111745a(3);
        if (mBRotationView.f122335k != iM111745a) {
            mBRotationView.f122335k = iM111745a;
        }
        mBRotationView.invalidate();
        if (mBRotationView.f122338n) {
            mBRotationView.postDelayed(mBRotationView.f122325a, 1000 / mBRotationView.f122331g);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m111750b(int i3, int i4, int i5) {
        if (i5 == 0) {
            float f3 = (-i3) / 2;
            this.f122326b.translate(f3, 0.0f, 0.0f);
            float f4 = -i4;
            this.f122326b.rotateY(f4);
            this.f122326b.translate(f3, 0.0f, 0.0f);
            this.f122326b.translate(f3, 0.0f, 0.0f);
            this.f122326b.rotateY(f4);
            this.f122326b.translate(f3, 0.0f, 0.0f);
            return;
        }
        if (i5 == 1) {
            float f5 = i3 / 2;
            this.f122326b.translate(f5, 0.0f, 0.0f);
            this.f122326b.rotateY(i4);
            this.f122326b.translate(f5, 0.0f, 0.0f);
            return;
        }
        if (i5 != 2) {
            if (i5 != 3) {
                return;
            }
            this.f122326b.rotateY(0.0f);
        } else {
            float f6 = (-i3) / 2;
            this.f122326b.translate(f6, 0.0f, 0.0f);
            this.f122326b.rotateY(-i4);
            this.f122326b.translate(f6, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m111751b(Canvas canvas, int i3, int i4, int i5) {
        canvas.save();
        this.f122326b.save();
        this.f122327c.reset();
        float f3 = i3;
        this.f122326b.translate(f3, 0.0f, 0.0f);
        this.f122326b.rotateY(this.f122332h);
        this.f122326b.translate(f3, 0.0f, 0.0f);
        if (i3 == 0) {
            if (this.f122340p) {
                m111750b(this.f122329e, this.f122330f, i5);
            } else {
                m111750b(-this.f122329e, -this.f122330f, i5);
            }
        } else if (i3 > 0) {
            m111750b(this.f122329e, this.f122330f, i5);
        } else if (i3 < 0) {
            m111750b(-this.f122329e, -this.f122330f, i5);
        }
        this.f122326b.getMatrix(this.f122327c);
        this.f122326b.restore();
        this.f122327c.preTranslate(-i4, (-getHeight()) / 2);
        this.f122327c.postTranslate(i4, getHeight() / 2);
        canvas.concat(this.f122327c);
        View childAt = getChildAt(m111745a(i5));
        if (childAt != null) {
            drawChild(canvas, childAt, 0L);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (getChildCount() == 0) {
            return;
        }
        if (this.f122339o) {
            int height = getHeight() / 2;
            int i3 = ((this.f122332h * this.f122328d) / 2) / this.f122330f;
            m111748a(canvas, i3, height, 0);
            m111748a(canvas, i3, height, 1);
            if (Math.abs(this.f122332h) > this.f122330f / 2) {
                m111748a(canvas, i3, height, 3);
                m111748a(canvas, i3, height, 2);
                return;
            } else {
                m111748a(canvas, i3, height, 2);
                m111748a(canvas, i3, height, 3);
                return;
            }
        }
        int width = getWidth() / 2;
        int i4 = ((this.f122332h * this.f122329e) / 2) / this.f122330f;
        m111751b(canvas, i4, width, 0);
        m111751b(canvas, i4, width, 1);
        if (Math.abs(this.f122332h) > this.f122330f / 2) {
            m111751b(canvas, i4, width, 3);
            m111751b(canvas, i4, width, 2);
        } else {
            m111751b(canvas, i4, width, 2);
            m111751b(canvas, i4, width, 3);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int i7 = i5 - i3;
        float f3 = i7;
        float f4 = this.f122336l;
        int i8 = (int) (((1.0f - f4) * f3) / 2.0f);
        int i9 = i6 - i4;
        float f5 = i9;
        float f6 = this.f122337m;
        int i10 = (int) (((1.0f - f6) * f5) / 2.0f);
        this.f122328d = (int) (f5 * f6);
        this.f122329e = (int) (f3 * f4);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            childAt.layout(i8, i10, i7 - i8, i9 - i10);
            childAt.setClickable(true);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = this.f122329e;
            if (i12 != i13) {
                layoutParams.width = i13;
                layoutParams.height = this.f122328d;
                childAt.setLayoutParams(layoutParams);
            }
        }
    }

    public void setAutoscroll(boolean z2) {
        if (z2) {
            postDelayed(this.f122325a, 1000 / this.f122331g);
        }
        this.f122338n = z2;
    }

    public void setHeightRatio(float f3) {
        this.f122337m = f3;
    }

    public void setRotateV(boolean z2) {
        this.f122339o = z2;
        invalidate();
    }

    public void setWidthRatio(float f3) {
        this.f122336l = f3;
    }
}
