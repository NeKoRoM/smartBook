package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.p176wN.AlY;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: loaded from: classes11.dex */
public class NiceImageView extends AlY {
    private int AlY;
    private int DSW;

    /* JADX INFO: renamed from: EH */
    private int f65556EH;

    /* JADX INFO: renamed from: GA */
    private int f65557GA;

    /* JADX INFO: renamed from: Ne */
    private final Paint f65558Ne;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private boolean f65559Sg;
    private final Path VOe;
    private final float[] Wwa;
    private final Context YFl;
    private int YoT;
    private RectF aIu;

    /* JADX INFO: renamed from: bZ */
    private Path f65560bZ;

    /* JADX INFO: renamed from: eT */
    private int f65561eT;

    /* JADX INFO: renamed from: lG */
    private float f65562lG;

    /* JADX INFO: renamed from: nc */
    private int f65563nc;
    private final Xfermode pDU;

    /* JADX INFO: renamed from: qO */
    private final float[] f65564qO;
    private int qsH;
    private int rkt;

    /* JADX INFO: renamed from: tN */
    private boolean f65565tN;

    /* JADX INFO: renamed from: vc */
    private int f65566vc;

    /* JADX INFO: renamed from: wN */
    private int f65567wN;
    private final RectF wXo;

    public NiceImageView(Context context) {
        this(context, null);
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiceImageView(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f65567wN = -1;
        this.DSW = -1;
        this.YFl = context;
        this.qsH = C6957GS.m60090tN(context, 10.0f);
        this.Wwa = new float[8];
        this.f65564qO = new float[8];
        this.wXo = new RectF();
        this.aIu = new RectF();
        this.f65558Ne = new Paint();
        this.VOe = new Path();
        if (Build.VERSION.SDK_INT <= 27) {
            this.pDU = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        } else {
            this.pDU = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
            this.f65560bZ = new Path();
        }
        m58217tN();
        AlY();
    }

    private void AlY() {
        if (this.f65559Sg) {
            return;
        }
        this.f65566vc = 0;
    }

    /* JADX INFO: renamed from: Sg */
    private void m58216Sg() {
        if (!this.f65559Sg) {
            this.aIu.set(0.0f, 0.0f, this.f65556EH, this.rkt);
            if (this.f65565tN) {
                this.aIu = this.wXo;
                return;
            }
            return;
        }
        float fMin = Math.min(this.f65556EH, this.rkt) / 2.0f;
        this.f65562lG = fMin;
        RectF rectF = this.aIu;
        int i3 = this.f65556EH;
        int i4 = this.rkt;
        rectF.set((i3 / 2.0f) - fMin, (i4 / 2.0f) - fMin, (i3 / 2.0f) + fMin, (i4 / 2.0f) + fMin);
    }

    private void YFl() {
        if (this.f65559Sg) {
            return;
        }
        RectF rectF = this.wXo;
        int i3 = this.AlY;
        rectF.set(i3 / 2.0f, i3 / 2.0f, this.f65556EH - (i3 / 2.0f), this.rkt - (i3 / 2.0f));
    }

    private void YFl(int i3, int i4) {
        this.VOe.reset();
        this.f65558Ne.setStrokeWidth(i3);
        this.f65558Ne.setColor(i4);
        this.f65558Ne.setStyle(Paint.Style.STROKE);
    }

    private void YFl(Canvas canvas) {
        if (!this.f65559Sg) {
            int i3 = this.AlY;
            if (i3 > 0) {
                YFl(canvas, i3, this.f65567wN, this.wXo, this.Wwa);
                return;
            }
            return;
        }
        int i4 = this.AlY;
        if (i4 > 0) {
            YFl(canvas, i4, this.f65567wN, this.f65562lG - (i4 / 2.0f));
        }
        int i5 = this.f65566vc;
        if (i5 > 0) {
            YFl(canvas, i5, this.DSW, (this.f65562lG - this.AlY) - (i5 / 2.0f));
        }
    }

    private void YFl(Canvas canvas, int i3, int i4, float f3) {
        YFl(i3, i4);
        this.VOe.addCircle(this.f65556EH / 2.0f, this.rkt / 2.0f, f3, Path.Direction.CCW);
        canvas.drawPath(this.VOe, this.f65558Ne);
    }

    private void YFl(Canvas canvas, int i3, int i4, RectF rectF, float[] fArr) {
        YFl(i3, i4);
        this.VOe.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.VOe, this.f65558Ne);
    }

    private void YFl(boolean z2) {
        if (z2) {
            this.qsH = 0;
        }
        m58217tN();
        YFl();
        invalidate();
    }

    /* JADX INFO: renamed from: tN */
    private void m58217tN() {
        if (this.f65559Sg) {
            return;
        }
        int i3 = 0;
        if (this.qsH <= 0) {
            float[] fArr = this.Wwa;
            int i4 = this.NjR;
            float f3 = i4;
            fArr[1] = f3;
            fArr[0] = f3;
            int i5 = this.f65563nc;
            float f4 = i5;
            fArr[3] = f4;
            fArr[2] = f4;
            int i6 = this.YoT;
            float f5 = i6;
            fArr[5] = f5;
            fArr[4] = f5;
            int i7 = this.f65561eT;
            float f6 = i7;
            fArr[7] = f6;
            fArr[6] = f6;
            float[] fArr2 = this.f65564qO;
            int i8 = this.AlY;
            float f7 = i4 - (i8 / 2.0f);
            fArr2[1] = f7;
            fArr2[0] = f7;
            float f8 = i5 - (i8 / 2.0f);
            fArr2[3] = f8;
            fArr2[2] = f8;
            float f9 = i6 - (i8 / 2.0f);
            fArr2[5] = f9;
            fArr2[4] = f9;
            float f10 = i7 - (i8 / 2.0f);
            fArr2[7] = f10;
            fArr2[6] = f10;
            return;
        }
        while (true) {
            float[] fArr3 = this.Wwa;
            if (i3 >= fArr3.length) {
                return;
            }
            int i9 = this.qsH;
            fArr3[i3] = i9;
            this.f65564qO[i3] = i9 - (this.AlY / 2.0f);
            i3++;
        }
    }

    public void isCircle(boolean z2) {
        this.f65559Sg = z2;
        AlY();
        m58216Sg();
        invalidate();
    }

    public void isCoverSrc(boolean z2) {
        this.f65565tN = z2;
        m58216Sg();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.saveLayer(this.aIu, null, 31);
        if (!this.f65565tN) {
            int i3 = this.f65556EH;
            int i4 = this.AlY;
            int i5 = this.f65566vc;
            int i6 = this.rkt;
            canvas.scale((((i3 - (i4 * 2)) - (i5 * 2)) * 1.0f) / i3, (((i6 - (i4 * 2)) - (i5 * 2)) * 1.0f) / i6, i3 / 2.0f, i6 / 2.0f);
        }
        super.onDraw(canvas);
        this.f65558Ne.reset();
        this.VOe.reset();
        if (this.f65559Sg) {
            this.VOe.addCircle(this.f65556EH / 2.0f, this.rkt / 2.0f, this.f65562lG, Path.Direction.CCW);
        } else {
            this.VOe.addRoundRect(this.aIu, this.f65564qO, Path.Direction.CCW);
        }
        this.f65558Ne.setAntiAlias(true);
        this.f65558Ne.setStyle(Paint.Style.FILL);
        this.f65558Ne.setXfermode(this.pDU);
        if (Build.VERSION.SDK_INT <= 27) {
            canvas.drawPath(this.VOe, this.f65558Ne);
        } else {
            this.f65560bZ.addRect(this.aIu, Path.Direction.CCW);
            this.f65560bZ.op(this.VOe, Path.Op.DIFFERENCE);
            canvas.drawPath(this.f65560bZ, this.f65558Ne);
        }
        this.f65558Ne.setXfermode(null);
        int i7 = this.f65557GA;
        if (i7 != 0) {
            this.f65558Ne.setColor(i7);
            canvas.drawPath(this.VOe, this.f65558Ne);
        }
        canvas.restore();
        YFl(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.f65556EH = i3;
        this.rkt = i4;
        YFl();
        m58216Sg();
    }

    public void setBorderColor(@ColorInt int i3) {
        this.f65567wN = i3;
        invalidate();
    }

    public void setBorderWidth(int i3) {
        this.AlY = C6957GS.m60090tN(this.YFl, i3);
        YFl(false);
    }

    public void setCornerBottomLeftRadius(int i3) {
        this.f65561eT = C6957GS.m60090tN(this.YFl, i3);
        YFl(true);
    }

    public void setCornerBottomRightRadius(int i3) {
        this.YoT = C6957GS.m60090tN(this.YFl, i3);
        YFl(true);
    }

    public void setCornerRadius(int i3) {
        this.qsH = C6957GS.m60090tN(this.YFl, i3);
        YFl(false);
    }

    public void setCornerTopLeftRadius(int i3) {
        this.NjR = C6957GS.m60090tN(this.YFl, i3);
        YFl(true);
    }

    public void setCornerTopRightRadius(int i3) {
        this.f65563nc = C6957GS.m60090tN(this.YFl, i3);
        YFl(true);
    }

    public void setInnerBorderColor(@ColorInt int i3) {
        this.DSW = i3;
        invalidate();
    }

    public void setInnerBorderWidth(int i3) {
        this.f65566vc = C6957GS.m60090tN(this.YFl, i3);
        AlY();
        invalidate();
    }

    public void setMaskColor(@ColorInt int i3) {
        this.f65557GA = i3;
        invalidate();
    }
}
