package androidx.constraintlayout.utils.widget;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageButton;

/* JADX INFO: loaded from: classes8.dex */
public class ImageFilterButton extends AppCompatImageButton {

    /* JADX INFO: renamed from: f */
    private ImageFilterView.ImageMatrix f33851f;

    /* JADX INFO: renamed from: g */
    private float f33852g;

    /* JADX INFO: renamed from: h */
    private float f33853h;

    /* JADX INFO: renamed from: i */
    private float f33854i;

    /* JADX INFO: renamed from: j */
    private Path f33855j;

    /* JADX INFO: renamed from: k */
    ViewOutlineProvider f33856k;

    /* JADX INFO: renamed from: l */
    RectF f33857l;

    /* JADX INFO: renamed from: m */
    Drawable[] f33858m;

    /* JADX INFO: renamed from: n */
    LayerDrawable f33859n;

    /* JADX INFO: renamed from: o */
    private boolean f33860o;

    /* JADX INFO: renamed from: p */
    private Drawable f33861p;

    /* JADX INFO: renamed from: q */
    private Drawable f33862q;

    /* JADX INFO: renamed from: r */
    private float f33863r;

    /* JADX INFO: renamed from: s */
    private float f33864s;

    /* JADX INFO: renamed from: t */
    private float f33865t;

    /* JADX INFO: renamed from: u */
    private float f33866u;

    /* JADX INFO: renamed from: c */
    private void m26077c() {
        if (Float.isNaN(this.f33863r) && Float.isNaN(this.f33864s) && Float.isNaN(this.f33865t) && Float.isNaN(this.f33866u)) {
            return;
        }
        float f3 = Float.isNaN(this.f33863r) ? 0.0f : this.f33863r;
        float f4 = Float.isNaN(this.f33864s) ? 0.0f : this.f33864s;
        float f5 = Float.isNaN(this.f33865t) ? 1.0f : this.f33865t;
        float f6 = Float.isNaN(this.f33866u) ? 0.0f : this.f33866u;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f7 = f5 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f7, f7);
        float f8 = intrinsicWidth * f7;
        float f9 = f7 * intrinsicHeight;
        matrix.postTranslate((((f3 * (width - f8)) + width) - f8) * 0.5f, (((f4 * (height - f9)) + height) - f9) * 0.5f);
        matrix.postRotate(f6, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX INFO: renamed from: d */
    private void m26078d() {
        if (Float.isNaN(this.f33863r) && Float.isNaN(this.f33864s) && Float.isNaN(this.f33865t) && Float.isNaN(this.f33866u)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m26077c();
        }
    }

    private void setOverlay(boolean z2) {
        this.f33860o = z2;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.f33851f.f33892f;
    }

    public float getCrossfade() {
        return this.f33852g;
    }

    public float getImagePanX() {
        return this.f33863r;
    }

    public float getImagePanY() {
        return this.f33864s;
    }

    public float getImageRotate() {
        return this.f33866u;
    }

    public float getImageZoom() {
        return this.f33865t;
    }

    public float getRound() {
        return this.f33854i;
    }

    public float getRoundPercent() {
        return this.f33853h;
    }

    public float getSaturation() {
        return this.f33851f.f33891e;
    }

    public float getWarmth() {
        return this.f33851f.f33893g;
    }

    @Override // android.view.View
    public void layout(int i3, int i4, int i5, int i6) {
        super.layout(i3, i4, i5, i6);
        m26077c();
    }

    public void setAltImageResource(int i3) {
        Drawable drawableMutate = AppCompatResources.m875b(getContext(), i3).mutate();
        this.f33861p = drawableMutate;
        Drawable[] drawableArr = this.f33858m;
        drawableArr[0] = this.f33862q;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f33858m);
        this.f33859n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f33852g);
    }

    public void setBrightness(float f3) {
        ImageFilterView.ImageMatrix imageMatrix = this.f33851f;
        imageMatrix.f33890d = f3;
        imageMatrix.m26086c(this);
    }

    public void setContrast(float f3) {
        ImageFilterView.ImageMatrix imageMatrix = this.f33851f;
        imageMatrix.f33892f = f3;
        imageMatrix.m26086c(this);
    }

    public void setCrossfade(float f3) {
        this.f33852g = f3;
        if (this.f33858m != null) {
            if (!this.f33860o) {
                this.f33859n.getDrawable(0).setAlpha((int) ((1.0f - this.f33852g) * 255.0f));
            }
            this.f33859n.getDrawable(1).setAlpha((int) (this.f33852g * 255.0f));
            super.setImageDrawable(this.f33859n);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f33861p == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f33862q = drawableMutate;
        Drawable[] drawableArr = this.f33858m;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f33861p;
        LayerDrawable layerDrawable = new LayerDrawable(this.f33858m);
        this.f33859n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f33852g);
    }

    public void setImagePanX(float f3) {
        this.f33863r = f3;
        m26078d();
    }

    public void setImagePanY(float f3) {
        this.f33864s = f3;
        m26078d();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int i3) {
        if (this.f33861p == null) {
            super.setImageResource(i3);
            return;
        }
        Drawable drawableMutate = AppCompatResources.m875b(getContext(), i3).mutate();
        this.f33862q = drawableMutate;
        Drawable[] drawableArr = this.f33858m;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f33861p;
        LayerDrawable layerDrawable = new LayerDrawable(this.f33858m);
        this.f33859n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f33852g);
    }

    public void setImageRotate(float f3) {
        this.f33866u = f3;
        m26078d();
    }

    public void setImageZoom(float f3) {
        this.f33865t = f3;
        m26078d();
    }

    @RequiresApi
    public void setRound(float f3) {
        if (Float.isNaN(f3)) {
            this.f33854i = f3;
            float f4 = this.f33853h;
            this.f33853h = -1.0f;
            setRoundPercent(f4);
            return;
        }
        boolean z2 = this.f33854i != f3;
        this.f33854i = f3;
        if (f3 != 0.0f) {
            if (this.f33855j == null) {
                this.f33855j = new Path();
            }
            if (this.f33857l == null) {
                this.f33857l = new RectF();
            }
            if (this.f33856k == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.f33854i);
                    }
                };
                this.f33856k = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.f33857l.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f33855j.reset();
            Path path = this.f33855j;
            RectF rectF = this.f33857l;
            float f5 = this.f33854i;
            path.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z2) {
            invalidateOutline();
        }
    }

    @RequiresApi
    public void setRoundPercent(float f3) {
        boolean z2 = this.f33853h != f3;
        this.f33853h = f3;
        if (f3 != 0.0f) {
            if (this.f33855j == null) {
                this.f33855j = new Path();
            }
            if (this.f33857l == null) {
                this.f33857l = new RectF();
            }
            if (this.f33856k == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterButton.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = ImageFilterButton.this.getWidth();
                        int height = ImageFilterButton.this.getHeight();
                        outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterButton.this.f33853h) / 2.0f);
                    }
                };
                this.f33856k = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f33853h) / 2.0f;
            this.f33857l.set(0.0f, 0.0f, width, height);
            this.f33855j.reset();
            this.f33855j.addRoundRect(this.f33857l, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z2) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f3) {
        ImageFilterView.ImageMatrix imageMatrix = this.f33851f;
        imageMatrix.f33891e = f3;
        imageMatrix.m26086c(this);
    }

    public void setWarmth(float f3) {
        ImageFilterView.ImageMatrix imageMatrix = this.f33851f;
        imageMatrix.f33893g = f3;
        imageMatrix.m26086c(this);
    }
}
