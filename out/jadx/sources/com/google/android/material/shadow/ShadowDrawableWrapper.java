package com.google.android.material.shadow;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.appcompat.graphics.drawable.DrawableWrapperCompat;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class ShadowDrawableWrapper extends DrawableWrapperCompat {

    /* JADX INFO: renamed from: r */
    static final double f84230r = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: c */
    final Paint f84231c;

    /* JADX INFO: renamed from: d */
    final Paint f84232d;

    /* JADX INFO: renamed from: f */
    final RectF f84233f;

    /* JADX INFO: renamed from: g */
    float f84234g;

    /* JADX INFO: renamed from: h */
    Path f84235h;

    /* JADX INFO: renamed from: i */
    float f84236i;

    /* JADX INFO: renamed from: j */
    float f84237j;

    /* JADX INFO: renamed from: k */
    float f84238k;

    /* JADX INFO: renamed from: l */
    private boolean f84239l;

    /* JADX INFO: renamed from: m */
    private final int f84240m;

    /* JADX INFO: renamed from: n */
    private final int f84241n;

    /* JADX INFO: renamed from: o */
    private final int f84242o;

    /* JADX INFO: renamed from: p */
    private boolean f84243p;

    /* JADX INFO: renamed from: q */
    private float f84244q;

    /* JADX INFO: renamed from: c */
    private void m77498c(Rect rect) {
        float f3 = this.f84236i;
        float f4 = 1.5f * f3;
        this.f84233f.set(rect.left + f3, rect.top + f4, rect.right - f3, rect.bottom - f4);
        Drawable drawableM940a = m940a();
        RectF rectF = this.f84233f;
        drawableM940a.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        m77499d();
    }

    /* JADX INFO: renamed from: d */
    private void m77499d() {
        float f3 = this.f84234g;
        RectF rectF = new RectF(-f3, -f3, f3, f3);
        RectF rectF2 = new RectF(rectF);
        float f4 = this.f84237j;
        rectF2.inset(-f4, -f4);
        Path path = this.f84235h;
        if (path == null) {
            this.f84235h = new Path();
        } else {
            path.reset();
        }
        this.f84235h.setFillType(Path.FillType.EVEN_ODD);
        this.f84235h.moveTo(-this.f84234g, 0.0f);
        this.f84235h.rLineTo(-this.f84237j, 0.0f);
        this.f84235h.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f84235h.arcTo(rectF, 270.0f, -90.0f, false);
        this.f84235h.close();
        float f5 = -rectF2.top;
        if (f5 > 0.0f) {
            float f6 = this.f84234g / f5;
            this.f84231c.setShader(new RadialGradient(0.0f, 0.0f, f5, new int[]{0, this.f84240m, this.f84241n, this.f84242o}, new float[]{0.0f, f6, ((1.0f - f6) / 2.0f) + f6, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.f84232d.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.f84240m, this.f84241n, this.f84242o}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.f84232d.setAntiAlias(false);
    }

    /* JADX INFO: renamed from: e */
    public static float m77500e(float f3, float f4, boolean z2) {
        return z2 ? (float) (((double) f3) + ((1.0d - f84230r) * ((double) f4))) : f3;
    }

    /* JADX INFO: renamed from: f */
    public static float m77501f(float f3, float f4, boolean z2) {
        return z2 ? (float) (((double) (f3 * 1.5f)) + ((1.0d - f84230r) * ((double) f4))) : f3 * 1.5f;
    }

    /* JADX INFO: renamed from: g */
    private void m77502g(Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(this.f84244q, this.f84233f.centerX(), this.f84233f.centerY());
        float f3 = this.f84234g;
        float f4 = (-f3) - this.f84237j;
        float f5 = f3 * 2.0f;
        boolean z2 = this.f84233f.width() - f5 > 0.0f;
        boolean z3 = this.f84233f.height() - f5 > 0.0f;
        float f6 = this.f84238k;
        float f7 = f3 / ((f6 - (0.5f * f6)) + f3);
        float f8 = f3 / ((f6 - (0.25f * f6)) + f3);
        float f9 = f3 / ((f6 - (f6 * 1.0f)) + f3);
        int iSave2 = canvas.save();
        RectF rectF = this.f84233f;
        canvas.translate(rectF.left + f3, rectF.top + f3);
        canvas.scale(f7, f8);
        canvas.drawPath(this.f84235h, this.f84231c);
        if (z2) {
            canvas.scale(1.0f / f7, 1.0f);
            canvas.drawRect(0.0f, f4, this.f84233f.width() - f5, -this.f84234g, this.f84232d);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        RectF rectF2 = this.f84233f;
        canvas.translate(rectF2.right - f3, rectF2.bottom - f3);
        canvas.scale(f7, f9);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f84235h, this.f84231c);
        if (z2) {
            canvas.scale(1.0f / f7, 1.0f);
            canvas.drawRect(0.0f, f4, this.f84233f.width() - f5, (-this.f84234g) + this.f84237j, this.f84232d);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        RectF rectF3 = this.f84233f;
        canvas.translate(rectF3.left + f3, rectF3.bottom - f3);
        canvas.scale(f7, r6);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f84235h, this.f84231c);
        if (z3) {
            canvas.scale(1.0f / f9, 1.0f);
            canvas.drawRect(0.0f, f4, this.f84233f.height() - f5, -this.f84234g, this.f84232d);
        }
        canvas.restoreToCount(iSave4);
        int iSave5 = canvas.save();
        RectF rectF4 = this.f84233f;
        canvas.translate(rectF4.right - f3, rectF4.top + f3);
        canvas.scale(f7, f8);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f84235h, this.f84231c);
        if (z3) {
            canvas.scale(1.0f / f8, 1.0f);
            canvas.drawRect(0.0f, f4, this.f84233f.height() - f5, -this.f84234g, this.f84232d);
        }
        canvas.restoreToCount(iSave5);
        canvas.restoreToCount(iSave);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f84239l) {
            m77498c(getBounds());
            this.f84239l = false;
        }
        m77502g(canvas);
        super.draw(canvas);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(m77501f(this.f84236i, this.f84234g, this.f84243p));
        int iCeil2 = (int) Math.ceil(m77500e(this.f84236i, this.f84234g, this.f84243p));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f84239l = true;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableWrapperCompat, android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        super.setAlpha(i3);
        this.f84231c.setAlpha(i3);
        this.f84232d.setAlpha(i3);
    }
}
