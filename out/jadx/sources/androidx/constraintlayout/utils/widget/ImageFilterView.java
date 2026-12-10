package androidx.constraintlayout.utils.widget;

import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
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
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes3.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: b */
    private ImageMatrix f33869b;

    /* JADX INFO: renamed from: c */
    private boolean f33870c;

    /* JADX INFO: renamed from: d */
    private Drawable f33871d;

    /* JADX INFO: renamed from: f */
    private Drawable f33872f;

    /* JADX INFO: renamed from: g */
    private float f33873g;

    /* JADX INFO: renamed from: h */
    private float f33874h;

    /* JADX INFO: renamed from: i */
    private float f33875i;

    /* JADX INFO: renamed from: j */
    private Path f33876j;

    /* JADX INFO: renamed from: k */
    ViewOutlineProvider f33877k;

    /* JADX INFO: renamed from: l */
    RectF f33878l;

    /* JADX INFO: renamed from: m */
    Drawable[] f33879m;

    /* JADX INFO: renamed from: n */
    LayerDrawable f33880n;

    /* JADX INFO: renamed from: o */
    float f33881o;

    /* JADX INFO: renamed from: p */
    float f33882p;

    /* JADX INFO: renamed from: q */
    float f33883q;

    /* JADX INFO: renamed from: r */
    float f33884r;

    /* JADX INFO: loaded from: classes.dex */
    static class ImageMatrix {

        /* JADX INFO: renamed from: a */
        float[] f33887a;

        /* JADX INFO: renamed from: b */
        ColorMatrix f33888b;

        /* JADX INFO: renamed from: c */
        ColorMatrix f33889c;

        /* JADX INFO: renamed from: d */
        float f33890d;

        /* JADX INFO: renamed from: e */
        float f33891e;

        /* JADX INFO: renamed from: f */
        float f33892f;

        /* JADX INFO: renamed from: g */
        float f33893g;

        /* JADX INFO: renamed from: a */
        private void m26083a(float f3) {
            float[] fArr = this.f33887a;
            fArr[0] = f3;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f3;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = f3;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* JADX INFO: renamed from: b */
        private void m26084b(float f3) {
            float f4 = 1.0f - f3;
            float f5 = 0.2999f * f4;
            float f6 = 0.587f * f4;
            float f7 = f4 * 0.114f;
            float[] fArr = this.f33887a;
            fArr[0] = f5 + f3;
            fArr[1] = f6;
            fArr[2] = f7;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f5;
            fArr[6] = f6 + f3;
            fArr[7] = f7;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f5;
            fArr[11] = f6;
            fArr[12] = f7 + f3;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* JADX INFO: renamed from: d */
        private void m26085d(float f3) {
            float fLog;
            float fPow;
            float fLog2;
            if (f3 <= 0.0f) {
                f3 = 0.01f;
            }
            float f4 = (5000.0f / f3) / 100.0f;
            if (f4 > 66.0f) {
                double d3 = f4 - 60.0f;
                fPow = ((float) Math.pow(d3, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d3, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f4)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f4 < 66.0f) {
                fLog2 = f4 > 19.0f ? (((float) Math.log(f4 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f;
            } else {
                fLog2 = 255.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - 305.0448f;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            float[] fArr = this.f33887a;
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[11] = 0.0f;
            fArr[12] = fMin6;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
        }

        /* JADX INFO: renamed from: c */
        void m26086c(ImageView imageView) {
            boolean z2;
            this.f33888b.reset();
            float f3 = this.f33891e;
            boolean z3 = true;
            if (f3 != 1.0f) {
                m26084b(f3);
                this.f33888b.set(this.f33887a);
                z2 = true;
            } else {
                z2 = false;
            }
            float f4 = this.f33892f;
            if (f4 != 1.0f) {
                this.f33889c.setScale(f4, f4, f4, 1.0f);
                this.f33888b.postConcat(this.f33889c);
                z2 = true;
            }
            float f5 = this.f33893g;
            if (f5 != 1.0f) {
                m26085d(f5);
                this.f33889c.set(this.f33887a);
                this.f33888b.postConcat(this.f33889c);
                z2 = true;
            }
            float f6 = this.f33890d;
            if (f6 != 1.0f) {
                m26083a(f6);
                this.f33889c.set(this.f33887a);
                this.f33888b.postConcat(this.f33889c);
            } else {
                z3 = z2;
            }
            if (z3) {
                imageView.setColorFilter(new ColorMatrixColorFilter(this.f33888b));
            } else {
                imageView.clearColorFilter();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private void m26081n() {
        if (Float.isNaN(this.f33881o) && Float.isNaN(this.f33882p) && Float.isNaN(this.f33883q) && Float.isNaN(this.f33884r)) {
            return;
        }
        float f3 = Float.isNaN(this.f33881o) ? 0.0f : this.f33881o;
        float f4 = Float.isNaN(this.f33882p) ? 0.0f : this.f33882p;
        float f5 = Float.isNaN(this.f33883q) ? 1.0f : this.f33883q;
        float f6 = Float.isNaN(this.f33884r) ? 0.0f : this.f33884r;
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

    /* JADX INFO: renamed from: o */
    private void m26082o() {
        if (Float.isNaN(this.f33881o) && Float.isNaN(this.f33882p) && Float.isNaN(this.f33883q) && Float.isNaN(this.f33884r)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            m26081n();
        }
    }

    private void setOverlay(boolean z2) {
        this.f33870c = z2;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getBrightness() {
        return this.f33869b.f33890d;
    }

    public float getContrast() {
        return this.f33869b.f33892f;
    }

    public float getCrossfade() {
        return this.f33873g;
    }

    public float getImagePanX() {
        return this.f33881o;
    }

    public float getImagePanY() {
        return this.f33882p;
    }

    public float getImageRotate() {
        return this.f33884r;
    }

    public float getImageZoom() {
        return this.f33883q;
    }

    public float getRound() {
        return this.f33875i;
    }

    public float getRoundPercent() {
        return this.f33874h;
    }

    public float getSaturation() {
        return this.f33869b.f33891e;
    }

    public float getWarmth() {
        return this.f33869b.f33893g;
    }

    @Override // android.view.View
    public void layout(int i3, int i4, int i5, int i6) {
        super.layout(i3, i4, i5, i6);
        m26081n();
    }

    public void setAltImageResource(int i3) {
        Drawable drawableMutate = AppCompatResources.m875b(getContext(), i3).mutate();
        this.f33871d = drawableMutate;
        Drawable[] drawableArr = this.f33879m;
        drawableArr[0] = this.f33872f;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.f33879m);
        this.f33880n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f33873g);
    }

    public void setBrightness(float f3) {
        ImageMatrix imageMatrix = this.f33869b;
        imageMatrix.f33890d = f3;
        imageMatrix.m26086c(this);
    }

    public void setContrast(float f3) {
        ImageMatrix imageMatrix = this.f33869b;
        imageMatrix.f33892f = f3;
        imageMatrix.m26086c(this);
    }

    public void setCrossfade(float f3) {
        this.f33873g = f3;
        if (this.f33879m != null) {
            if (!this.f33870c) {
                this.f33880n.getDrawable(0).setAlpha((int) ((1.0f - this.f33873g) * 255.0f));
            }
            this.f33880n.getDrawable(1).setAlpha((int) (this.f33873g * 255.0f));
            super.setImageDrawable(this.f33880n);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.f33871d == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f33872f = drawableMutate;
        Drawable[] drawableArr = this.f33879m;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f33871d;
        LayerDrawable layerDrawable = new LayerDrawable(this.f33879m);
        this.f33880n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f33873g);
    }

    public void setImagePanX(float f3) {
        this.f33881o = f3;
        m26082o();
    }

    public void setImagePanY(float f3) {
        this.f33882p = f3;
        m26082o();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i3) {
        if (this.f33871d == null) {
            super.setImageResource(i3);
            return;
        }
        Drawable drawableMutate = AppCompatResources.m875b(getContext(), i3).mutate();
        this.f33872f = drawableMutate;
        Drawable[] drawableArr = this.f33879m;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.f33871d;
        LayerDrawable layerDrawable = new LayerDrawable(this.f33879m);
        this.f33880n = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f33873g);
    }

    public void setImageRotate(float f3) {
        this.f33884r = f3;
        m26082o();
    }

    public void setImageZoom(float f3) {
        this.f33883q = f3;
        m26082o();
    }

    @RequiresApi
    public void setRound(float f3) {
        if (Float.isNaN(f3)) {
            this.f33875i = f3;
            float f4 = this.f33874h;
            this.f33874h = -1.0f;
            setRoundPercent(f4);
            return;
        }
        boolean z2 = this.f33875i != f3;
        this.f33875i = f3;
        if (f3 != 0.0f) {
            if (this.f33876j == null) {
                this.f33876j = new Path();
            }
            if (this.f33878l == null) {
                this.f33878l = new RectF();
            }
            if (this.f33877k == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, ImageFilterView.this.getWidth(), ImageFilterView.this.getHeight(), ImageFilterView.this.f33875i);
                    }
                };
                this.f33877k = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.f33878l.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f33876j.reset();
            Path path = this.f33876j;
            RectF rectF = this.f33878l;
            float f5 = this.f33875i;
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
        boolean z2 = this.f33874h != f3;
        this.f33874h = f3;
        if (f3 != 0.0f) {
            if (this.f33876j == null) {
                this.f33876j = new Path();
            }
            if (this.f33878l == null) {
                this.f33878l = new RectF();
            }
            if (this.f33877k == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.ImageFilterView.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = ImageFilterView.this.getWidth();
                        int height = ImageFilterView.this.getHeight();
                        outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterView.this.f33874h) / 2.0f);
                    }
                };
                this.f33877k = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f33874h) / 2.0f;
            this.f33878l.set(0.0f, 0.0f, width, height);
            this.f33876j.reset();
            this.f33876j.addRoundRect(this.f33878l, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z2) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f3) {
        ImageMatrix imageMatrix = this.f33869b;
        imageMatrix.f33891e = f3;
        imageMatrix.m26086c(this);
    }

    public void setWarmth(float f3) {
        ImageMatrix imageMatrix = this.f33869b;
        imageMatrix.f33893g = f3;
        imageMatrix.m26086c(this);
    }
}
