package com.bytedance.adsdk.ugeno.NjR.AlY;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.widget.ImageView;
import java.util.HashSet;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.NjR.AlY.Sg */
/* JADX INFO: loaded from: classes3.dex */
public class C5846Sg extends Drawable {
    private final Bitmap AlY;
    private final int DSW;

    /* JADX INFO: renamed from: EH */
    private float f63450EH;

    /* JADX INFO: renamed from: GA */
    private Shader.TileMode f63451GA;
    private final Paint NjR;
    private float Wwa;
    private Shader.TileMode YoT;
    private ImageView.ScaleType aIu;

    /* JADX INFO: renamed from: eT */
    private final RectF f63453eT;

    /* JADX INFO: renamed from: lG */
    private boolean f63454lG;

    /* JADX INFO: renamed from: nc */
    private final Matrix f63455nc;
    private boolean pDU;

    /* JADX INFO: renamed from: qO */
    private ColorStateList f63456qO;
    private final RectF qsH;
    private final boolean[] rkt;

    /* JADX INFO: renamed from: tN */
    private final RectF f63457tN;

    /* JADX INFO: renamed from: vc */
    private final int f63458vc;

    /* JADX INFO: renamed from: wN */
    private final Paint f63459wN;
    private final RectF YFl = new RectF();

    /* JADX INFO: renamed from: Sg */
    private final RectF f63452Sg = new RectF();

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.NjR.AlY.Sg$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            YFl = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                YFl[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                YFl[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                YFl[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                YFl[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                YFl[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public C5846Sg(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.f63457tN = rectF;
        this.qsH = new RectF();
        this.f63455nc = new Matrix();
        this.f63453eT = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.YoT = tileMode;
        this.f63451GA = tileMode;
        this.pDU = true;
        this.f63450EH = 0.0f;
        this.rkt = new boolean[]{true, true, true, true};
        this.f63454lG = false;
        this.Wwa = 0.0f;
        this.f63456qO = ColorStateList.valueOf(-16777216);
        this.aIu = ImageView.ScaleType.FIT_CENTER;
        this.AlY = bitmap;
        int width = bitmap.getWidth();
        this.f63458vc = width;
        int height = bitmap.getHeight();
        this.DSW = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.f63459wN = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.NjR = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f63456qO.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.Wwa);
    }

    /* JADX INFO: renamed from: Sg */
    public static Bitmap m56483Sg(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m56484Sg(Canvas canvas) {
        float f3;
        if (m56485Sg(this.rkt) || this.f63450EH == 0.0f) {
            return;
        }
        RectF rectF = this.f63452Sg;
        float f4 = rectF.left;
        float f5 = rectF.top;
        float fWidth = rectF.width() + f4;
        float fHeight = f5 + this.f63452Sg.height();
        float f6 = this.f63450EH;
        float f7 = this.Wwa / 2.0f;
        if (!this.rkt[0]) {
            canvas.drawLine(f4 - f7, f5, f4 + f6, f5, this.NjR);
            canvas.drawLine(f4, f5 - f7, f4, f5 + f6, this.NjR);
        }
        if (!this.rkt[1]) {
            canvas.drawLine((fWidth - f6) - f7, f5, fWidth, f5, this.NjR);
            canvas.drawLine(fWidth, f5 - f7, fWidth, f5 + f6, this.NjR);
        }
        if (this.rkt[2]) {
            f3 = f6;
        } else {
            f3 = f6;
            canvas.drawLine((fWidth - f6) - f7, fHeight, fWidth + f7, fHeight, this.NjR);
            canvas.drawLine(fWidth, fHeight - f3, fWidth, fHeight, this.NjR);
        }
        if (this.rkt[3]) {
            return;
        }
        canvas.drawLine(f4 - f7, fHeight, f4 + f3, fHeight, this.NjR);
        canvas.drawLine(f4, fHeight - f3, f4, fHeight, this.NjR);
    }

    /* JADX INFO: renamed from: Sg */
    private static boolean m56485Sg(boolean[] zArr) {
        for (boolean z2 : zArr) {
            if (z2) {
                return false;
            }
        }
        return true;
    }

    public static Drawable YFl(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof C5846Sg) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && AbstractC5848a.m56489a(drawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i3 = 0; i3 < numberOfLayers; i3++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i3), YFl(layerDrawable.getDrawable(i3)));
                }
                return layerDrawable;
            }
        }
        Bitmap bitmapM56483Sg = m56483Sg(drawable);
        return bitmapM56483Sg != null ? new C5846Sg(bitmapM56483Sg) : drawable;
    }

    public static C5846Sg YFl(Bitmap bitmap) {
        if (bitmap != null) {
            return new C5846Sg(bitmap);
        }
        return null;
    }

    private void YFl() {
        float fWidth;
        float fHeight;
        int i3 = AnonymousClass1.YFl[this.aIu.ordinal()];
        if (i3 == 1) {
            this.qsH.set(this.YFl);
            RectF rectF = this.qsH;
            float f3 = this.Wwa;
            rectF.inset(f3 / 2.0f, f3 / 2.0f);
            this.f63455nc.reset();
            this.f63455nc.setTranslate((int) (((this.qsH.width() - this.f63458vc) * 0.5f) + 0.5f), (int) (((this.qsH.height() - this.DSW) * 0.5f) + 0.5f));
        } else if (i3 == 2) {
            this.qsH.set(this.YFl);
            RectF rectF2 = this.qsH;
            float f4 = this.Wwa;
            rectF2.inset(f4 / 2.0f, f4 / 2.0f);
            this.f63455nc.reset();
            float fWidth2 = 0.0f;
            if (this.f63458vc * this.qsH.height() > this.qsH.width() * this.DSW) {
                fWidth = this.qsH.height() / this.DSW;
                fWidth2 = (this.qsH.width() - (this.f63458vc * fWidth)) * 0.5f;
                fHeight = 0.0f;
            } else {
                fWidth = this.qsH.width() / this.f63458vc;
                fHeight = (this.qsH.height() - (this.DSW * fWidth)) * 0.5f;
            }
            this.f63455nc.setScale(fWidth, fWidth);
            Matrix matrix = this.f63455nc;
            float f5 = this.Wwa;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + (f5 / 2.0f), ((int) (fHeight + 0.5f)) + (f5 / 2.0f));
        } else if (i3 == 3) {
            this.f63455nc.reset();
            float fMin = (((float) this.f63458vc) > this.YFl.width() || ((float) this.DSW) > this.YFl.height()) ? Math.min(this.YFl.width() / this.f63458vc, this.YFl.height() / this.DSW) : 1.0f;
            float fWidth3 = (int) (((this.YFl.width() - (this.f63458vc * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.YFl.height() - (this.DSW * fMin)) * 0.5f) + 0.5f);
            this.f63455nc.setScale(fMin, fMin);
            this.f63455nc.postTranslate(fWidth3, fHeight2);
            this.qsH.set(this.f63457tN);
            this.f63455nc.mapRect(this.qsH);
            RectF rectF3 = this.qsH;
            float f6 = this.Wwa;
            rectF3.inset(f6 / 2.0f, f6 / 2.0f);
            this.f63455nc.setRectToRect(this.f63457tN, this.qsH, Matrix.ScaleToFit.FILL);
        } else if (i3 == 5) {
            this.qsH.set(this.f63457tN);
            this.f63455nc.setRectToRect(this.f63457tN, this.YFl, Matrix.ScaleToFit.END);
            this.f63455nc.mapRect(this.qsH);
            RectF rectF4 = this.qsH;
            float f7 = this.Wwa;
            rectF4.inset(f7 / 2.0f, f7 / 2.0f);
            this.f63455nc.setRectToRect(this.f63457tN, this.qsH, Matrix.ScaleToFit.FILL);
        } else if (i3 == 6) {
            this.qsH.set(this.f63457tN);
            this.f63455nc.setRectToRect(this.f63457tN, this.YFl, Matrix.ScaleToFit.START);
            this.f63455nc.mapRect(this.qsH);
            RectF rectF5 = this.qsH;
            float f8 = this.Wwa;
            rectF5.inset(f8 / 2.0f, f8 / 2.0f);
            this.f63455nc.setRectToRect(this.f63457tN, this.qsH, Matrix.ScaleToFit.FILL);
        } else if (i3 != 7) {
            this.qsH.set(this.f63457tN);
            this.f63455nc.setRectToRect(this.f63457tN, this.YFl, Matrix.ScaleToFit.CENTER);
            this.f63455nc.mapRect(this.qsH);
            RectF rectF6 = this.qsH;
            float f9 = this.Wwa;
            rectF6.inset(f9 / 2.0f, f9 / 2.0f);
            this.f63455nc.setRectToRect(this.f63457tN, this.qsH, Matrix.ScaleToFit.FILL);
        } else {
            this.qsH.set(this.YFl);
            RectF rectF7 = this.qsH;
            float f10 = this.Wwa;
            rectF7.inset(f10 / 2.0f, f10 / 2.0f);
            this.f63455nc.reset();
            this.f63455nc.setRectToRect(this.f63457tN, this.qsH, Matrix.ScaleToFit.FILL);
        }
        this.f63452Sg.set(this.qsH);
        this.pDU = true;
    }

    private void YFl(Canvas canvas) {
        if (m56485Sg(this.rkt) || this.f63450EH == 0.0f) {
            return;
        }
        RectF rectF = this.f63452Sg;
        float f3 = rectF.left;
        float f4 = rectF.top;
        float fWidth = rectF.width() + f3;
        float fHeight = this.f63452Sg.height() + f4;
        float f5 = this.f63450EH;
        if (!this.rkt[0]) {
            this.f63453eT.set(f3, f4, f3 + f5, f4 + f5);
            canvas.drawRect(this.f63453eT, this.f63459wN);
        }
        if (!this.rkt[1]) {
            this.f63453eT.set(fWidth - f5, f4, fWidth, f5);
            canvas.drawRect(this.f63453eT, this.f63459wN);
        }
        if (!this.rkt[2]) {
            this.f63453eT.set(fWidth - f5, fHeight - f5, fWidth, fHeight);
            canvas.drawRect(this.f63453eT, this.f63459wN);
        }
        if (this.rkt[3]) {
            return;
        }
        this.f63453eT.set(f3, fHeight - f5, f5 + f3, fHeight);
        canvas.drawRect(this.f63453eT, this.f63459wN);
    }

    private static boolean YFl(boolean[] zArr) {
        for (boolean z2 : zArr) {
            if (z2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Sg */
    public C5846Sg m56486Sg(Shader.TileMode tileMode) {
        if (this.f63451GA != tileMode) {
            this.f63451GA = tileMode;
            this.pDU = true;
            invalidateSelf();
        }
        return this;
    }

    public C5846Sg YFl(float f3) {
        this.Wwa = f3;
        this.NjR.setStrokeWidth(f3);
        return this;
    }

    public C5846Sg YFl(float f3, float f4, float f5, float f6) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.add(Float.valueOf(f5));
        hashSet.add(Float.valueOf(f6));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() > 1) {
            throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
        }
        if (hashSet.isEmpty()) {
            this.f63450EH = 0.0f;
        } else {
            float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
            if (Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue) || fFloatValue < 0.0f) {
                throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(fFloatValue)));
            }
            this.f63450EH = fFloatValue;
        }
        boolean[] zArr = this.rkt;
        zArr[0] = f3 > 0.0f;
        zArr[1] = f4 > 0.0f;
        zArr[2] = f5 > 0.0f;
        zArr[3] = f6 > 0.0f;
        return this;
    }

    public C5846Sg YFl(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f63456qO = colorStateList;
        this.NjR.setColor(colorStateList.getColorForState(getState(), -16777216));
        return this;
    }

    public C5846Sg YFl(Shader.TileMode tileMode) {
        if (this.YoT != tileMode) {
            this.YoT = tileMode;
            this.pDU = true;
            invalidateSelf();
        }
        return this;
    }

    public C5846Sg YFl(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.aIu != scaleType) {
            this.aIu = scaleType;
            YFl();
        }
        return this;
    }

    public C5846Sg YFl(boolean z2) {
        this.f63454lG = z2;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.pDU) {
            BitmapShader bitmapShader = new BitmapShader(this.AlY, this.YoT, this.f63451GA);
            Shader.TileMode tileMode = this.YoT;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.f63451GA == tileMode2) {
                bitmapShader.setLocalMatrix(this.f63455nc);
            }
            this.f63459wN.setShader(bitmapShader);
            this.pDU = false;
        }
        if (this.f63454lG) {
            if (this.Wwa <= 0.0f) {
                canvas.drawOval(this.f63452Sg, this.f63459wN);
                return;
            } else {
                canvas.drawOval(this.f63452Sg, this.f63459wN);
                canvas.drawOval(this.qsH, this.NjR);
                return;
            }
        }
        if (!YFl(this.rkt)) {
            canvas.drawRect(this.f63452Sg, this.f63459wN);
            if (this.Wwa > 0.0f) {
                canvas.drawRect(this.qsH, this.NjR);
                return;
            }
            return;
        }
        float f3 = this.f63450EH;
        if (this.Wwa <= 0.0f) {
            canvas.drawRoundRect(this.f63452Sg, f3, f3, this.f63459wN);
            YFl(canvas);
        } else {
            canvas.drawRoundRect(this.f63452Sg, f3, f3, this.f63459wN);
            canvas.drawRoundRect(this.qsH, f3, f3, this.NjR);
            YFl(canvas);
            m56484Sg(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f63459wN.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f63459wN.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.DSW;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f63458vc;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f63456qO.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.YFl.set(rect);
        YFl();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState = this.f63456qO.getColorForState(iArr, 0);
        if (this.NjR.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.NjR.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f63459wN.setAlpha(i3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f63459wN.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z2) {
        this.f63459wN.setDither(z2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z2) {
        this.f63459wN.setFilterBitmap(z2);
        invalidateSelf();
    }
}
