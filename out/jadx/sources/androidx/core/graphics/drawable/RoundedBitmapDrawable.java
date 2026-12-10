package androidx.core.graphics.drawable;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class RoundedBitmapDrawable extends Drawable {

    /* JADX INFO: renamed from: a */
    final Bitmap f35551a;

    /* JADX INFO: renamed from: b */
    private int f35552b;

    /* JADX INFO: renamed from: c */
    private final Paint f35553c;

    /* JADX INFO: renamed from: d */
    private final BitmapShader f35554d;

    /* JADX INFO: renamed from: e */
    private final Matrix f35555e;

    /* JADX INFO: renamed from: f */
    private float f35556f;

    /* JADX INFO: renamed from: g */
    final Rect f35557g;

    /* JADX INFO: renamed from: h */
    private final RectF f35558h;

    /* JADX INFO: renamed from: i */
    private boolean f35559i;

    /* JADX INFO: renamed from: j */
    private boolean f35560j;

    /* JADX INFO: renamed from: k */
    private int f35561k;

    /* JADX INFO: renamed from: l */
    private int f35562l;

    /* JADX INFO: renamed from: c */
    private static boolean m27253c(float f3) {
        return f3 > 0.05f;
    }

    /* JADX INFO: renamed from: d */
    private void m27254d() {
        this.f35556f = Math.min(this.f35562l, this.f35561k) / 2;
    }

    /* JADX INFO: renamed from: a */
    public float m27255a() {
        return this.f35556f;
    }

    /* JADX INFO: renamed from: b */
    void mo27256b(int i3, int i4, int i5, Rect rect, Rect rect2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f35551a;
        if (bitmap == null) {
            return;
        }
        m27257e();
        if (this.f35553c.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f35557g, this.f35553c);
            return;
        }
        RectF rectF = this.f35558h;
        float f3 = this.f35556f;
        canvas.drawRoundRect(rectF, f3, f3, this.f35553c);
    }

    /* JADX INFO: renamed from: e */
    void m27257e() {
        if (this.f35559i) {
            if (this.f35560j) {
                int iMin = Math.min(this.f35561k, this.f35562l);
                mo27256b(this.f35552b, iMin, iMin, getBounds(), this.f35557g);
                int iMin2 = Math.min(this.f35557g.width(), this.f35557g.height());
                this.f35557g.inset(Math.max(0, (this.f35557g.width() - iMin2) / 2), Math.max(0, (this.f35557g.height() - iMin2) / 2));
                this.f35556f = iMin2 * 0.5f;
            } else {
                mo27256b(this.f35552b, this.f35561k, this.f35562l, getBounds(), this.f35557g);
            }
            this.f35558h.set(this.f35557g);
            if (this.f35554d != null) {
                Matrix matrix = this.f35555e;
                RectF rectF = this.f35558h;
                matrix.setTranslate(rectF.left, rectF.top);
                this.f35555e.preScale(this.f35558h.width() / this.f35551a.getWidth(), this.f35558h.height() / this.f35551a.getHeight());
                this.f35554d.setLocalMatrix(this.f35555e);
                this.f35553c.setShader(this.f35554d);
            }
            this.f35559i = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f35553c.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f35553c.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f35562l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f35561k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f35552b != 119 || this.f35560j || (bitmap = this.f35551a) == null || bitmap.hasAlpha() || this.f35553c.getAlpha() < 255 || m27253c(this.f35556f)) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f35560j) {
            m27254d();
        }
        this.f35559i = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        if (i3 != this.f35553c.getAlpha()) {
            this.f35553c.setAlpha(i3);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f35553c.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z2) {
        this.f35553c.setDither(z2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z2) {
        this.f35553c.setFilterBitmap(z2);
        invalidateSelf();
    }
}
