package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.p085Sg.C5772wN;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5705lG;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5707tN;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5747wN;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.DSW;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class qsH implements YFl.InterfaceC28255YFl, InterfaceC5715eT, InterfaceC5722wN {
    private final com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl AlY;
    private final Path DSW;

    /* JADX INFO: renamed from: EH */
    private final YFl<PointF, PointF> f63119EH;

    /* JADX INFO: renamed from: GA */
    private final YFl<Integer, Integer> f63120GA;
    private final RectF NjR;

    /* JADX INFO: renamed from: Sg */
    private final String f63121Sg;
    private final NjR Wwa;
    float YFl;
    private final YFl<AlY, AlY> YoT;
    private YFl<Float, Float> aIu;

    /* JADX INFO: renamed from: eT */
    private final DSW f63122eT;

    /* JADX INFO: renamed from: lG */
    private C5705lG f63123lG;

    /* JADX INFO: renamed from: nc */
    private final List<InterfaceC5711GA> f63124nc;
    private final YFl<PointF, PointF> pDU;

    /* JADX INFO: renamed from: qO */
    private final int f63125qO;
    private final Paint qsH;
    private YFl<ColorFilter, ColorFilter> rkt;

    /* JADX INFO: renamed from: tN */
    private final boolean f63126tN;
    private C5707tN wXo;

    /* JADX INFO: renamed from: wN */
    private final LongSparseArray<LinearGradient> f63128wN = new LongSparseArray<>();

    /* JADX INFO: renamed from: vc */
    private final LongSparseArray<RadialGradient> f63127vc = new LongSparseArray<>();

    public qsH(NjR njR, com.bytedance.adsdk.p085Sg.DSW dsw, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, C5747wN c5747wN) {
        Path path = new Path();
        this.DSW = path;
        this.qsH = new com.bytedance.adsdk.p085Sg.YFl.YFl(1);
        this.NjR = new RectF();
        this.f63124nc = new ArrayList();
        this.YFl = 0.0f;
        this.AlY = yFl;
        this.f63121Sg = c5747wN.YFl();
        this.f63126tN = c5747wN.qsH();
        this.Wwa = njR;
        this.f63122eT = c5747wN.m56327Sg();
        path.setFillType(c5747wN.m56328tN());
        this.f63125qO = (int) (dsw.m56153wN() / 32.0f);
        YFl<AlY, AlY> YFl = c5747wN.AlY().YFl();
        this.YoT = YFl;
        YFl.YFl(this);
        yFl.YFl(YFl);
        YFl<Integer, Integer> YFl2 = c5747wN.m56330wN().YFl();
        this.f63120GA = YFl2;
        YFl2.YFl(this);
        yFl.YFl(YFl2);
        YFl<PointF, PointF> YFl3 = c5747wN.m56329vc().YFl();
        this.pDU = YFl3;
        YFl3.YFl(this);
        yFl.YFl(YFl3);
        YFl<PointF, PointF> YFl4 = c5747wN.DSW().YFl();
        this.f63119EH = YFl4;
        YFl4.YFl(this);
        yFl.YFl(YFl4);
        if (yFl.mo56346nc() != null) {
            YFl<Float, Float> YFl5 = yFl.mo56346nc().YFl().YFl();
            this.aIu = YFl5;
            YFl5.YFl(this);
            yFl.YFl(this.aIu);
        }
        if (yFl.mo56345eT() != null) {
            this.wXo = new C5707tN(this, yFl, yFl.mo56345eT());
        }
    }

    private int AlY() {
        int iRound = Math.round(this.pDU.qsH() * this.f63125qO);
        int iRound2 = Math.round(this.f63119EH.qsH() * this.f63125qO);
        int iRound3 = Math.round(this.YoT.qsH() * this.f63125qO);
        int i3 = iRound != 0 ? iRound * IronSourceError.ERROR_NON_EXISTENT_INSTANCE : 17;
        if (iRound2 != 0) {
            i3 = i3 * 31 * iRound2;
        }
        return iRound3 != 0 ? i3 * 31 * iRound3 : i3;
    }

    /* JADX INFO: renamed from: Sg */
    private LinearGradient m56249Sg() {
        long jAlY = AlY();
        LinearGradient linearGradient = this.f63128wN.get(jAlY);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFDSW = this.pDU.DSW();
        PointF pointFDSW2 = this.f63119EH.DSW();
        AlY alYDSW = this.YoT.DSW();
        LinearGradient linearGradient2 = new LinearGradient(pointFDSW.x, pointFDSW.y, pointFDSW2.x, pointFDSW2.y, YFl(alYDSW.m56280Sg()), alYDSW.YFl(), Shader.TileMode.CLAMP);
        this.f63128wN.put(jAlY, linearGradient2);
        return linearGradient2;
    }

    private int[] YFl(int[] iArr) {
        if (this.f63123lG == null) {
            return iArr;
        }
        throw null;
    }

    /* JADX INFO: renamed from: tN */
    private RadialGradient m56250tN() {
        long jAlY = AlY();
        RadialGradient radialGradient = this.f63127vc.get(jAlY);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFDSW = this.pDU.DSW();
        PointF pointFDSW2 = this.f63119EH.DSW();
        AlY alYDSW = this.YoT.DSW();
        int[] iArrYFl = YFl(alYDSW.m56280Sg());
        float[] fArrYFl = alYDSW.YFl();
        float f3 = pointFDSW.x;
        float f4 = pointFDSW.y;
        float fHypot = (float) Math.hypot(pointFDSW2.x - f3, pointFDSW2.y - f4);
        RadialGradient radialGradient2 = new RadialGradient(f3, f4, fHypot <= 0.0f ? 0.001f : fHypot, iArrYFl, fArrYFl, Shader.TileMode.CLAMP);
        this.f63127vc.put(jAlY, radialGradient2);
        return radialGradient2;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        this.Wwa.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(Canvas canvas, Matrix matrix, int i3) {
        if (this.f63126tN) {
            return;
        }
        C5772wN.YFl("GradientFillContent#draw");
        this.DSW.reset();
        for (int i4 = 0; i4 < this.f63124nc.size(); i4++) {
            this.DSW.addPath(this.f63124nc.get(i4).AlY(), matrix);
        }
        this.DSW.computeBounds(this.NjR, false);
        Shader shaderM56249Sg = this.f63122eT == DSW.LINEAR ? m56249Sg() : m56250tN();
        shaderM56249Sg.setLocalMatrix(matrix);
        this.qsH.setShader(shaderM56249Sg);
        YFl<ColorFilter, ColorFilter> yFl = this.rkt;
        if (yFl != null) {
            this.qsH.setColorFilter(yFl.DSW());
        }
        YFl<Float, Float> yFl2 = this.aIu;
        if (yFl2 != null) {
            float fFloatValue = yFl2.DSW().floatValue();
            if (fFloatValue == 0.0f) {
                this.qsH.setMaskFilter(null);
            } else if (fFloatValue != this.YFl) {
                this.qsH.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.YFl = fFloatValue;
        }
        C5707tN c5707tN = this.wXo;
        if (c5707tN != null) {
            c5707tN.YFl(this.qsH);
        }
        this.qsH.setAlpha(C5771wN.YFl((int) ((((i3 / 255.0f) * this.f63120GA.DSW().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.DSW, this.qsH);
        C5772wN.m56424Sg("GradientFillContent#draw");
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        this.DSW.reset();
        for (int i3 = 0; i3 < this.f63124nc.size(); i3++) {
            this.DSW.addPath(this.f63124nc.get(i3).AlY(), matrix);
        }
        this.DSW.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        for (int i3 = 0; i3 < list2.size(); i3++) {
            InterfaceC5720tN interfaceC5720tN = list2.get(i3);
            if (interfaceC5720tN instanceof InterfaceC5711GA) {
                this.f63124nc.add((InterfaceC5711GA) interfaceC5720tN);
            }
        }
    }
}
