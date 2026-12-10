package com.google.android.material.floatingactionbutton;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
class BorderDrawable extends Drawable {

    /* JADX INFO: renamed from: b */
    private final Paint f83379b;

    /* JADX INFO: renamed from: h */
    float f83385h;

    /* JADX INFO: renamed from: i */
    private int f83386i;

    /* JADX INFO: renamed from: j */
    private int f83387j;

    /* JADX INFO: renamed from: k */
    private int f83388k;

    /* JADX INFO: renamed from: l */
    private int f83389l;

    /* JADX INFO: renamed from: m */
    private int f83390m;

    /* JADX INFO: renamed from: o */
    private ShapeAppearanceModel f83392o;

    /* JADX INFO: renamed from: p */
    private ColorStateList f83393p;

    /* JADX INFO: renamed from: a */
    private final ShapeAppearancePathProvider f83378a = ShapeAppearancePathProvider.m77662k();

    /* JADX INFO: renamed from: c */
    private final Path f83380c = new Path();

    /* JADX INFO: renamed from: d */
    private final Rect f83381d = new Rect();

    /* JADX INFO: renamed from: e */
    private final RectF f83382e = new RectF();

    /* JADX INFO: renamed from: f */
    private final RectF f83383f = new RectF();

    /* JADX INFO: renamed from: g */
    private final BorderState f83384g = new BorderState();

    /* JADX INFO: renamed from: n */
    private boolean f83391n = true;

    /* JADX INFO: loaded from: classes6.dex */
    private class BorderState extends Drawable.ConstantState {
        private BorderState() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return BorderDrawable.this;
        }
    }

    BorderDrawable(ShapeAppearanceModel shapeAppearanceModel) {
        this.f83392o = shapeAppearanceModel;
        Paint paint = new Paint(1);
        this.f83379b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    /* JADX INFO: renamed from: a */
    private Shader m76595a() {
        Rect rect = this.f83381d;
        copyBounds(rect);
        float fHeight = this.f83385h / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{ColorUtils.m27083j(this.f83386i, this.f83390m), ColorUtils.m27083j(this.f83387j, this.f83390m), ColorUtils.m27083j(ColorUtils.m27088o(this.f83387j, 0), this.f83390m), ColorUtils.m27083j(ColorUtils.m27088o(this.f83389l, 0), this.f83390m), ColorUtils.m27083j(this.f83389l, this.f83390m), ColorUtils.m27083j(this.f83388k, this.f83390m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* JADX INFO: renamed from: b */
    protected RectF m76596b() {
        this.f83383f.set(getBounds());
        return this.f83383f;
    }

    /* JADX INFO: renamed from: c */
    void m76597c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f83390m = colorStateList.getColorForState(getState(), this.f83390m);
        }
        this.f83393p = colorStateList;
        this.f83391n = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: d */
    public void m76598d(float f3) {
        if (this.f83385h != f3) {
            this.f83385h = f3;
            this.f83379b.setStrokeWidth(f3 * 1.3333f);
            this.f83391n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f83391n) {
            this.f83379b.setShader(m76595a());
            this.f83391n = false;
        }
        float strokeWidth = this.f83379b.getStrokeWidth() / 2.0f;
        copyBounds(this.f83381d);
        this.f83382e.set(this.f83381d);
        float fMin = Math.min(this.f83392o.m77611r().mo77508a(m76596b()), this.f83382e.width() / 2.0f);
        if (this.f83392o.m77614u(m76596b())) {
            this.f83382e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f83382e, fMin, fMin, this.f83379b);
        }
    }

    /* JADX INFO: renamed from: e */
    void m76599e(int i3, int i4, int i5, int i6) {
        this.f83386i = i3;
        this.f83387j = i4;
        this.f83388k = i5;
        this.f83389l = i6;
    }

    /* JADX INFO: renamed from: f */
    public void m76600f(ShapeAppearanceModel shapeAppearanceModel) {
        this.f83392o = shapeAppearanceModel;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f83384g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f83385h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f83392o.m77614u(m76596b())) {
            outline.setRoundRect(getBounds(), this.f83392o.m77611r().mo77508a(m76596b()));
        } else {
            copyBounds(this.f83381d);
            this.f83382e.set(this.f83381d);
            this.f83378a.m77666d(this.f83392o, 1.0f, this.f83382e, this.f83380c);
            DrawableUtils.m76557l(outline, this.f83380c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f83392o.m77614u(m76596b())) {
            return true;
        }
        int iRound = Math.round(this.f83385h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f83393p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f83391n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f83393p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f83390m)) != this.f83390m) {
            this.f83391n = true;
            this.f83390m = colorForState;
        }
        if (this.f83391n) {
            invalidateSelf();
        }
        return this.f83391n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f83379b.setAlpha(i3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f83379b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
