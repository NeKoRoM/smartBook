package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5705lG;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5746vc;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.DSW;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes.dex */
public class NjR extends YFl {
    private final String AlY;
    private final LongSparseArray<RadialGradient> DSW;

    /* JADX INFO: renamed from: GA */
    private final YFl<PointF, PointF> f63084GA;
    private final DSW NjR;
    private final YFl<PointF, PointF> YoT;

    /* JADX INFO: renamed from: eT */
    private final YFl<AlY, AlY> f63085eT;

    /* JADX INFO: renamed from: nc */
    private final int f63086nc;
    private C5705lG pDU;
    private final RectF qsH;

    /* JADX INFO: renamed from: vc */
    private final LongSparseArray<LinearGradient> f63087vc;

    /* JADX INFO: renamed from: wN */
    private final boolean f63088wN;

    public NjR(com.bytedance.adsdk.p085Sg.NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, C5746vc c5746vc) {
        super(njR, yFl, c5746vc.qsH().YFl(), c5746vc.NjR().YFl(), c5746vc.YoT(), c5746vc.AlY(), c5746vc.DSW(), c5746vc.m56323nc(), c5746vc.m56322eT());
        this.f63087vc = new LongSparseArray<>();
        this.DSW = new LongSparseArray<>();
        this.qsH = new RectF();
        this.AlY = c5746vc.YFl();
        this.NjR = c5746vc.m56321Sg();
        this.f63088wN = c5746vc.m56320GA();
        this.f63086nc = (int) (njR.m56184bZ().m56153wN() / 32.0f);
        YFl<AlY, AlY> YFl = c5746vc.m56324tN().YFl();
        this.f63085eT = YFl;
        YFl.YFl(this);
        yFl.YFl(YFl);
        YFl<PointF, PointF> YFl2 = c5746vc.m56326wN().YFl();
        this.YoT = YFl2;
        YFl2.YFl(this);
        yFl.YFl(YFl2);
        YFl<PointF, PointF> YFl3 = c5746vc.m56325vc().YFl();
        this.f63084GA = YFl3;
        YFl3.YFl(this);
        yFl.YFl(YFl3);
    }

    private int AlY() {
        int iRound = Math.round(this.YoT.qsH() * this.f63086nc);
        int iRound2 = Math.round(this.f63084GA.qsH() * this.f63086nc);
        int iRound3 = Math.round(this.f63085eT.qsH() * this.f63086nc);
        int i3 = iRound != 0 ? iRound * IronSourceError.ERROR_NON_EXISTENT_INSTANCE : 17;
        if (iRound2 != 0) {
            i3 = i3 * 31 * iRound2;
        }
        return iRound3 != 0 ? i3 * 31 * iRound3 : i3;
    }

    /* JADX INFO: renamed from: Sg */
    private LinearGradient m56239Sg() {
        long jAlY = AlY();
        LinearGradient linearGradient = this.f63087vc.get(jAlY);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFDSW = this.YoT.DSW();
        PointF pointFDSW2 = this.f63084GA.DSW();
        AlY alYDSW = this.f63085eT.DSW();
        LinearGradient linearGradient2 = new LinearGradient(pointFDSW.x, pointFDSW.y, pointFDSW2.x, pointFDSW2.y, YFl(alYDSW.m56280Sg()), alYDSW.YFl(), Shader.TileMode.CLAMP);
        this.f63087vc.put(jAlY, linearGradient2);
        return linearGradient2;
    }

    private int[] YFl(int[] iArr) {
        if (this.pDU == null) {
            return iArr;
        }
        throw null;
    }

    /* JADX INFO: renamed from: tN */
    private RadialGradient m56240tN() {
        long jAlY = AlY();
        RadialGradient radialGradient = this.DSW.get(jAlY);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFDSW = this.YoT.DSW();
        PointF pointFDSW2 = this.f63084GA.DSW();
        AlY alYDSW = this.f63085eT.DSW();
        int[] iArrYFl = YFl(alYDSW.m56280Sg());
        float[] fArrYFl = alYDSW.YFl();
        float f3 = pointFDSW.x;
        float f4 = pointFDSW.y;
        RadialGradient radialGradient2 = new RadialGradient(f3, f4, (float) Math.hypot(pointFDSW2.x - f3, pointFDSW2.y - f4), iArrYFl, fArrYFl, Shader.TileMode.CLAMP);
        this.DSW.put(jAlY, radialGradient2);
        return radialGradient2;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.YFl, com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(Canvas canvas, Matrix matrix, int i3) {
        if (this.f63088wN) {
            return;
        }
        YFl(this.qsH, matrix, false);
        Shader shaderM56239Sg = this.NjR == DSW.LINEAR ? m56239Sg() : m56240tN();
        shaderM56239Sg.setLocalMatrix(matrix);
        this.f63095Sg.setShader(shaderM56239Sg);
        super.YFl(canvas, matrix, i3);
    }
}
