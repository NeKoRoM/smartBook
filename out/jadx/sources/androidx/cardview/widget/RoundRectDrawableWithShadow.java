package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.cardview.R;

/* JADX INFO: loaded from: classes3.dex */
class RoundRectDrawableWithShadow extends Drawable {

    /* JADX INFO: renamed from: q */
    private static final double f3868q = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: r */
    static RoundRectHelper f3869r;

    /* JADX INFO: renamed from: a */
    private final int f3870a;

    /* JADX INFO: renamed from: c */
    private Paint f3872c;

    /* JADX INFO: renamed from: d */
    private Paint f3873d;

    /* JADX INFO: renamed from: e */
    private final RectF f3874e;

    /* JADX INFO: renamed from: f */
    private float f3875f;

    /* JADX INFO: renamed from: g */
    private Path f3876g;

    /* JADX INFO: renamed from: h */
    private float f3877h;

    /* JADX INFO: renamed from: i */
    private float f3878i;

    /* JADX INFO: renamed from: j */
    private float f3879j;

    /* JADX INFO: renamed from: k */
    private ColorStateList f3880k;

    /* JADX INFO: renamed from: m */
    private final int f3882m;

    /* JADX INFO: renamed from: n */
    private final int f3883n;

    /* JADX INFO: renamed from: l */
    private boolean f3881l = true;

    /* JADX INFO: renamed from: o */
    private boolean f3884o = true;

    /* JADX INFO: renamed from: p */
    private boolean f3885p = false;

    /* JADX INFO: renamed from: b */
    private Paint f3871b = new Paint(5);

    /* JADX INFO: loaded from: classes12.dex */
    interface RoundRectHelper {
        /* JADX INFO: renamed from: a */
        void mo2132a(Canvas canvas, RectF rectF, float f3, Paint paint);
    }

    RoundRectDrawableWithShadow(Resources resources, ColorStateList colorStateList, float f3, float f4, float f5) {
        this.f3882m = resources.getColor(R.color.f3826d);
        this.f3883n = resources.getColor(R.color.f3825c);
        this.f3870a = resources.getDimensionPixelSize(R.dimen.f3827a);
        m2164n(colorStateList);
        Paint paint = new Paint(5);
        this.f3872c = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f3875f = (int) (f3 + 0.5f);
        this.f3874e = new RectF();
        Paint paint2 = new Paint(this.f3872c);
        this.f3873d = paint2;
        paint2.setAntiAlias(false);
        m2165s(f4, f5);
    }

    /* JADX INFO: renamed from: a */
    private void m2159a(Rect rect) {
        float f3 = this.f3877h;
        float f4 = 1.5f * f3;
        this.f3874e.set(rect.left + f3, rect.top + f4, rect.right - f3, rect.bottom - f4);
        m2160b();
    }

    /* JADX INFO: renamed from: b */
    private void m2160b() {
        float f3 = this.f3875f;
        RectF rectF = new RectF(-f3, -f3, f3, f3);
        RectF rectF2 = new RectF(rectF);
        float f4 = this.f3878i;
        rectF2.inset(-f4, -f4);
        Path path = this.f3876g;
        if (path == null) {
            this.f3876g = new Path();
        } else {
            path.reset();
        }
        this.f3876g.setFillType(Path.FillType.EVEN_ODD);
        this.f3876g.moveTo(-this.f3875f, 0.0f);
        this.f3876g.rLineTo(-this.f3878i, 0.0f);
        this.f3876g.arcTo(rectF2, 180.0f, 90.0f, false);
        this.f3876g.arcTo(rectF, 270.0f, -90.0f, false);
        this.f3876g.close();
        float f5 = this.f3875f;
        float f6 = f5 / (this.f3878i + f5);
        Paint paint = this.f3872c;
        float f7 = this.f3875f + this.f3878i;
        int i3 = this.f3882m;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f7, new int[]{i3, i3, this.f3883n}, new float[]{0.0f, f6, 1.0f}, tileMode));
        Paint paint2 = this.f3873d;
        float f8 = this.f3875f;
        float f9 = this.f3878i;
        float f10 = (-f8) + f9;
        float f11 = (-f8) - f9;
        int i4 = this.f3882m;
        paint2.setShader(new LinearGradient(0.0f, f10, 0.0f, f11, new int[]{i4, i4, this.f3883n}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        this.f3873d.setAntiAlias(false);
    }

    /* JADX INFO: renamed from: c */
    static float m2161c(float f3, float f4, boolean z2) {
        return z2 ? (float) (((double) f3) + ((1.0d - f3868q) * ((double) f4))) : f3;
    }

    /* JADX INFO: renamed from: d */
    static float m2162d(float f3, float f4, boolean z2) {
        return z2 ? (float) (((double) (f3 * 1.5f)) + ((1.0d - f3868q) * ((double) f4))) : f3 * 1.5f;
    }

    /* JADX INFO: renamed from: e */
    private void m2163e(Canvas canvas) {
        float f3 = this.f3875f;
        float f4 = (-f3) - this.f3878i;
        float f5 = f3 + this.f3870a + (this.f3879j / 2.0f);
        float f6 = f5 * 2.0f;
        boolean z2 = this.f3874e.width() - f6 > 0.0f;
        boolean z3 = this.f3874e.height() - f6 > 0.0f;
        int iSave = canvas.save();
        RectF rectF = this.f3874e;
        canvas.translate(rectF.left + f5, rectF.top + f5);
        canvas.drawPath(this.f3876g, this.f3872c);
        if (z2) {
            canvas.drawRect(0.0f, f4, this.f3874e.width() - f6, -this.f3875f, this.f3873d);
        }
        canvas.restoreToCount(iSave);
        int iSave2 = canvas.save();
        RectF rectF2 = this.f3874e;
        canvas.translate(rectF2.right - f5, rectF2.bottom - f5);
        canvas.rotate(180.0f);
        canvas.drawPath(this.f3876g, this.f3872c);
        if (z2) {
            canvas.drawRect(0.0f, f4, this.f3874e.width() - f6, (-this.f3875f) + this.f3878i, this.f3873d);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        RectF rectF3 = this.f3874e;
        canvas.translate(rectF3.left + f5, rectF3.bottom - f5);
        canvas.rotate(270.0f);
        canvas.drawPath(this.f3876g, this.f3872c);
        if (z3) {
            canvas.drawRect(0.0f, f4, this.f3874e.height() - f6, -this.f3875f, this.f3873d);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        RectF rectF4 = this.f3874e;
        canvas.translate(rectF4.right - f5, rectF4.top + f5);
        canvas.rotate(90.0f);
        canvas.drawPath(this.f3876g, this.f3872c);
        if (z3) {
            canvas.drawRect(0.0f, f4, this.f3874e.height() - f6, -this.f3875f, this.f3873d);
        }
        canvas.restoreToCount(iSave4);
    }

    /* JADX INFO: renamed from: n */
    private void m2164n(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f3880k = colorStateList;
        this.f3871b.setColor(colorStateList.getColorForState(getState(), this.f3880k.getDefaultColor()));
    }

    /* JADX INFO: renamed from: s */
    private void m2165s(float f3, float f4) {
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f3 + ". Must be >= 0");
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f4 + ". Must be >= 0");
        }
        float fM2166t = m2166t(f3);
        float fM2166t2 = m2166t(f4);
        if (fM2166t > fM2166t2) {
            if (!this.f3885p) {
                this.f3885p = true;
            }
            fM2166t = fM2166t2;
        }
        if (this.f3879j == fM2166t && this.f3877h == fM2166t2) {
            return;
        }
        this.f3879j = fM2166t;
        this.f3877h = fM2166t2;
        this.f3878i = (int) ((fM2166t * 1.5f) + this.f3870a + 0.5f);
        this.f3881l = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: t */
    private int m2166t(float f3) {
        int i3 = (int) (f3 + 0.5f);
        return i3 % 2 == 1 ? i3 - 1 : i3;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f3881l) {
            m2159a(getBounds());
            this.f3881l = false;
        }
        canvas.translate(0.0f, this.f3879j / 2.0f);
        m2163e(canvas);
        canvas.translate(0.0f, (-this.f3879j) / 2.0f);
        f3869r.mo2132a(canvas, this.f3874e, this.f3875f, this.f3871b);
    }

    /* JADX INFO: renamed from: f */
    ColorStateList m2167f() {
        return this.f3880k;
    }

    /* JADX INFO: renamed from: g */
    float m2168g() {
        return this.f3875f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(m2162d(this.f3877h, this.f3875f, this.f3884o));
        int iCeil2 = (int) Math.ceil(m2161c(this.f3877h, this.f3875f, this.f3884o));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    /* JADX INFO: renamed from: h */
    void m2169h(Rect rect) {
        getPadding(rect);
    }

    /* JADX INFO: renamed from: i */
    float m2170i() {
        return this.f3877h;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f3880k;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    /* JADX INFO: renamed from: j */
    float m2171j() {
        float f3 = this.f3877h;
        return (Math.max(f3, this.f3875f + this.f3870a + ((f3 * 1.5f) / 2.0f)) * 2.0f) + (((this.f3877h * 1.5f) + this.f3870a) * 2.0f);
    }

    /* JADX INFO: renamed from: k */
    float m2172k() {
        float f3 = this.f3877h;
        return (Math.max(f3, this.f3875f + this.f3870a + (f3 / 2.0f)) * 2.0f) + ((this.f3877h + this.f3870a) * 2.0f);
    }

    /* JADX INFO: renamed from: l */
    float m2173l() {
        return this.f3879j;
    }

    /* JADX INFO: renamed from: m */
    void m2174m(boolean z2) {
        this.f3884o = z2;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: o */
    void m2175o(ColorStateList colorStateList) {
        m2164n(colorStateList);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f3881l = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.f3880k;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.f3871b.getColor() == colorForState) {
            return false;
        }
        this.f3871b.setColor(colorForState);
        this.f3881l = true;
        invalidateSelf();
        return true;
    }

    /* JADX INFO: renamed from: p */
    void m2176p(float f3) {
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f3 + ". Must be >= 0");
        }
        float f4 = (int) (f3 + 0.5f);
        if (this.f3875f == f4) {
            return;
        }
        this.f3875f = f4;
        this.f3881l = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: q */
    void m2177q(float f3) {
        m2165s(this.f3879j, f3);
    }

    /* JADX INFO: renamed from: r */
    void m2178r(float f3) {
        m2165s(f3, this.f3877h);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f3871b.setAlpha(i3);
        this.f3872c.setAlpha(i3);
        this.f3873d.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3871b.setColorFilter(colorFilter);
    }
}
