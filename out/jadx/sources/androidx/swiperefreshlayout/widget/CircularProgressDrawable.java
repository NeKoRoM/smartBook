package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.RestrictTo;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes14.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {

    /* JADX INFO: renamed from: i */
    private static final Interpolator f47531i = new LinearInterpolator();

    /* JADX INFO: renamed from: j */
    private static final Interpolator f47532j = new FastOutSlowInInterpolator();

    /* JADX INFO: renamed from: k */
    private static final int[] f47533k = {-16777216};

    /* JADX INFO: renamed from: b */
    private final Ring f47534b;

    /* JADX INFO: renamed from: c */
    private float f47535c;

    /* JADX INFO: renamed from: d */
    private Resources f47536d;

    /* JADX INFO: renamed from: f */
    private Animator f47537f;

    /* JADX INFO: renamed from: g */
    float f47538g;

    /* JADX INFO: renamed from: h */
    boolean f47539h;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$1 */
    /* JADX INFO: loaded from: classes3.dex */
    class C34081 implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Ring f47540a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CircularProgressDrawable f47541b;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f47541b.m40784l(fFloatValue, this.f47540a);
            this.f47541b.m40777b(fFloatValue, this.f47540a, false);
            this.f47541b.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$2 */
    /* JADX INFO: loaded from: classes10.dex */
    class C34092 implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Ring f47542a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CircularProgressDrawable f47543b;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            this.f47543b.m40777b(1.0f, this.f47542a, true);
            this.f47542a.m40785A();
            this.f47542a.m40797l();
            CircularProgressDrawable circularProgressDrawable = this.f47543b;
            if (!circularProgressDrawable.f47539h) {
                circularProgressDrawable.f47538g += 1.0f;
                return;
            }
            circularProgressDrawable.f47539h = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f47542a.m40809x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f47543b.f47538g = 0.0f;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ProgressDrawableSize {
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class Ring {

        /* JADX INFO: renamed from: a */
        final RectF f47544a;

        /* JADX INFO: renamed from: b */
        final Paint f47545b;

        /* JADX INFO: renamed from: c */
        final Paint f47546c;

        /* JADX INFO: renamed from: d */
        final Paint f47547d;

        /* JADX INFO: renamed from: e */
        float f47548e;

        /* JADX INFO: renamed from: f */
        float f47549f;

        /* JADX INFO: renamed from: g */
        float f47550g;

        /* JADX INFO: renamed from: h */
        float f47551h;

        /* JADX INFO: renamed from: i */
        int[] f47552i;

        /* JADX INFO: renamed from: j */
        int f47553j;

        /* JADX INFO: renamed from: k */
        float f47554k;

        /* JADX INFO: renamed from: l */
        float f47555l;

        /* JADX INFO: renamed from: m */
        float f47556m;

        /* JADX INFO: renamed from: n */
        boolean f47557n;

        /* JADX INFO: renamed from: o */
        Path f47558o;

        /* JADX INFO: renamed from: p */
        float f47559p;

        /* JADX INFO: renamed from: q */
        float f47560q;

        /* JADX INFO: renamed from: r */
        int f47561r;

        /* JADX INFO: renamed from: s */
        int f47562s;

        /* JADX INFO: renamed from: t */
        int f47563t;

        /* JADX INFO: renamed from: u */
        int f47564u;

        /* JADX INFO: renamed from: A */
        void m40785A() {
            this.f47554k = this.f47548e;
            this.f47555l = this.f47549f;
            this.f47556m = this.f47550g;
        }

        /* JADX INFO: renamed from: a */
        void m40786a(Canvas canvas, Rect rect) {
            RectF rectF = this.f47544a;
            float f3 = this.f47560q;
            float fMin = (this.f47551h / 2.0f) + f3;
            if (f3 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f47561r * this.f47559p) / 2.0f, this.f47551h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f4 = this.f47548e;
            float f5 = this.f47550g;
            float f6 = (f4 + f5) * 360.0f;
            float f7 = ((this.f47549f + f5) * 360.0f) - f6;
            this.f47545b.setColor(this.f47564u);
            this.f47545b.setAlpha(this.f47563t);
            float f8 = this.f47551h / 2.0f;
            rectF.inset(f8, f8);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f47547d);
            float f9 = -f8;
            rectF.inset(f9, f9);
            canvas.drawArc(rectF, f6, f7, false, this.f47545b);
            m40787b(canvas, f6, f7, rectF);
        }

        /* JADX INFO: renamed from: b */
        void m40787b(Canvas canvas, float f3, float f4, RectF rectF) {
            if (this.f47557n) {
                Path path = this.f47558o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f47558o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f5 = (this.f47561r * this.f47559p) / 2.0f;
                this.f47558o.moveTo(0.0f, 0.0f);
                this.f47558o.lineTo(this.f47561r * this.f47559p, 0.0f);
                Path path3 = this.f47558o;
                float f6 = this.f47561r;
                float f7 = this.f47559p;
                path3.lineTo((f6 * f7) / 2.0f, this.f47562s * f7);
                this.f47558o.offset((fMin + rectF.centerX()) - f5, rectF.centerY() + (this.f47551h / 2.0f));
                this.f47558o.close();
                this.f47546c.setColor(this.f47564u);
                this.f47546c.setAlpha(this.f47563t);
                canvas.save();
                canvas.rotate(f3 + f4, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f47558o, this.f47546c);
                canvas.restore();
            }
        }

        /* JADX INFO: renamed from: c */
        int m40788c() {
            return this.f47563t;
        }

        /* JADX INFO: renamed from: d */
        float m40789d() {
            return this.f47549f;
        }

        /* JADX INFO: renamed from: e */
        int m40790e() {
            return this.f47552i[m40791f()];
        }

        /* JADX INFO: renamed from: f */
        int m40791f() {
            return (this.f47553j + 1) % this.f47552i.length;
        }

        /* JADX INFO: renamed from: g */
        float m40792g() {
            return this.f47548e;
        }

        /* JADX INFO: renamed from: h */
        int m40793h() {
            return this.f47552i[this.f47553j];
        }

        /* JADX INFO: renamed from: i */
        float m40794i() {
            return this.f47555l;
        }

        /* JADX INFO: renamed from: j */
        float m40795j() {
            return this.f47556m;
        }

        /* JADX INFO: renamed from: k */
        float m40796k() {
            return this.f47554k;
        }

        /* JADX INFO: renamed from: l */
        void m40797l() {
            m40805t(m40791f());
        }

        /* JADX INFO: renamed from: m */
        void m40798m() {
            this.f47554k = 0.0f;
            this.f47555l = 0.0f;
            this.f47556m = 0.0f;
            m40810y(0.0f);
            m40807v(0.0f);
            m40808w(0.0f);
        }

        /* JADX INFO: renamed from: n */
        void m40799n(int i3) {
            this.f47563t = i3;
        }

        /* JADX INFO: renamed from: o */
        void m40800o(float f3, float f4) {
            this.f47561r = (int) f3;
            this.f47562s = (int) f4;
        }

        /* JADX INFO: renamed from: p */
        void m40801p(float f3) {
            if (f3 != this.f47559p) {
                this.f47559p = f3;
            }
        }

        /* JADX INFO: renamed from: q */
        void m40802q(float f3) {
            this.f47560q = f3;
        }

        /* JADX INFO: renamed from: r */
        void m40803r(int i3) {
            this.f47564u = i3;
        }

        /* JADX INFO: renamed from: s */
        void m40804s(ColorFilter colorFilter) {
            this.f47545b.setColorFilter(colorFilter);
        }

        /* JADX INFO: renamed from: t */
        void m40805t(int i3) {
            this.f47553j = i3;
            this.f47564u = this.f47552i[i3];
        }

        /* JADX INFO: renamed from: u */
        void m40806u(int[] iArr) {
            this.f47552i = iArr;
            m40805t(0);
        }

        /* JADX INFO: renamed from: v */
        void m40807v(float f3) {
            this.f47549f = f3;
        }

        /* JADX INFO: renamed from: w */
        void m40808w(float f3) {
            this.f47550g = f3;
        }

        /* JADX INFO: renamed from: x */
        void m40809x(boolean z2) {
            if (this.f47557n != z2) {
                this.f47557n = z2;
            }
        }

        /* JADX INFO: renamed from: y */
        void m40810y(float f3) {
            this.f47548e = f3;
        }

        /* JADX INFO: renamed from: z */
        void m40811z(float f3) {
            this.f47551h = f3;
            this.f47545b.setStrokeWidth(f3);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40773a(float f3, Ring ring) {
        m40784l(f3, ring);
        float fFloor = (float) (Math.floor(ring.m40795j() / 0.8f) + 1.0d);
        ring.m40810y(ring.m40796k() + (((ring.m40794i() - 0.01f) - ring.m40796k()) * f3));
        ring.m40807v(ring.m40794i());
        ring.m40808w(ring.m40795j() + ((fFloor - ring.m40795j()) * f3));
    }

    /* JADX INFO: renamed from: c */
    private int m40774c(float f3, int i3, int i4) {
        int i5 = (i3 >> 24) & 255;
        int i6 = (i3 >> 16) & 255;
        int i7 = (i3 >> 8) & 255;
        int i8 = i3 & 255;
        return ((i5 + ((int) ((((i4 >> 24) & 255) - i5) * f3))) << 24) | ((i6 + ((int) ((((i4 >> 16) & 255) - i6) * f3))) << 16) | ((i7 + ((int) ((((i4 >> 8) & 255) - i7) * f3))) << 8) | (i8 + ((int) (f3 * ((i4 & 255) - i8))));
    }

    /* JADX INFO: renamed from: h */
    private void m40775h(float f3) {
        this.f47535c = f3;
    }

    /* JADX INFO: renamed from: i */
    private void m40776i(float f3, float f4, float f5, float f6) {
        Ring ring = this.f47534b;
        float f7 = this.f47536d.getDisplayMetrics().density;
        ring.m40811z(f4 * f7);
        ring.m40802q(f3 * f7);
        ring.m40805t(0);
        ring.m40800o(f5 * f7, f6 * f7);
    }

    /* JADX INFO: renamed from: b */
    void m40777b(float f3, Ring ring, boolean z2) {
        float interpolation;
        float interpolation2;
        if (this.f47539h) {
            m40773a(f3, ring);
            return;
        }
        if (f3 != 1.0f || z2) {
            float fM40795j = ring.m40795j();
            if (f3 < 0.5f) {
                interpolation = ring.m40796k();
                interpolation2 = (f47532j.getInterpolation(f3 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fM40796k = ring.m40796k() + 0.79f;
                interpolation = fM40796k - (((1.0f - f47532j.getInterpolation((f3 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fM40796k;
            }
            float f4 = fM40795j + (0.20999998f * f3);
            float f5 = (f3 + this.f47538g) * 216.0f;
            ring.m40810y(interpolation);
            ring.m40807v(interpolation2);
            ring.m40808w(f4);
            m40775h(f5);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m40778d(boolean z2) {
        this.f47534b.m40809x(z2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f47535c, bounds.exactCenterX(), bounds.exactCenterY());
        this.f47534b.m40786a(canvas, bounds);
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public void m40779e(float f3) {
        this.f47534b.m40801p(f3);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: f */
    public void m40780f(int... iArr) {
        this.f47534b.m40806u(iArr);
        this.f47534b.m40805t(0);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: g */
    public void m40781g(float f3) {
        this.f47534b.m40808w(f3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f47534b.m40788c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f47537f.isRunning();
    }

    /* JADX INFO: renamed from: j */
    public void m40782j(float f3, float f4) {
        this.f47534b.m40810y(f3);
        this.f47534b.m40807v(f4);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: k */
    public void m40783k(int i3) {
        if (i3 == 0) {
            m40776i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m40776i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    /* JADX INFO: renamed from: l */
    void m40784l(float f3, Ring ring) {
        if (f3 > 0.75f) {
            ring.m40803r(m40774c((f3 - 0.75f) / 0.25f, ring.m40793h(), ring.m40790e()));
        } else {
            ring.m40803r(ring.m40793h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f47534b.m40799n(i3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f47534b.m40804s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f47537f.cancel();
        this.f47534b.m40785A();
        if (this.f47534b.m40789d() != this.f47534b.m40792g()) {
            this.f47539h = true;
            this.f47537f.setDuration(666L);
            this.f47537f.start();
        } else {
            this.f47534b.m40805t(0);
            this.f47534b.m40798m();
            this.f47537f.setDuration(1332L);
            this.f47537f.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f47537f.cancel();
        m40775h(0.0f);
        this.f47534b.m40809x(false);
        this.f47534b.m40805t(0);
        this.f47534b.m40798m();
        invalidateSelf();
    }
}
