package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.math.MathUtils;

/* JADX INFO: loaded from: classes3.dex */
final class CircularDrawingDelegate extends DrawingDelegate<CircularProgressIndicatorSpec> {

    /* JADX INFO: renamed from: b */
    private float f83993b;

    /* JADX INFO: renamed from: c */
    private float f83994c;

    /* JADX INFO: renamed from: d */
    private float f83995d;

    /* JADX INFO: renamed from: e */
    private boolean f83996e;

    /* JADX INFO: renamed from: f */
    private float f83997f;

    /* JADX INFO: renamed from: h */
    private void m77232h(Canvas canvas, Paint paint, float f3, float f4, int i3, int i4, int i5) {
        float f5 = f4 >= f3 ? f4 - f3 : (f4 + 1.0f) - f3;
        float f6 = f3 % 1.0f;
        if (this.f83997f < 1.0f) {
            float f7 = f6 + f5;
            if (f7 > 1.0f) {
                m77232h(canvas, paint, f6, 1.0f, i3, i4, 0);
                m77232h(canvas, paint, 1.0f, f7, i3, 0, i5);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.f83994c / this.f83995d);
        if (f6 == 0.0f && f5 >= 0.99f) {
            f5 += ((f5 - 0.99f) * ((degrees * 2.0f) / 360.0f)) / 0.01f;
        }
        float fM77070d = MathUtils.m77070d(1.0f - this.f83997f, 1.0f, f6);
        float fM77070d2 = MathUtils.m77070d(0.0f, this.f83997f, f5);
        float degrees2 = (float) Math.toDegrees(i4 / this.f83995d);
        float degrees3 = ((fM77070d2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i5 / this.f83995d));
        float f8 = (fM77070d * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        paint.setAntiAlias(true);
        paint.setColor(i3);
        paint.setStrokeWidth(this.f83993b);
        float f9 = degrees * 2.0f;
        if (degrees3 < f9) {
            float f10 = degrees3 / f9;
            paint.setStyle(Paint.Style.FILL);
            m77234j(canvas, paint, f8 + (degrees * f10), this.f83994c * 2.0f, this.f83993b, f10);
            return;
        }
        float f11 = this.f83995d;
        RectF rectF = new RectF(-f11, -f11, f11, f11);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(this.f83996e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f12 = f8 + degrees;
        canvas.drawArc(rectF, f12, degrees3 - f9, false, paint);
        if (this.f83996e || this.f83994c <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        m77233i(canvas, paint, f12, this.f83994c * 2.0f, this.f83993b);
        m77233i(canvas, paint, (f8 + degrees3) - degrees, this.f83994c * 2.0f, this.f83993b);
    }

    /* JADX INFO: renamed from: i */
    private void m77233i(Canvas canvas, Paint paint, float f3, float f4, float f5) {
        m77234j(canvas, paint, f3, f4, f5, 1.0f);
    }

    /* JADX INFO: renamed from: j */
    private void m77234j(Canvas canvas, Paint paint, float f3, float f4, float f5, float f6) {
        float fMin = (int) Math.min(f5, this.f83993b);
        float f7 = f4 / 2.0f;
        float fMin2 = Math.min(f7, (this.f83994c * fMin) / this.f83993b);
        RectF rectF = new RectF((-fMin) / 2.0f, (-f4) / 2.0f, fMin / 2.0f, f7);
        canvas.save();
        double d3 = f3;
        canvas.translate((float) (((double) this.f83995d) * Math.cos(Math.toRadians(d3))), (float) (((double) this.f83995d) * Math.sin(Math.toRadians(d3))));
        canvas.rotate(f3);
        canvas.scale(f6, f6);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    /* JADX INFO: renamed from: k */
    private int m77235k() {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f84040a;
        return ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).f84014h + (((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).f84015i * 2);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: a */
    void mo77236a(Canvas canvas, Rect rect, float f3, boolean z2, boolean z3) {
        float fWidth = rect.width() / mo77241f();
        float fHeight = rect.height() / mo77240e();
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f84040a;
        float f4 = (((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).f84014h / 2.0f) + ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).f84015i;
        canvas.translate((f4 * fWidth) + rect.left, (f4 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (((CircularProgressIndicatorSpec) this.f84040a).f84016j != 0) {
            canvas.scale(1.0f, -1.0f);
        }
        float f5 = -f4;
        canvas.clipRect(f5, f5, f4, f4);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec2 = this.f84040a;
        this.f83996e = ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2).f83986a / 2 <= ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2).f83987b;
        this.f83993b = ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2).f83986a * f3;
        this.f83994c = Math.min(((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2).f83986a / 2, ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec2).f83987b) * f3;
        BaseProgressIndicatorSpec baseProgressIndicatorSpec3 = this.f84040a;
        float f6 = (((CircularProgressIndicatorSpec) baseProgressIndicatorSpec3).f84014h - ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec3).f83986a) / 2.0f;
        this.f83995d = f6;
        if (z2 || z3) {
            if ((z2 && ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec3).f83990e == 2) || (z3 && ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec3).f83991f == 1)) {
                this.f83995d = f6 + (((1.0f - f3) * ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec3).f83986a) / 2.0f);
            } else if ((z2 && ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec3).f83990e == 1) || (z3 && ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec3).f83991f == 2)) {
                this.f83995d = f6 - (((1.0f - f3) * ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec3).f83986a) / 2.0f);
            }
        }
        if (z3 && ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec3).f83991f == 3) {
            this.f83997f = f3;
        } else {
            this.f83997f = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: b */
    void mo77237b(Canvas canvas, Paint paint, int i3, int i4) {
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: c */
    void mo77238c(Canvas canvas, Paint paint, DrawingDelegate.ActiveIndicator activeIndicator, int i3) {
        int iM75898a = MaterialColors.m75898a(activeIndicator.f84043c, i3);
        float f3 = activeIndicator.f84041a;
        float f4 = activeIndicator.f84042b;
        int i4 = activeIndicator.f84044d;
        m77232h(canvas, paint, f3, f4, iM75898a, i4, i4);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: d */
    void mo77239d(Canvas canvas, Paint paint, float f3, float f4, int i3, int i4, int i5) {
        m77232h(canvas, paint, f3, f4, MaterialColors.m75898a(i3, i4), i5, i5);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: e */
    int mo77240e() {
        return m77235k();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: f */
    int mo77241f() {
        return m77235k();
    }
}
