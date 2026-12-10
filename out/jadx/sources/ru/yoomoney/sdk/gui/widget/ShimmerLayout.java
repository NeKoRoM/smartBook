package ru.yoomoney.sdk.gui.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.core.content.ContextCompat;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;

/* JADX INFO: loaded from: classes6.dex */
public class ShimmerLayout extends FrameLayout {

    /* JADX INFO: renamed from: b */
    private int f190357b;

    /* JADX INFO: renamed from: c */
    private Rect f190358c;

    /* JADX INFO: renamed from: d */
    private Paint f190359d;

    /* JADX INFO: renamed from: f */
    private ValueAnimator f190360f;

    /* JADX INFO: renamed from: g */
    private Bitmap f190361g;

    /* JADX INFO: renamed from: h */
    private Bitmap f190362h;

    /* JADX INFO: renamed from: i */
    private Canvas f190363i;

    /* JADX INFO: renamed from: j */
    private boolean f190364j;

    /* JADX INFO: renamed from: k */
    private boolean f190365k;

    /* JADX INFO: renamed from: l */
    private boolean f190366l;

    /* JADX INFO: renamed from: m */
    private int f190367m;

    /* JADX INFO: renamed from: n */
    private int f190368n;

    /* JADX INFO: renamed from: o */
    private int f190369o;

    /* JADX INFO: renamed from: p */
    private int f190370p;

    /* JADX INFO: renamed from: q */
    private float f190371q;

    /* JADX INFO: renamed from: r */
    private float f190372r;

    /* JADX INFO: renamed from: s */
    private ViewTreeObserver.OnPreDrawListener f190373s;

    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShimmerLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f190200w3, 0, 0);
        try {
            this.f190369o = typedArrayObtainStyledAttributes.getInteger(R.styleable.f190205x3, 20);
            this.f190367m = typedArrayObtainStyledAttributes.getInteger(R.styleable.f190210y3, 1250);
            this.f190368n = typedArrayObtainStyledAttributes.getColor(R.styleable.f189973B3, m166339h(R.color.f189812d));
            this.f190370p = typedArrayObtainStyledAttributes.getColor(R.styleable.f189968A3, -1);
            this.f190366l = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f190215z3, false);
            this.f190371q = typedArrayObtainStyledAttributes.getFloat(R.styleable.f189983D3, 0.5f);
            this.f190372r = typedArrayObtainStyledAttributes.getFloat(R.styleable.f189978C3, 0.1f);
            this.f190364j = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f189988E3, false);
            typedArrayObtainStyledAttributes.recycle();
            setMaskWidth(this.f190371q);
            setGradientCenterColorWidth(this.f190372r);
            setShimmerAngle(this.f190369o);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private Rect m166333b() {
        return new Rect(0, 0, m166334c(), getHeight());
    }

    /* JADX INFO: renamed from: c */
    private int m166334c() {
        return (int) ((((((double) getWidth()) / 2.0d) * ((double) this.f190371q)) / Math.cos(Math.toRadians(Math.abs(this.f190369o)))) + (((double) getHeight()) * Math.tan(Math.toRadians(Math.abs(this.f190369o)))));
    }

    /* JADX INFO: renamed from: d */
    private Bitmap m166335d(int i3, int i4) {
        return Bitmap.createBitmap(i3, i4, Bitmap.Config.ALPHA_8);
    }

    /* JADX INFO: renamed from: e */
    private void m166336e() {
        if (this.f190359d != null) {
            return;
        }
        int iM166341j = m166341j(this.f190368n);
        float width = (getWidth() / 2.0f) * this.f190371q;
        float height = this.f190369o >= 0 ? getHeight() : 0.0f;
        float fCos = ((float) Math.cos(Math.toRadians(this.f190369o))) * width;
        float fSin = height + (((float) Math.sin(Math.toRadians(this.f190369o))) * width);
        int i3 = this.f190368n;
        int[] iArr = {iM166341j, i3, i3, iM166341j};
        float[] gradientColorDistribution = getGradientColorDistribution();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        ComposeShader composeShader = new ComposeShader(new LinearGradient(0.0f, height, fCos, fSin, iArr, gradientColorDistribution, tileMode), new BitmapShader(this.f190361g, tileMode, tileMode), PorterDuff.Mode.DST_IN);
        Paint paint = new Paint();
        this.f190359d = paint;
        paint.setAntiAlias(true);
        this.f190359d.setDither(true);
        this.f190359d.setFilterBitmap(true);
        this.f190359d.setShader(composeShader);
    }

    /* JADX INFO: renamed from: f */
    private void m166337f(Canvas canvas) {
        super.dispatchDraw(canvas);
        Bitmap maskBitmap = getMaskBitmap();
        this.f190361g = maskBitmap;
        if (maskBitmap == null) {
            return;
        }
        if (this.f190363i == null) {
            this.f190363i = new Canvas(this.f190361g);
        }
        this.f190363i.drawColor(0, PorterDuff.Mode.CLEAR);
        this.f190363i.save();
        this.f190363i.translate(-this.f190357b, 0.0f);
        super.dispatchDraw(this.f190363i);
        this.f190363i.restore();
        m166338g(canvas);
        this.f190361g = null;
    }

    /* JADX INFO: renamed from: g */
    private void m166338g(Canvas canvas) {
        m166336e();
        canvas.save();
        canvas.translate(this.f190357b, 0.0f);
        Rect rect = this.f190358c;
        canvas.drawRect(rect.left, 0.0f, rect.width(), this.f190358c.height(), this.f190359d);
        canvas.restore();
    }

    private float[] getGradientColorDistribution() {
        float[] fArr = {0.0f, 0.5f - (f / 2.0f), (f / 2.0f) + 0.5f, 1.0f};
        float f3 = this.f190372r;
        return fArr;
    }

    private Bitmap getMaskBitmap() {
        if (this.f190362h == null) {
            this.f190362h = m166335d(this.f190358c.width(), getHeight());
        }
        return this.f190362h;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator valueAnimator = this.f190360f;
        if (valueAnimator != null) {
            return valueAnimator;
        }
        if (this.f190358c == null) {
            this.f190358c = m166333b();
        }
        int width = getWidth();
        final int i3 = getWidth() > this.f190358c.width() ? -width : -this.f190358c.width();
        final int iWidth = this.f190358c.width();
        int i4 = width - i3;
        ValueAnimator valueAnimatorOfInt = this.f190364j ? ValueAnimator.ofInt(i4, 0) : ValueAnimator.ofInt(0, i4);
        this.f190360f = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(this.f190367m);
        this.f190360f.setRepeatCount(-1);
        this.f190360f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ru.yoomoney.sdk.gui.widget.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f190398a.m166340i(i3, iWidth, valueAnimator2);
            }
        });
        return this.f190360f;
    }

    /* JADX INFO: renamed from: h */
    private int m166339h(int i3) {
        return Build.VERSION.SDK_INT >= 23 ? getContext().getColor(i3) : ContextCompat.getColor(getContext(), i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m166340i(int i3, int i4, ValueAnimator valueAnimator) {
        int iIntValue = i3 + ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.f190357b = iIntValue;
        if (iIntValue + i4 >= 0) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: j */
    private int m166341j(int i3) {
        return Color.argb(0, Color.red(i3), Color.green(i3), Color.blue(i3));
    }

    /* JADX INFO: renamed from: k */
    private void m166342k() {
        this.f190363i = null;
        Bitmap bitmap = this.f190362h;
        if (bitmap != null) {
            bitmap.recycle();
            this.f190362h = null;
        }
    }

    /* JADX INFO: renamed from: l */
    private void m166343l() {
        if (this.f190365k) {
            m166344m();
            m166345n();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m166344m() {
        ValueAnimator valueAnimator = this.f190360f;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.f190360f.removeAllUpdateListeners();
        }
        this.f190360f = null;
        this.f190359d = null;
        this.f190365k = false;
        m166342k();
    }

    private void setGradientCenterColorWidth(@FloatRange float f3) {
        if (f3 <= 0.0f || 1.0f <= f3) {
            throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", (byte) 0, (byte) 1));
        }
        this.f190372r = f3;
        m166343l();
    }

    private void setMaskWidth(@FloatRange float f3) {
        if (f3 <= 0.0f || 1.0f < f3) {
            throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", (byte) 0, (byte) 1));
        }
        this.f190371q = f3;
        m166343l();
    }

    private void setShimmerAngle(@IntRange int i3) {
        if (i3 < -45 || 45 < i3) {
            throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", (byte) -45, (byte) 45));
        }
        this.f190369o = i3;
        m166343l();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (!this.f190365k || getWidth() <= 0 || getHeight() <= 0) {
            super.dispatchDraw(canvas);
        } else {
            m166337f(canvas);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m166345n() {
        if (this.f190365k) {
            return;
        }
        if (getWidth() == 0) {
            this.f190373s = new ViewTreeObserver.OnPreDrawListener() { // from class: ru.yoomoney.sdk.gui.widget.ShimmerLayout.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    ShimmerLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
                    ShimmerLayout.this.m166345n();
                    return true;
                }
            };
            getViewTreeObserver().addOnPreDrawListener(this.f190373s);
        } else {
            getShimmerAnimation().start();
            this.f190365k = true;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m166346o() {
        if (this.f190373s != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f190373s);
        }
        m166344m();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i3 = this.f190370p;
        if (i3 != -1) {
            m166347p(i3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m166346o();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (this.f190366l && getVisibility() == 0) {
            m166345n();
        }
    }

    /* JADX INFO: renamed from: p */
    public void m166347p(int i3) {
        Drawable background = getBackground();
        if (background != null) {
            DrawableExtensions.m166259a(background, i3);
        }
    }

    public void setAnimationReversed(boolean z2) {
        this.f190364j = z2;
        m166343l();
    }

    public void setShimmerAnimationDuration(int i3) {
        this.f190367m = i3;
        m166343l();
    }

    public void setShimmerColor(int i3) {
        this.f190368n = i3;
        m166343l();
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        if (i3 != 0) {
            m166346o();
        } else if (this.f190366l) {
            m166345n();
        }
    }
}
