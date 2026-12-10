package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
public final class ShimmerDrawable extends Drawable {

    /* JADX INFO: renamed from: a */
    private final ValueAnimator.AnimatorUpdateListener f69221a = new ValueAnimator.AnimatorUpdateListener() { // from class: com.facebook.shimmer.ShimmerDrawable.1
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ShimmerDrawable.this.invalidateSelf();
        }
    };

    /* JADX INFO: renamed from: b */
    private final Paint f69222b;

    /* JADX INFO: renamed from: c */
    private final Rect f69223c;

    /* JADX INFO: renamed from: d */
    private final Matrix f69224d;

    /* JADX INFO: renamed from: e */
    private ValueAnimator f69225e;

    /* JADX INFO: renamed from: f */
    private Shimmer f69226f;

    public ShimmerDrawable() {
        Paint paint = new Paint();
        this.f69222b = paint;
        this.f69223c = new Rect();
        this.f69224d = new Matrix();
        paint.setAntiAlias(true);
    }

    /* JADX INFO: renamed from: c */
    private float m61729c(float f3, float f4, float f5) {
        return f3 + ((f4 - f3) * f5);
    }

    /* JADX INFO: renamed from: g */
    private void m61730g() {
        Shimmer shimmer;
        Shader radialGradient;
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0 || (shimmer = this.f69226f) == null) {
            return;
        }
        int iM61702d = shimmer.m61702d(iWidth);
        int iM61699a = this.f69226f.m61699a(iHeight);
        Shimmer shimmer2 = this.f69226f;
        boolean z2 = true;
        if (shimmer2.f69205g != 1) {
            int i3 = shimmer2.f69202d;
            if (i3 != 1 && i3 != 3) {
                z2 = false;
            }
            if (z2) {
                iM61702d = 0;
            }
            if (!z2) {
                iM61699a = 0;
            }
            float f3 = iM61699a;
            Shimmer shimmer3 = this.f69226f;
            radialGradient = new LinearGradient(0.0f, 0.0f, iM61702d, f3, shimmer3.f69200b, shimmer3.f69199a, Shader.TileMode.CLAMP);
        } else {
            float f4 = iM61699a / 2.0f;
            float fMax = (float) (((double) Math.max(iM61702d, iM61699a)) / Math.sqrt(2.0d));
            Shimmer shimmer4 = this.f69226f;
            radialGradient = new RadialGradient(iM61702d / 2.0f, f4, fMax, shimmer4.f69200b, shimmer4.f69199a, Shader.TileMode.CLAMP);
        }
        this.f69222b.setShader(radialGradient);
    }

    /* JADX INFO: renamed from: h */
    private void m61731h() {
        boolean zIsStarted;
        if (this.f69226f == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f69225e;
        if (valueAnimator != null) {
            zIsStarted = valueAnimator.isStarted();
            this.f69225e.cancel();
            this.f69225e.removeAllUpdateListeners();
        } else {
            zIsStarted = false;
        }
        Shimmer shimmer = this.f69226f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (shimmer.f69219u / shimmer.f69218t) + 1.0f);
        this.f69225e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setRepeatMode(this.f69226f.f69217s);
        this.f69225e.setRepeatCount(this.f69226f.f69216r);
        ValueAnimator valueAnimator2 = this.f69225e;
        Shimmer shimmer2 = this.f69226f;
        valueAnimator2.setDuration(shimmer2.f69218t + shimmer2.f69219u);
        this.f69225e.addUpdateListener(this.f69221a);
        if (zIsStarted) {
            this.f69225e.start();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m61732a() {
        ValueAnimator valueAnimator = this.f69225e;
        return valueAnimator != null && valueAnimator.isStarted();
    }

    /* JADX INFO: renamed from: b */
    void m61733b() {
        Shimmer shimmer;
        ValueAnimator valueAnimator = this.f69225e;
        if (valueAnimator == null || valueAnimator.isStarted() || (shimmer = this.f69226f) == null || !shimmer.f69214p || getCallback() == null) {
            return;
        }
        this.f69225e.start();
    }

    /* JADX INFO: renamed from: d */
    public void m61734d(Shimmer shimmer) {
        this.f69226f = shimmer;
        if (shimmer != null) {
            this.f69222b.setXfermode(new PorterDuffXfermode(this.f69226f.f69215q ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        m61730g();
        m61731h();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fM61729c;
        float fM61729c2;
        if (this.f69226f == null || this.f69222b.getShader() == null) {
            return;
        }
        float fTan = (float) Math.tan(Math.toRadians(this.f69226f.f69212n));
        float fHeight = this.f69223c.height() + (this.f69223c.width() * fTan);
        float fWidth = this.f69223c.width() + (fTan * this.f69223c.height());
        ValueAnimator valueAnimator = this.f69225e;
        float f3 = 0.0f;
        float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
        int i3 = this.f69226f.f69202d;
        if (i3 != 1) {
            if (i3 == 2) {
                fM61729c2 = m61729c(fWidth, -fWidth, animatedFraction);
            } else if (i3 != 3) {
                fM61729c2 = m61729c(-fWidth, fWidth, animatedFraction);
            } else {
                fM61729c = m61729c(fHeight, -fHeight, animatedFraction);
            }
            f3 = fM61729c2;
            fM61729c = 0.0f;
        } else {
            fM61729c = m61729c(-fHeight, fHeight, animatedFraction);
        }
        this.f69224d.reset();
        this.f69224d.setRotate(this.f69226f.f69212n, this.f69223c.width() / 2.0f, this.f69223c.height() / 2.0f);
        this.f69224d.postTranslate(f3, fM61729c);
        this.f69222b.getShader().setLocalMatrix(this.f69224d);
        canvas.drawRect(this.f69223c, this.f69222b);
    }

    /* JADX INFO: renamed from: e */
    public void m61735e() {
        if (this.f69225e == null || m61732a() || getCallback() == null) {
            return;
        }
        this.f69225e.start();
    }

    /* JADX INFO: renamed from: f */
    public void m61736f() {
        if (this.f69225e == null || !m61732a()) {
            return;
        }
        this.f69225e.cancel();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Shimmer shimmer = this.f69226f;
        return (shimmer == null || !(shimmer.f69213o || shimmer.f69215q)) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f69223c.set(0, 0, rect.width(), rect.height());
        m61730g();
        m61733b();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
