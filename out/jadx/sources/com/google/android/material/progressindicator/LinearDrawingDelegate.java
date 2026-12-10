package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.core.math.MathUtils;
import com.google.android.material.color.MaterialColors;

/* JADX INFO: loaded from: classes14.dex */
final class LinearDrawingDelegate extends DrawingDelegate<LinearProgressIndicatorSpec> {

    /* JADX INFO: renamed from: b */
    private float f84050b;

    /* JADX INFO: renamed from: c */
    private float f84051c;

    /* JADX INFO: renamed from: d */
    private float f84052d;

    /* JADX INFO: renamed from: e */
    private boolean f84053e;

    /* JADX INFO: renamed from: f */
    private float f84054f;

    /* JADX INFO: renamed from: h */
    private void m77302h(Canvas canvas, Paint paint, float f3, float f4, int i3, int i4, int i5) {
        float fM27401a = MathUtils.m27401a(f3, 0.0f, 1.0f);
        float fM27401a2 = MathUtils.m27401a(f4, 0.0f, 1.0f);
        float fM77070d = com.google.android.material.math.MathUtils.m77070d(1.0f - this.f84054f, 1.0f, fM27401a);
        float fM77070d2 = com.google.android.material.math.MathUtils.m77070d(1.0f - this.f84054f, 1.0f, fM27401a2);
        int iM27401a = (int) ((i4 * MathUtils.m27401a(fM77070d, 0.0f, 0.01f)) / 0.01f);
        int iM27401a2 = (int) ((i5 * (1.0f - MathUtils.m27401a(fM77070d2, 0.99f, 1.0f))) / 0.01f);
        float f5 = this.f84050b;
        int i6 = (int) ((fM77070d * f5) + iM27401a);
        int i7 = (int) ((fM77070d2 * f5) - iM27401a2);
        float f6 = (-f5) / 2.0f;
        if (i6 <= i7) {
            float f7 = this.f84052d;
            float f8 = i6 + f7;
            float f9 = i7 - f7;
            float f10 = f7 * 2.0f;
            paint.setColor(i3);
            paint.setAntiAlias(true);
            paint.setStrokeWidth(this.f84051c);
            if (f8 >= f9) {
                m77304j(canvas, paint, new PointF(f8 + f6, 0.0f), new PointF(f9 + f6, 0.0f), f10, this.f84051c);
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(this.f84053e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
            float f11 = f8 + f6;
            float f12 = f9 + f6;
            canvas.drawLine(f11, 0.0f, f12, 0.0f, paint);
            if (this.f84053e || this.f84052d <= 0.0f) {
                return;
            }
            paint.setStyle(Paint.Style.FILL);
            if (f8 > 0.0f) {
                m77303i(canvas, paint, new PointF(f11, 0.0f), f10, this.f84051c);
            }
            if (f9 < this.f84050b) {
                m77303i(canvas, paint, new PointF(f12, 0.0f), f10, this.f84051c);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m77303i(Canvas canvas, Paint paint, PointF pointF, float f3, float f4) {
        m77304j(canvas, paint, pointF, null, f3, f4);
    }

    /* JADX INFO: renamed from: j */
    private void m77304j(Canvas canvas, Paint paint, PointF pointF, PointF pointF2, float f3, float f4) {
        float fMin = Math.min(f4, this.f84051c);
        float f5 = f3 / 2.0f;
        float fMin2 = Math.min(f5, (this.f84052d * fMin) / this.f84051c);
        RectF rectF = new RectF((-f3) / 2.0f, (-fMin) / 2.0f, f5, fMin / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        canvas.save();
        if (pointF2 != null) {
            canvas.translate(pointF2.x, pointF2.y);
            Path path = new Path();
            path.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CCW);
            canvas.clipPath(path);
            canvas.translate(-pointF2.x, -pointF2.y);
        }
        canvas.translate(pointF.x, pointF.y);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: a */
    void mo77236a(Canvas canvas, Rect rect, float f3, boolean z2, boolean z3) {
        this.f84050b = rect.width();
        float f4 = ((LinearProgressIndicatorSpec) this.f84040a).f83986a;
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - f4) / 2.0f));
        if (((LinearProgressIndicatorSpec) this.f84040a).f84079j) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f5 = this.f84050b / 2.0f;
        float f6 = f4 / 2.0f;
        canvas.clipRect(-f5, -f6, f5, f6);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f84040a;
        this.f84053e = ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f83986a / 2 == ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f83987b;
        this.f84051c = ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f83986a * f3;
        this.f84052d = Math.min(((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f83986a / 2, ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f83987b) * f3;
        if (z2 || z3) {
            if ((z2 && ((LinearProgressIndicatorSpec) this.f84040a).f83990e == 2) || (z3 && ((LinearProgressIndicatorSpec) this.f84040a).f83991f == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z2 || (z3 && ((LinearProgressIndicatorSpec) this.f84040a).f83991f != 3)) {
                canvas.translate(0.0f, (((LinearProgressIndicatorSpec) this.f84040a).f83986a * (1.0f - f3)) / 2.0f);
            }
        }
        if (z3 && ((LinearProgressIndicatorSpec) this.f84040a).f83991f == 3) {
            this.f84054f = f3;
        } else {
            this.f84054f = 1.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: b */
    void mo77237b(Canvas canvas, Paint paint, int i3, int i4) {
        int iM75898a = MaterialColors.m75898a(i3, i4);
        if (((LinearProgressIndicatorSpec) this.f84040a).f84080k <= 0 || iM75898a == 0) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iM75898a);
        PointF pointF = new PointF((this.f84050b / 2.0f) - (this.f84051c / 2.0f), 0.0f);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f84040a;
        m77303i(canvas, paint, pointF, ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f84080k, ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f84080k);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: c */
    void mo77238c(Canvas canvas, Paint paint, DrawingDelegate.ActiveIndicator activeIndicator, int i3) {
        int iM75898a = MaterialColors.m75898a(activeIndicator.f84043c, i3);
        float f3 = activeIndicator.f84041a;
        float f4 = activeIndicator.f84042b;
        int i4 = activeIndicator.f84044d;
        m77302h(canvas, paint, f3, f4, iM75898a, i4, i4);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: d */
    void mo77239d(Canvas canvas, Paint paint, float f3, float f4, int i3, int i4, int i5) {
        m77302h(canvas, paint, f3, f4, MaterialColors.m75898a(i3, i4), i5, i5);
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: e */
    int mo77240e() {
        return ((LinearProgressIndicatorSpec) this.f84040a).f83986a;
    }

    @Override // com.google.android.material.progressindicator.DrawingDelegate
    /* JADX INFO: renamed from: f */
    int mo77241f() {
        return -1;
    }
}
