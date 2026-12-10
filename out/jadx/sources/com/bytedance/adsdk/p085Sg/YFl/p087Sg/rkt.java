package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW.C5676tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YoT;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;

/* JADX INFO: loaded from: classes5.dex */
public class rkt {
    private final Matrix AlY;
    private YFl<?, PointF> DSW;

    /* JADX INFO: renamed from: GA */
    private YFl<?, Float> f63054GA;
    private YFl<Float, Float> NjR;

    /* JADX INFO: renamed from: Sg */
    private final Matrix f63055Sg;
    private final Matrix YFl = new Matrix();
    private AlY YoT;

    /* JADX INFO: renamed from: eT */
    private AlY f63056eT;

    /* JADX INFO: renamed from: nc */
    private YFl<Integer, Integer> f63057nc;
    private YFl<?, Float> pDU;
    private YFl<C5676tN, C5676tN> qsH;

    /* JADX INFO: renamed from: tN */
    private final Matrix f63058tN;

    /* JADX INFO: renamed from: vc */
    private YFl<PointF, PointF> f63059vc;

    /* JADX INFO: renamed from: wN */
    private final float[] f63060wN;

    public rkt(YoT yoT) {
        this.f63059vc = yoT.YFl() == null ? null : yoT.YFl().YFl();
        this.DSW = yoT.m56337Sg() == null ? null : yoT.m56337Sg().YFl();
        this.qsH = yoT.m56339tN() == null ? null : yoT.m56339tN().YFl();
        this.NjR = yoT.AlY() == null ? null : yoT.AlY().YFl();
        AlY alY = yoT.qsH() == null ? null : (AlY) yoT.qsH().YFl();
        this.f63056eT = alY;
        if (alY != null) {
            this.f63055Sg = new Matrix();
            this.f63058tN = new Matrix();
            this.AlY = new Matrix();
            this.f63060wN = new float[9];
        } else {
            this.f63055Sg = null;
            this.f63058tN = null;
            this.AlY = null;
            this.f63060wN = null;
        }
        this.YoT = yoT.NjR() == null ? null : (AlY) yoT.NjR().YFl();
        if (yoT.m56341wN() != null) {
            this.f63057nc = yoT.m56341wN().YFl();
        }
        if (yoT.m56340vc() != null) {
            this.f63054GA = yoT.m56340vc().YFl();
        } else {
            this.f63054GA = null;
        }
        if (yoT.DSW() != null) {
            this.pDU = yoT.DSW().YFl();
        } else {
            this.pDU = null;
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m56228wN() {
        for (int i3 = 0; i3 < 9; i3++) {
            this.f63060wN[i3] = 0.0f;
        }
    }

    public Matrix AlY() {
        PointF pointFDSW;
        PointF pointFDSW2;
        this.YFl.reset();
        YFl<?, PointF> yFl = this.DSW;
        if (yFl != null && (pointFDSW2 = yFl.DSW()) != null) {
            float f3 = pointFDSW2.x;
            if (f3 != 0.0f || pointFDSW2.y != 0.0f) {
                this.YFl.preTranslate(f3, pointFDSW2.y);
            }
        }
        YFl<Float, Float> yFl2 = this.NjR;
        if (yFl2 != null) {
            float fFloatValue = yFl2 instanceof C5705lG ? yFl2.DSW().floatValue() : ((AlY) yFl2).NjR();
            if (fFloatValue != 0.0f) {
                this.YFl.preRotate(fFloatValue);
            }
        }
        AlY alY = this.f63056eT;
        if (alY != null) {
            AlY alY2 = this.YoT;
            float fCos = alY2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-alY2.NjR()) + 90.0f));
            AlY alY3 = this.YoT;
            float fSin = alY3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-alY3.NjR()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(alY.NjR()));
            m56228wN();
            float[] fArr = this.f63060wN;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f4 = -fSin;
            fArr[3] = f4;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f63055Sg.setValues(fArr);
            m56228wN();
            float[] fArr2 = this.f63060wN;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f63058tN.setValues(fArr2);
            m56228wN();
            float[] fArr3 = this.f63060wN;
            fArr3[0] = fCos;
            fArr3[1] = f4;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.AlY.setValues(fArr3);
            this.f63058tN.preConcat(this.f63055Sg);
            this.AlY.preConcat(this.f63058tN);
            this.YFl.preConcat(this.AlY);
        }
        YFl<C5676tN, C5676tN> yFl3 = this.qsH;
        if (yFl3 != null) {
            C5676tN c5676tNDSW = yFl3.DSW();
            if (c5676tNDSW.YFl() != 1.0f || c5676tNDSW.m56157Sg() != 1.0f) {
                this.YFl.preScale(c5676tNDSW.YFl(), c5676tNDSW.m56157Sg());
            }
        }
        YFl<PointF, PointF> yFl4 = this.f63059vc;
        if (yFl4 != null && (((pointFDSW = yFl4.DSW()) != null && pointFDSW.x != 0.0f) || pointFDSW.y != 0.0f)) {
            this.YFl.preTranslate(-pointFDSW.x, -pointFDSW.y);
        }
        return this.YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public Matrix m56229Sg(float f3) {
        YFl<?, PointF> yFl = this.DSW;
        PointF pointFDSW = yFl == null ? null : yFl.DSW();
        YFl<C5676tN, C5676tN> yFl2 = this.qsH;
        C5676tN c5676tNDSW = yFl2 == null ? null : yFl2.DSW();
        this.YFl.reset();
        if (pointFDSW != null) {
            this.YFl.preTranslate(pointFDSW.x * f3, pointFDSW.y * f3);
        }
        if (c5676tNDSW != null) {
            double d3 = f3;
            this.YFl.preScale((float) Math.pow(c5676tNDSW.YFl(), d3), (float) Math.pow(c5676tNDSW.m56157Sg(), d3));
        }
        YFl<Float, Float> yFl3 = this.NjR;
        if (yFl3 != null) {
            float fFloatValue = yFl3.DSW().floatValue();
            YFl<PointF, PointF> yFl4 = this.f63059vc;
            PointF pointFDSW2 = yFl4 != null ? yFl4.DSW() : null;
            this.YFl.preRotate(fFloatValue * f3, pointFDSW2 == null ? 0.0f : pointFDSW2.x, pointFDSW2 != null ? pointFDSW2.y : 0.0f);
        }
        return this.YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl<?, Float> m56230Sg() {
        return this.f63054GA;
    }

    public YFl<?, Integer> YFl() {
        return this.f63057nc;
    }

    public void YFl(float f3) {
        YFl<Integer, Integer> yFl = this.f63057nc;
        if (yFl != null) {
            yFl.YFl(f3);
        }
        YFl<?, Float> yFl2 = this.f63054GA;
        if (yFl2 != null) {
            yFl2.YFl(f3);
        }
        YFl<?, Float> yFl3 = this.pDU;
        if (yFl3 != null) {
            yFl3.YFl(f3);
        }
        YFl<PointF, PointF> yFl4 = this.f63059vc;
        if (yFl4 != null) {
            yFl4.YFl(f3);
        }
        YFl<?, PointF> yFl5 = this.DSW;
        if (yFl5 != null) {
            yFl5.YFl(f3);
        }
        YFl<C5676tN, C5676tN> yFl6 = this.qsH;
        if (yFl6 != null) {
            yFl6.YFl(f3);
        }
        YFl<Float, Float> yFl7 = this.NjR;
        if (yFl7 != null) {
            yFl7.YFl(f3);
        }
        AlY alY = this.f63056eT;
        if (alY != null) {
            alY.YFl(f3);
        }
        AlY alY2 = this.YoT;
        if (alY2 != null) {
            alY2.YFl(f3);
        }
    }

    public void YFl(YFl.InterfaceC28255YFl interfaceC28255YFl) {
        YFl<Integer, Integer> yFl = this.f63057nc;
        if (yFl != null) {
            yFl.YFl(interfaceC28255YFl);
        }
        YFl<?, Float> yFl2 = this.f63054GA;
        if (yFl2 != null) {
            yFl2.YFl(interfaceC28255YFl);
        }
        YFl<?, Float> yFl3 = this.pDU;
        if (yFl3 != null) {
            yFl3.YFl(interfaceC28255YFl);
        }
        YFl<PointF, PointF> yFl4 = this.f63059vc;
        if (yFl4 != null) {
            yFl4.YFl(interfaceC28255YFl);
        }
        YFl<?, PointF> yFl5 = this.DSW;
        if (yFl5 != null) {
            yFl5.YFl(interfaceC28255YFl);
        }
        YFl<C5676tN, C5676tN> yFl6 = this.qsH;
        if (yFl6 != null) {
            yFl6.YFl(interfaceC28255YFl);
        }
        YFl<Float, Float> yFl7 = this.NjR;
        if (yFl7 != null) {
            yFl7.YFl(interfaceC28255YFl);
        }
        AlY alY = this.f63056eT;
        if (alY != null) {
            alY.YFl(interfaceC28255YFl);
        }
        AlY alY2 = this.YoT;
        if (alY2 != null) {
            alY2.YFl(interfaceC28255YFl);
        }
    }

    public void YFl(YFl yFl) {
        yFl.YFl(this.f63057nc);
        yFl.YFl(this.f63054GA);
        yFl.YFl(this.pDU);
        yFl.YFl(this.f63059vc);
        yFl.YFl(this.DSW);
        yFl.YFl(this.qsH);
        yFl.YFl(this.NjR);
        yFl.YFl(this.f63056eT);
        yFl.YFl(this.YoT);
    }

    /* JADX INFO: renamed from: tN */
    public YFl<?, Float> m56231tN() {
        return this.pDU;
    }
}
