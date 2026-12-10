package com.flask.colorpicker.slider;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.flask.colorpicker.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsCustomSlider extends View {

    /* JADX INFO: renamed from: b */
    protected Bitmap f72603b;

    /* JADX INFO: renamed from: c */
    protected Canvas f72604c;

    /* JADX INFO: renamed from: d */
    protected Bitmap f72605d;

    /* JADX INFO: renamed from: f */
    protected Canvas f72606f;

    /* JADX INFO: renamed from: g */
    protected OnValueChangedListener f72607g;

    /* JADX INFO: renamed from: h */
    protected int f72608h;

    /* JADX INFO: renamed from: i */
    protected int f72609i;

    /* JADX INFO: renamed from: j */
    protected int f72610j;

    /* JADX INFO: renamed from: k */
    protected float f72611k;

    /* JADX INFO: renamed from: l */
    protected boolean f72612l;

    /* JADX INFO: renamed from: m */
    private boolean f72613m;

    public AbsCustomSlider(Context context) {
        super(context);
        this.f72609i = 20;
        this.f72610j = 5;
        this.f72611k = 1.0f;
        this.f72612l = false;
        this.f72613m = false;
        m66555e(context, null);
    }

    public AbsCustomSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f72609i = 20;
        this.f72610j = 5;
        this.f72611k = 1.0f;
        this.f72612l = false;
        this.f72613m = false;
        m66555e(context, attributeSet);
    }

    /* JADX INFO: renamed from: e */
    private void m66555e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f72541a, 0, 0);
        try {
            this.f72613m = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f72542b, this.f72613m);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: a */
    protected void mo66556a() {
        int width;
        int height;
        if (this.f72613m) {
            width = getHeight();
            height = getWidth();
        } else {
            width = getWidth();
            height = getHeight();
        }
        int iMax = Math.max(width - (this.f72608h * 2), 1);
        int i3 = this.f72610j;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.f72605d = Bitmap.createBitmap(iMax, i3, config);
        this.f72606f = new Canvas(this.f72605d);
        Bitmap bitmap = this.f72603b;
        if (bitmap != null && bitmap.getWidth() == width && this.f72603b.getHeight() == height) {
            return;
        }
        Bitmap bitmap2 = this.f72603b;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.f72603b = Bitmap.createBitmap(width, height, config);
        this.f72604c = new Canvas(this.f72603b);
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo66557b(Canvas canvas);

    /* JADX INFO: renamed from: c */
    protected abstract void mo66558c(Canvas canvas, float f3, float f4);

    /* JADX INFO: renamed from: d */
    protected int m66559d(int i3) {
        return getResources().getDimensionPixelSize(i3);
    }

    /* JADX INFO: renamed from: f */
    protected abstract void mo66560f(float f3);

    /* JADX INFO: renamed from: g */
    protected void m66561g() {
        this.f72609i = m66559d(R.dimen.f72508c);
        this.f72610j = m66559d(R.dimen.f72507b);
        this.f72608h = this.f72609i;
        if (this.f72605d == null) {
            mo66556a();
        }
        mo66557b(this.f72606f);
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int height;
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.f72613m) {
            width = getHeight();
            height = getWidth();
            canvas.rotate(-90.0f);
            canvas.translate(-width, 0.0f);
        } else {
            width = getWidth();
            height = getHeight();
        }
        if (this.f72605d == null || (canvas2 = this.f72604c) == null) {
            return;
        }
        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        Canvas canvas3 = this.f72604c;
        Bitmap bitmap = this.f72605d;
        canvas3.drawBitmap(bitmap, this.f72608h, (height - bitmap.getHeight()) / 2, (Paint) null);
        int i3 = this.f72609i;
        mo66558c(this.f72604c, i3 + (this.f72611k * (width - (i3 * 2))), height / 2.0f);
        canvas.drawBitmap(this.f72603b, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i3);
        if (mode != 0) {
            i3 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.getSize(i3) : 0;
        }
        int mode2 = View.MeasureSpec.getMode(i4);
        if (mode2 != 0) {
            i4 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? View.MeasureSpec.getSize(i4) : 0;
        }
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        m66561g();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (this.f72605d != null) {
                if (this.f72613m) {
                    this.f72611k = 1.0f - ((motionEvent.getY() - this.f72608h) / this.f72605d.getWidth());
                } else {
                    this.f72611k = (motionEvent.getX() - this.f72608h) / this.f72605d.getWidth();
                }
                float fMax = Math.max(0.0f, Math.min(this.f72611k, 1.0f));
                this.f72611k = fMax;
                mo66560f(fMax);
                invalidate();
            }
        } else if (action == 1) {
            mo66560f(this.f72611k);
            OnValueChangedListener onValueChangedListener = this.f72607g;
            if (onValueChangedListener != null) {
                onValueChangedListener.m66562a(this.f72611k);
            }
            invalidate();
        } else if (action == 2) {
            if (this.f72605d != null) {
                if (this.f72613m) {
                    this.f72611k = 1.0f - ((motionEvent.getY() - this.f72608h) / this.f72605d.getWidth());
                } else {
                    this.f72611k = (motionEvent.getX() - this.f72608h) / this.f72605d.getWidth();
                }
                float fMax2 = Math.max(0.0f, Math.min(this.f72611k, 1.0f));
                this.f72611k = fMax2;
                mo66560f(fMax2);
                invalidate();
            }
        }
        return true;
    }

    public void setOnValueChangedListener(OnValueChangedListener onValueChangedListener) {
        this.f72607g = onValueChangedListener;
    }

    public void setShowBorder(boolean z2) {
        this.f72612l = z2;
    }
}
