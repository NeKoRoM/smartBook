package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes8.dex */
@RequiresApi
class RoundRectDrawable extends Drawable {

    /* JADX INFO: renamed from: a */
    private float f3857a;

    /* JADX INFO: renamed from: c */
    private final RectF f3859c;

    /* JADX INFO: renamed from: d */
    private final Rect f3860d;

    /* JADX INFO: renamed from: e */
    private float f3861e;

    /* JADX INFO: renamed from: h */
    private ColorStateList f3864h;

    /* JADX INFO: renamed from: i */
    private PorterDuffColorFilter f3865i;

    /* JADX INFO: renamed from: j */
    private ColorStateList f3866j;

    /* JADX INFO: renamed from: f */
    private boolean f3862f = false;

    /* JADX INFO: renamed from: g */
    private boolean f3863g = true;

    /* JADX INFO: renamed from: k */
    private PorterDuff.Mode f3867k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    private final Paint f3858b = new Paint(5);

    RoundRectDrawable(ColorStateList colorStateList, float f3) {
        this.f3857a = f3;
        m2151e(colorStateList);
        this.f3859c = new RectF();
        this.f3860d = new Rect();
    }

    /* JADX INFO: renamed from: a */
    private PorterDuffColorFilter m2150a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* JADX INFO: renamed from: e */
    private void m2151e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f3864h = colorStateList;
        this.f3858b.setColor(colorStateList.getColorForState(getState(), this.f3864h.getDefaultColor()));
    }

    /* JADX INFO: renamed from: i */
    private void m2152i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f3859c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f3860d.set(rect);
        if (this.f3862f) {
            this.f3860d.inset((int) Math.ceil(RoundRectDrawableWithShadow.m2161c(this.f3861e, this.f3857a, this.f3863g)), (int) Math.ceil(RoundRectDrawableWithShadow.m2162d(this.f3861e, this.f3857a, this.f3863g)));
            this.f3859c.set(this.f3860d);
        }
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m2153b() {
        return this.f3864h;
    }

    /* JADX INFO: renamed from: c */
    float m2154c() {
        return this.f3861e;
    }

    /* JADX INFO: renamed from: d */
    public float m2155d() {
        return this.f3857a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z2;
        Paint paint = this.f3858b;
        if (this.f3865i == null || paint.getColorFilter() != null) {
            z2 = false;
        } else {
            paint.setColorFilter(this.f3865i);
            z2 = true;
        }
        RectF rectF = this.f3859c;
        float f3 = this.f3857a;
        canvas.drawRoundRect(rectF, f3, f3, paint);
        if (z2) {
            paint.setColorFilter(null);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m2156f(ColorStateList colorStateList) {
        m2151e(colorStateList);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: g */
    void m2157g(float f3, boolean z2, boolean z3) {
        if (f3 == this.f3861e && this.f3862f == z2 && this.f3863g == z3) {
            return;
        }
        this.f3861e = f3;
        this.f3862f = z2;
        this.f3863g = z3;
        m2152i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f3860d, this.f3857a);
    }

    /* JADX INFO: renamed from: h */
    void m2158h(float f3) {
        if (f3 == this.f3857a) {
            return;
        }
        this.f3857a = f3;
        m2152i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f3866j;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f3864h) != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m2152i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f3864h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z2 = colorForState != this.f3858b.getColor();
        if (z2) {
            this.f3858b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f3866j;
        if (colorStateList2 == null || (mode = this.f3867k) == null) {
            return z2;
        }
        this.f3865i = m2150a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f3858b.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3858b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3866j = colorStateList;
        this.f3865i = m2150a(colorStateList, this.f3867k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f3867k = mode;
        this.f3865i = m2150a(this.f3866j, mode);
        invalidateSelf();
    }
}
