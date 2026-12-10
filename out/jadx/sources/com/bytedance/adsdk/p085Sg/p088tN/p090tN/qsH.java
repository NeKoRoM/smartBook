package com.bytedance.adsdk.p085Sg.p088tN.p090tN;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;

/* JADX INFO: loaded from: classes8.dex */
public class qsH extends YFl {
    private final RectF DSW;
    private final float[] NjR;
    private YFl<ColorFilter, ColorFilter> YoT;

    /* JADX INFO: renamed from: eT */
    private final C5764wN f63299eT;

    /* JADX INFO: renamed from: nc */
    private final Path f63300nc;
    private final Paint qsH;

    qsH(NjR njR, C5764wN c5764wN) {
        super(njR, c5764wN);
        this.DSW = new RectF();
        com.bytedance.adsdk.p085Sg.YFl.YFl yFl = new com.bytedance.adsdk.p085Sg.YFl.YFl();
        this.qsH = yFl;
        this.NjR = new float[8];
        this.f63300nc = new Path();
        this.f63299eT = c5764wN;
        yFl.setAlpha(0);
        yFl.setStyle(Paint.Style.FILL);
        yFl.setColor(c5764wN.rkt());
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56344Sg(Canvas canvas, Matrix matrix, int i3) {
        super.mo56344Sg(canvas, matrix, i3);
        int iAlpha = Color.alpha(this.f63299eT.rkt());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i3 / 255.0f) * (((iAlpha / 255.0f) * (this.AlY.YFl() == null ? 100 : this.AlY.YFl().DSW().intValue())) / 100.0f) * 255.0f);
        this.qsH.setAlpha(iIntValue);
        YFl<ColorFilter, ColorFilter> yFl = this.YoT;
        if (yFl != null) {
            this.qsH.setColorFilter(yFl.DSW());
        }
        if (iIntValue > 0) {
            float[] fArr = this.NjR;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f63299eT.Wwa();
            float[] fArr2 = this.NjR;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f63299eT.Wwa();
            this.NjR[5] = this.f63299eT.m56373lG();
            float[] fArr3 = this.NjR;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f63299eT.m56373lG();
            matrix.mapPoints(this.NjR);
            this.f63300nc.reset();
            Path path = this.f63300nc;
            float[] fArr4 = this.NjR;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f63300nc;
            float[] fArr5 = this.NjR;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f63300nc;
            float[] fArr6 = this.NjR;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f63300nc;
            float[] fArr7 = this.NjR;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f63300nc;
            float[] fArr8 = this.NjR;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f63300nc.close();
            canvas.drawPath(this.f63300nc, this.qsH);
        }
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl, com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        super.YFl(rectF, matrix, z2);
        this.DSW.set(0.0f, 0.0f, this.f63299eT.Wwa(), this.f63299eT.m56373lG());
        this.YFl.mapRect(this.DSW);
        rectF.set(this.DSW);
    }
}
