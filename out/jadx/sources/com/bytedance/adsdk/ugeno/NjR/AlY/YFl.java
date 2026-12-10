package com.bytedance.adsdk.ugeno.NjR.AlY;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.InterfaceC5887tN;
import com.bytedance.adsdk.ugeno.YFl.C5867vc;
import com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN;
import com.bytedance.adsdk.ugeno.core.IAnimation;

/* JADX INFO: loaded from: classes6.dex */
public class YFl extends ImageView implements InterfaceC5868wN, IAnimation {

    /* JADX INFO: renamed from: Sg */
    static final /* synthetic */ boolean f63460Sg = true;
    private ColorStateList DSW;

    /* JADX INFO: renamed from: EH */
    private int f63461EH;

    /* JADX INFO: renamed from: GA */
    private boolean f63462GA;
    private ColorFilter NjR;
    private Shader.TileMode Wwa;
    private boolean YoT;
    private InterfaceC5887tN aIu;

    /* JADX INFO: renamed from: eT */
    private Drawable f63463eT;

    /* JADX INFO: renamed from: lG */
    private ImageView.ScaleType f63464lG;

    /* JADX INFO: renamed from: nc */
    private boolean f63465nc;
    private boolean pDU;

    /* JADX INFO: renamed from: qO */
    private Shader.TileMode f63466qO;
    private float qsH;
    private int rkt;

    /* JADX INFO: renamed from: tN */
    private float f63467tN;

    /* JADX INFO: renamed from: vc */
    private Drawable f63468vc;

    /* JADX INFO: renamed from: wN */
    private final float[] f63469wN;
    private C5867vc wXo;
    public static final Shader.TileMode YFl = Shader.TileMode.CLAMP;
    private static final ImageView.ScaleType[] AlY = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.NjR.AlY.YFl$1 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C58471 {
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
                YFl[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                YFl[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                YFl[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public YFl(Context context) {
        super(context);
        this.f63469wN = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.DSW = ColorStateList.valueOf(-16777216);
        this.qsH = 0.0f;
        this.NjR = null;
        this.f63465nc = false;
        this.YoT = false;
        this.f63462GA = false;
        this.pDU = false;
        Shader.TileMode tileMode = YFl;
        this.Wwa = tileMode;
        this.f63466qO = tileMode;
        this.wXo = new C5867vc(this);
    }

    private void AlY() {
        Drawable drawable = this.f63463eT;
        if (drawable == null || !this.f63465nc) {
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f63463eT = drawableMutate;
        if (this.YoT) {
            drawableMutate.setColorFilter(this.NjR);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private Drawable m56487Sg() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i3 = this.rkt;
        if (i3 != 0) {
            try {
                drawable = resources.getDrawable(i3);
            } catch (Exception e3) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.rkt, e3);
                this.rkt = 0;
            }
        }
        return C5846Sg.YFl(drawable);
    }

    private Drawable YFl() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i3 = this.f63461EH;
        if (i3 != 0) {
            try {
                drawable = resources.getDrawable(i3);
            } catch (Exception e3) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f63461EH, e3);
                this.f63461EH = 0;
            }
        }
        return C5846Sg.YFl(drawable);
    }

    private void YFl(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof C5846Sg) {
            C5846Sg c5846Sg = (C5846Sg) drawable;
            c5846Sg.YFl(scaleType).YFl(this.qsH).YFl(this.DSW).YFl(this.f63462GA).YFl(this.Wwa).m56486Sg(this.f63466qO);
            float[] fArr = this.f63469wN;
            if (fArr != null) {
                c5846Sg.YFl(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            AlY();
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i3 = 0; i3 < numberOfLayers; i3++) {
                YFl(layerDrawable.getDrawable(i3), scaleType);
            }
        }
    }

    private void YFl(boolean z2) {
        if (this.pDU) {
            if (z2) {
                this.f63468vc = C5846Sg.YFl(this.f63468vc);
            }
            YFl(this.f63468vc, ImageView.ScaleType.FIT_XY);
        }
    }

    /* JADX INFO: renamed from: tN */
    private void m56488tN() {
        YFl(this.f63463eT, this.f63464lG);
    }

    public void YFl(float f3, float f4, float f5, float f6) {
        float[] fArr = this.f63469wN;
        if (fArr[0] == f3 && fArr[1] == f4 && fArr[2] == f6 && fArr[3] == f5) {
            return;
        }
        fArr[0] = f3;
        fArr[1] = f4;
        fArr[3] = f5;
        fArr[2] = f6;
        m56488tN();
        YFl(false);
        invalidate();
    }

    public void YFl(InterfaceC5887tN interfaceC5887tN) {
        this.aIu = interfaceC5887tN;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.DSW.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.DSW;
    }

    public float getBorderRadius() {
        return this.wXo.YFl();
    }

    public float getBorderWidth() {
        return this.qsH;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f3 : this.f63469wN) {
            fMax = Math.max(f3, fMax);
        }
        return fMax;
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.f63467tN;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f63464lG;
    }

    @Override // com.bytedance.adsdk.ugeno.YFl.InterfaceC5868wN
    public float getShine() {
        return this.wXo.getShine();
    }

    public Shader.TileMode getTileModeX() {
        return this.Wwa;
    }

    public Shader.TileMode getTileModeY() {
        return this.f63466qO;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC5887tN interfaceC5887tN = this.aIu;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.DSW();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC5887tN interfaceC5887tN = this.aIu;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.qsH();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        InterfaceC5887tN interfaceC5887tN = this.aIu;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.YFl(canvas, this);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        InterfaceC5887tN interfaceC5887tN = this.aIu;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.YFl(i3, i4, i5, i6);
        }
        super.onLayout(z2, i3, i4, i5, i6);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i3, int i4) {
        InterfaceC5887tN interfaceC5887tN = this.aIu;
        if (interfaceC5887tN == null) {
            super.onMeasure(i3, i4);
        } else {
            int[] iArrYFl = interfaceC5887tN.YFl(i3, i4);
            super.onMeasure(iArrYFl[0], iArrYFl[1]);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        InterfaceC5887tN interfaceC5887tN = this.aIu;
        if (interfaceC5887tN != null) {
            interfaceC5887tN.mo56527Sg(i3, i4, i5, i5);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        ColorDrawable colorDrawable = new ColorDrawable(i3);
        this.f63468vc = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.f63468vc = drawable;
        YFl(true);
        super.setBackgroundDrawable(this.f63468vc);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        if (this.rkt != i3) {
            this.rkt = i3;
            Drawable drawableM56487Sg = m56487Sg();
            this.f63468vc = drawableM56487Sg;
            setBackgroundDrawable(drawableM56487Sg);
        }
    }

    public void setBorderColor(int i3) {
        setBorderColor(ColorStateList.valueOf(i3));
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.DSW.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.DSW = colorStateList;
        m56488tN();
        YFl(false);
        if (this.qsH > 0.0f) {
            invalidate();
        }
    }

    public void setBorderRadius(float f3) {
        C5867vc c5867vc = this.wXo;
        if (c5867vc != null) {
            c5867vc.YFl(f3);
        }
    }

    public void setBorderWidth(float f3) {
        if (this.qsH == f3) {
            return;
        }
        this.qsH = f3;
        m56488tN();
        YFl(false);
        invalidate();
    }

    public void setBorderWidth(int i3) {
        setBorderWidth(getResources().getDimension(i3));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.NjR != colorFilter) {
            this.NjR = colorFilter;
            this.YoT = true;
            this.f63465nc = true;
            AlY();
            invalidate();
        }
    }

    public void setCornerRadius(float f3) {
        YFl(f3, f3, f3, f3);
    }

    public void setCornerRadiusDimen(int i3) {
        float dimension = getResources().getDimension(i3);
        YFl(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f63461EH = 0;
        this.f63463eT = C5846Sg.YFl(bitmap);
        m56488tN();
        super.setImageDrawable(this.f63463eT);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f63461EH = 0;
        this.f63463eT = C5846Sg.YFl(drawable);
        m56488tN();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        if (this.f63461EH != i3) {
            this.f63461EH = i3;
            this.f63463eT = YFl();
            m56488tN();
            super.setImageDrawable(this.f63463eT);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z2) {
        this.f63462GA = z2;
        m56488tN();
        YFl(false);
        invalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f3) {
        this.f63467tN = f3;
        C5867vc c5867vc = this.wXo;
        if (c5867vc != null) {
            c5867vc.m56567Sg(f3);
        }
        postInvalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!f63460Sg && scaleType == null) {
            throw new AssertionError();
        }
        if (this.f63464lG != scaleType) {
            this.f63464lG = scaleType;
            switch (C58471.YFl[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            m56488tN();
            YFl(false);
            invalidate();
        }
    }

    public void setShine(float f3) {
        C5867vc c5867vc = this.wXo;
        if (c5867vc != null) {
            c5867vc.m56568tN(f3);
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.Wwa == tileMode) {
            return;
        }
        this.Wwa = tileMode;
        m56488tN();
        YFl(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.f63466qO == tileMode) {
            return;
        }
        this.f63466qO = tileMode;
        m56488tN();
        YFl(false);
        invalidate();
    }
}
