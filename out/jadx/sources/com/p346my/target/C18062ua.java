package com.p346my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: renamed from: com.my.target.ua */
/* JADX INFO: loaded from: classes10.dex */
public class C18062ua extends View {

    /* JADX INFO: renamed from: a */
    public final Paint f129282a;

    /* JADX INFO: renamed from: b */
    public final Paint f129283b;

    /* JADX INFO: renamed from: c */
    public final Paint f129284c;

    /* JADX INFO: renamed from: d */
    public final C17881ka f129285d;

    /* JADX INFO: renamed from: e */
    public RectF f129286e;

    /* JADX INFO: renamed from: f */
    public long f129287f;

    /* JADX INFO: renamed from: g */
    public float f129288g;

    /* JADX INFO: renamed from: h */
    public float f129289h;

    /* JADX INFO: renamed from: i */
    public float f129290i;

    /* JADX INFO: renamed from: j */
    public boolean f129291j;

    /* JADX INFO: renamed from: k */
    public int f129292k;

    /* JADX INFO: renamed from: l */
    public int f129293l;

    public C18062ua(Context context) {
        super(context);
        this.f129282a = new Paint();
        this.f129283b = new Paint();
        this.f129284c = new Paint();
        this.f129286e = new RectF();
        this.f129287f = 0L;
        this.f129288g = 0.0f;
        this.f129289h = 0.0f;
        this.f129290i = 230.0f;
        this.f129291j = false;
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        this.f129285d = c17881kaM117180e;
        this.f129293l = c17881kaM117180e.m117183b(28);
    }

    /* JADX INFO: renamed from: a */
    public final void m118045a() {
        this.f129282a.setColor(-1);
        this.f129282a.setAntiAlias(true);
        this.f129282a.setStyle(Paint.Style.STROKE);
        this.f129282a.setStrokeWidth(this.f129285d.m117183b(1));
        this.f129283b.setColor(-2013265920);
        this.f129283b.setAntiAlias(true);
        this.f129283b.setStyle(Paint.Style.FILL);
        this.f129283b.setStrokeWidth(this.f129285d.m117183b(4));
    }

    /* JADX INFO: renamed from: a */
    public final void m118046a(int i3, int i4) {
        this.f129286e = new RectF(getPaddingLeft() + this.f129285d.m117183b(1), getPaddingTop() + this.f129285d.m117183b(1), (i3 - getPaddingRight()) - this.f129285d.m117183b(1), (i4 - getPaddingBottom()) - this.f129285d.m117183b(1));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z2;
        super.onDraw(canvas);
        canvas.drawOval(this.f129286e, this.f129283b);
        if (this.f129288g != this.f129289h) {
            this.f129288g = Math.min(this.f129288g + (((SystemClock.uptimeMillis() - this.f129287f) / 1000.0f) * this.f129290i), this.f129289h);
            this.f129287f = SystemClock.uptimeMillis();
            z2 = true;
        } else {
            z2 = false;
        }
        canvas.drawArc(this.f129286e, -90.0f, isInEditMode() ? 360.0f : this.f129288g, false, this.f129282a);
        this.f129284c.setColor(-1);
        this.f129284c.setTextSize(this.f129285d.m117183b(12));
        this.f129284c.setTextAlign(Paint.Align.CENTER);
        this.f129284c.setAntiAlias(true);
        canvas.drawText(String.valueOf(this.f129292k), (int) this.f129286e.centerX(), (int) (this.f129286e.centerY() - ((this.f129284c.descent() + this.f129284c.ascent()) / 2.0f)), this.f129284c);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int paddingLeft = this.f129293l + getPaddingLeft() + getPaddingRight();
        int paddingTop = this.f129293l + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode == Integer.MIN_VALUE) {
            paddingLeft = Math.min(paddingLeft, size);
        } else if (mode == 1073741824) {
            paddingLeft = size;
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            paddingTop = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            paddingTop = Math.min(paddingTop, size2);
        }
        setMeasuredDimension(paddingLeft, paddingTop);
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        m118046a(i3, i4);
        m118045a();
        invalidate();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (i3 == 0) {
            this.f129287f = SystemClock.uptimeMillis();
        }
    }

    public void setDigit(int i3) {
        this.f129292k = i3;
    }

    public void setMax(float f3) {
        if (f3 > 0.0f) {
            this.f129290i = 360.0f / f3;
        }
    }

    public void setProgress(float f3) {
        if (this.f129291j) {
            this.f129288g = 0.0f;
            this.f129291j = false;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        } else if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        float f4 = this.f129289h;
        if (f3 == f4) {
            return;
        }
        if (this.f129288g == f4) {
            this.f129287f = SystemClock.uptimeMillis();
        }
        this.f129289h = Math.min(f3 * 360.0f, 360.0f);
        invalidate();
    }

    public void setSize(int i3) {
        this.f129293l = i3;
    }
}
