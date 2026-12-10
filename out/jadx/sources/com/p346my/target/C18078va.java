package com.p346my.target;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: renamed from: com.my.target.va */
/* JADX INFO: loaded from: classes14.dex */
public class C18078va extends View {

    /* JADX INFO: renamed from: a */
    public final Paint f129361a;

    /* JADX INFO: renamed from: b */
    public final Paint f129362b;

    /* JADX INFO: renamed from: c */
    public final Paint f129363c;

    /* JADX INFO: renamed from: d */
    public final C17881ka f129364d;

    /* JADX INFO: renamed from: e */
    public RectF f129365e;

    /* JADX INFO: renamed from: f */
    public long f129366f;

    /* JADX INFO: renamed from: g */
    public float f129367g;

    /* JADX INFO: renamed from: h */
    public float f129368h;

    /* JADX INFO: renamed from: i */
    public float f129369i;

    /* JADX INFO: renamed from: j */
    public boolean f129370j;

    /* JADX INFO: renamed from: k */
    public int f129371k;

    public C18078va(Context context) {
        super(context);
        this.f129361a = new Paint();
        this.f129362b = new Paint();
        this.f129363c = new Paint();
        this.f129365e = new RectF();
        this.f129366f = 0L;
        this.f129367g = 0.0f;
        this.f129368h = 0.0f;
        this.f129369i = 230.0f;
        this.f129370j = false;
        this.f129364d = C17881ka.m117180e(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m118124a() {
        this.f129361a.setColor(-1);
        this.f129361a.setAntiAlias(true);
        this.f129361a.setStyle(Paint.Style.STROKE);
        this.f129361a.setStrokeWidth(this.f129364d.m117183b(1));
        this.f129362b.setColor(-2013265920);
        this.f129362b.setAntiAlias(true);
        this.f129362b.setStyle(Paint.Style.FILL);
        this.f129362b.setStrokeWidth(this.f129364d.m117183b(4));
    }

    /* JADX INFO: renamed from: a */
    public final void m118125a(int i3, int i4) {
        this.f129365e = new RectF(getPaddingLeft() + this.f129364d.m117183b(1), getPaddingTop() + this.f129364d.m117183b(1), (i3 - getPaddingRight()) - this.f129364d.m117183b(1), (i4 - getPaddingBottom()) - this.f129364d.m117183b(1));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z2;
        super.onDraw(canvas);
        canvas.drawOval(this.f129365e, this.f129362b);
        if (this.f129367g != this.f129368h) {
            this.f129367g = Math.min(this.f129367g + (((SystemClock.uptimeMillis() - this.f129366f) / 1000.0f) * this.f129369i), this.f129368h);
            this.f129366f = SystemClock.uptimeMillis();
            z2 = true;
        } else {
            z2 = false;
        }
        canvas.drawArc(this.f129365e, -90.0f, isInEditMode() ? 360.0f : this.f129367g, false, this.f129361a);
        this.f129363c.setColor(-1);
        this.f129363c.setTextSize(this.f129364d.m117183b(12));
        this.f129363c.setTextAlign(Paint.Align.CENTER);
        this.f129363c.setAntiAlias(true);
        canvas.drawText(String.valueOf(this.f129371k), (int) this.f129365e.centerX(), (int) (this.f129365e.centerY() - ((this.f129363c.descent() + this.f129363c.ascent()) / 2.0f)), this.f129363c);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        int iM117183b = this.f129364d.m117183b(28) + getPaddingLeft() + getPaddingRight();
        int iM117183b2 = this.f129364d.m117183b(28) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode == 1073741824) {
            iM117183b = size;
        } else if (mode == Integer.MIN_VALUE) {
            iM117183b = Math.min(iM117183b, size);
        }
        if (mode2 == 1073741824 || mode == 1073741824) {
            iM117183b2 = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            iM117183b2 = Math.min(iM117183b2, size2);
        }
        setMeasuredDimension(iM117183b, iM117183b2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        m118125a(i3, i4);
        m118124a();
        invalidate();
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (i3 == 0) {
            this.f129366f = SystemClock.uptimeMillis();
        }
    }

    public void setDigit(int i3) {
        this.f129371k = i3;
    }

    public void setMax(float f3) {
        if (f3 > 0.0f) {
            this.f129369i = 360.0f / f3;
        }
    }

    public void setProgress(float f3) {
        if (this.f129370j) {
            this.f129367g = 0.0f;
            this.f129370j = false;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        } else if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        float f4 = this.f129368h;
        if (f3 == f4) {
            return;
        }
        if (this.f129367g == f4) {
            this.f129366f = SystemClock.uptimeMillis();
        }
        this.f129368h = Math.min(f3 * 360.0f, 360.0f);
        invalidate();
    }
}
