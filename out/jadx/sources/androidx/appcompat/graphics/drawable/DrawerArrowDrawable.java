package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class DrawerArrowDrawable extends Drawable {

    /* JADX INFO: renamed from: m */
    private static final float f2544m = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a */
    private final Paint f2545a;

    /* JADX INFO: renamed from: b */
    private float f2546b;

    /* JADX INFO: renamed from: c */
    private float f2547c;

    /* JADX INFO: renamed from: d */
    private float f2548d;

    /* JADX INFO: renamed from: e */
    private float f2549e;

    /* JADX INFO: renamed from: f */
    private boolean f2550f;

    /* JADX INFO: renamed from: g */
    private final Path f2551g;

    /* JADX INFO: renamed from: h */
    private final int f2552h;

    /* JADX INFO: renamed from: i */
    private boolean f2553i;

    /* JADX INFO: renamed from: j */
    private float f2554j;

    /* JADX INFO: renamed from: k */
    private float f2555k;

    /* JADX INFO: renamed from: l */
    private int f2556l;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ArrowDirection {
    }

    public DrawerArrowDrawable(Context context) {
        Paint paint = new Paint();
        this.f2545a = paint;
        this.f2551g = new Path();
        this.f2553i = false;
        this.f2556l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, R.styleable.f2000b1, R.attr.f1657C, R.style.f1858b);
        m945d(typedArrayObtainStyledAttributes.getColor(R.styleable.f2023f1, 0));
        m944c(typedArrayObtainStyledAttributes.getDimension(R.styleable.f2043j1, 0.0f));
        m947f(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f2038i1, true));
        m946e(Math.round(typedArrayObtainStyledAttributes.getDimension(R.styleable.f2033h1, 0.0f)));
        this.f2552h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f2028g1, 0);
        this.f2547c = Math.round(typedArrayObtainStyledAttributes.getDimension(R.styleable.f2018e1, 0.0f));
        this.f2546b = Math.round(typedArrayObtainStyledAttributes.getDimension(R.styleable.f2006c1, 0.0f));
        this.f2548d = typedArrayObtainStyledAttributes.getDimension(R.styleable.f2012d1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: b */
    private static float m942b(float f3, float f4, float f5) {
        return f3 + ((f4 - f3) * f5);
    }

    /* JADX INFO: renamed from: a */
    public float m943a() {
        return this.f2554j;
    }

    /* JADX INFO: renamed from: c */
    public void m944c(float f3) {
        if (this.f2545a.getStrokeWidth() != f3) {
            this.f2545a.setStrokeWidth(f3);
            this.f2555k = (float) (((double) (f3 / 2.0f)) * Math.cos(f2544m));
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m945d(int i3) {
        if (i3 != this.f2545a.getColor()) {
            this.f2545a.setColor(i3);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i3 = this.f2556l;
        boolean z2 = false;
        if (i3 != 0 && (i3 == 1 || (i3 == 3 ? DrawableCompat.m27187f(this) == 0 : DrawableCompat.m27187f(this) == 1))) {
            z2 = true;
        }
        float f3 = this.f2546b;
        float fM942b = m942b(this.f2547c, (float) Math.sqrt(f3 * f3 * 2.0f), this.f2554j);
        float fM942b2 = m942b(this.f2547c, this.f2548d, this.f2554j);
        float fRound = Math.round(m942b(0.0f, this.f2555k, this.f2554j));
        float fM942b3 = m942b(0.0f, f2544m, this.f2554j);
        float fM942b4 = m942b(z2 ? 0.0f : -180.0f, z2 ? 180.0f : 0.0f, this.f2554j);
        double d3 = fM942b;
        double d4 = fM942b3;
        boolean z3 = z2;
        float fRound2 = Math.round(Math.cos(d4) * d3);
        float fRound3 = Math.round(d3 * Math.sin(d4));
        this.f2551g.rewind();
        float fM942b5 = m942b(this.f2549e + this.f2545a.getStrokeWidth(), -this.f2555k, this.f2554j);
        float f4 = (-fM942b2) / 2.0f;
        this.f2551g.moveTo(f4 + fRound, 0.0f);
        this.f2551g.rLineTo(fM942b2 - (fRound * 2.0f), 0.0f);
        this.f2551g.moveTo(f4, fM942b5);
        this.f2551g.rLineTo(fRound2, fRound3);
        this.f2551g.moveTo(f4, -fM942b5);
        this.f2551g.rLineTo(fRound2, -fRound3);
        this.f2551g.close();
        canvas.save();
        float strokeWidth = this.f2545a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f5 = this.f2549e;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (2.0f * f5))) / 4) * 2) + (strokeWidth * 1.5f) + f5);
        if (this.f2550f) {
            canvas.rotate(fM942b4 * (this.f2553i ^ z3 ? -1 : 1));
        } else if (z3) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f2551g, this.f2545a);
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public void m946e(float f3) {
        if (f3 != this.f2549e) {
            this.f2549e = f3;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m947f(boolean z2) {
        if (this.f2550f != z2) {
            this.f2550f = z2;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m948g(boolean z2) {
        if (this.f2553i != z2) {
            this.f2553i = z2;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f2552h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f2552h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        if (i3 != this.f2545a.getAlpha()) {
            this.f2545a.setAlpha(i3);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2545a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(@FloatRange float f3) {
        if (this.f2554j != f3) {
            this.f2554j = f3;
            invalidateSelf();
        }
    }
}
