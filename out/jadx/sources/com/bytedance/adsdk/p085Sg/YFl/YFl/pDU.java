package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5743nc;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5744qO;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class pDU implements YFl.InterfaceC28255YFl, InterfaceC5711GA, InterfaceC5715eT {
    private final C5743nc.YFl AlY;
    private final YFl<?, Float> DSW;

    /* JADX INFO: renamed from: EH */
    private boolean f63111EH;

    /* JADX INFO: renamed from: GA */
    private final YFl<?, Float> f63112GA;
    private final YFl<?, Float> NjR;

    /* JADX INFO: renamed from: Sg */
    private final String f63113Sg;
    private final YFl<?, Float> YoT;

    /* JADX INFO: renamed from: eT */
    private final YFl<?, Float> f63114eT;

    /* JADX INFO: renamed from: nc */
    private final YFl<?, Float> f63115nc;
    private final YFl<?, PointF> qsH;

    /* JADX INFO: renamed from: tN */
    private final NjR f63116tN;

    /* JADX INFO: renamed from: vc */
    private final boolean f63117vc;

    /* JADX INFO: renamed from: wN */
    private final boolean f63118wN;
    private final Path YFl = new Path();
    private final C5712Sg pDU = new C5712Sg();

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.YFl.pDU$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C57181 {
        static final /* synthetic */ int[] YFl;

        static {
            int[] iArr = new int[C5743nc.YFl.values().length];
            YFl = iArr;
            try {
                iArr[C5743nc.YFl.STAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                YFl[C5743nc.YFl.POLYGON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public pDU(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, C5743nc c5743nc) {
        this.f63116tN = njR;
        this.f63113Sg = c5743nc.YFl();
        C5743nc.YFl yFlM56304Sg = c5743nc.m56304Sg();
        this.AlY = yFlM56304Sg;
        this.f63118wN = c5743nc.m56306nc();
        this.f63117vc = c5743nc.m56305eT();
        YFl<Float, Float> YFl = c5743nc.m56307tN().YFl();
        this.DSW = YFl;
        YFl<PointF, PointF> YFl2 = c5743nc.AlY().YFl();
        this.qsH = YFl2;
        YFl<Float, Float> YFl3 = c5743nc.m56309wN().YFl();
        this.NjR = YFl3;
        YFl<Float, Float> YFl4 = c5743nc.DSW().YFl();
        this.f63114eT = YFl4;
        YFl<Float, Float> YFl5 = c5743nc.NjR().YFl();
        this.f63112GA = YFl5;
        C5743nc.YFl yFl2 = C5743nc.YFl.STAR;
        if (yFlM56304Sg == yFl2) {
            this.f63115nc = c5743nc.m56308vc().YFl();
            this.YoT = c5743nc.qsH().YFl();
        } else {
            this.f63115nc = null;
            this.YoT = null;
        }
        yFl.YFl(YFl);
        yFl.YFl(YFl2);
        yFl.YFl(YFl3);
        yFl.YFl(YFl4);
        yFl.YFl(YFl5);
        if (yFlM56304Sg == yFl2) {
            yFl.YFl(this.f63115nc);
            yFl.YFl(this.YoT);
        }
        YFl.YFl(this);
        YFl2.YFl(this);
        YFl3.YFl(this);
        YFl4.YFl(this);
        YFl5.YFl(this);
        if (yFlM56304Sg == yFl2) {
            this.f63115nc.YFl(this);
            this.YoT.YFl(this);
        }
    }

    /* JADX INFO: renamed from: Sg */
    private void m56246Sg() {
        this.f63111EH = false;
        this.f63116tN.invalidateSelf();
    }

    /* JADX INFO: renamed from: tN */
    private void m56247tN() {
        float f3;
        float f4;
        double d3;
        float fSin;
        float f5;
        float f6;
        float f7;
        float fFloatValue = this.DSW.DSW().floatValue();
        YFl<?, Float> yFl = this.NjR;
        double radians = Math.toRadians((yFl == null ? 0.0d : yFl.DSW().floatValue()) - 90.0d);
        double d4 = fFloatValue;
        float f8 = (float) (6.283185307179586d / d4);
        if (this.f63117vc) {
            f8 *= -1.0f;
        }
        float f9 = f8 / 2.0f;
        float f10 = fFloatValue - ((int) fFloatValue);
        if (f10 != 0.0f) {
            radians += (double) ((1.0f - f10) * f9);
        }
        float fFloatValue2 = this.f63114eT.DSW().floatValue();
        float fFloatValue3 = this.f63115nc.DSW().floatValue();
        YFl<?, Float> yFl2 = this.YoT;
        float fFloatValue4 = yFl2 != null ? yFl2.DSW().floatValue() / 100.0f : 0.0f;
        YFl<?, Float> yFl3 = this.f63112GA;
        float fFloatValue5 = yFl3 != null ? yFl3.DSW().floatValue() / 100.0f : 0.0f;
        if (f10 != 0.0f) {
            f5 = ((fFloatValue2 - fFloatValue3) * f10) + fFloatValue3;
            double d5 = f5;
            float fCos = (float) (d5 * Math.cos(radians));
            fSin = (float) (d5 * Math.sin(radians));
            this.YFl.moveTo(fCos, fSin);
            d3 = radians + ((double) ((f8 * f10) / 2.0f));
            f3 = fCos;
            f4 = f9;
        } else {
            double d6 = fFloatValue2;
            float fCos2 = (float) (Math.cos(radians) * d6);
            float fSin2 = (float) (d6 * Math.sin(radians));
            this.YFl.moveTo(fCos2, fSin2);
            f3 = fCos2;
            f4 = f9;
            d3 = radians + ((double) f4);
            fSin = fSin2;
            f5 = 0.0f;
        }
        double dCeil = Math.ceil(d4) * 2.0d;
        int i3 = 0;
        float f11 = f4;
        float f12 = f3;
        boolean z2 = false;
        while (true) {
            double d7 = i3;
            if (d7 >= dCeil) {
                PointF pointFDSW = this.qsH.DSW();
                this.YFl.offset(pointFDSW.x, pointFDSW.y);
                this.YFl.close();
                return;
            }
            float f13 = z2 ? fFloatValue2 : fFloatValue3;
            float f14 = (f5 == 0.0f || d7 != dCeil - 2.0d) ? f11 : (f8 * f10) / 2.0f;
            if (f5 == 0.0f || d7 != dCeil - 1.0d) {
                f5 = f13;
            }
            double d8 = f5;
            double d9 = dCeil;
            float fCos3 = (float) (d8 * Math.cos(d3));
            float fSin3 = (float) (d8 * Math.sin(d3));
            if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                this.YFl.lineTo(fCos3, fSin3);
                f6 = fFloatValue4;
                f7 = fFloatValue5;
            } else {
                f6 = fFloatValue4;
                double dAtan2 = (float) (Math.atan2(fSin, f12) - 1.5707963267948966d);
                float fCos4 = (float) Math.cos(dAtan2);
                float fSin4 = (float) Math.sin(dAtan2);
                f7 = fFloatValue5;
                double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                float fCos5 = (float) Math.cos(dAtan3);
                float fSin5 = (float) Math.sin(dAtan3);
                float f15 = z2 ? f6 : f7;
                float f16 = z2 ? f7 : f6;
                float f17 = (z2 ? fFloatValue3 : fFloatValue2) * f15 * 0.47829f;
                float f18 = fCos4 * f17;
                float f19 = f17 * fSin4;
                float f20 = (z2 ? fFloatValue2 : fFloatValue3) * f16 * 0.47829f;
                float f21 = fCos5 * f20;
                float f22 = f20 * fSin5;
                if (f10 != 0.0f) {
                    if (i3 == 0) {
                        f18 *= f10;
                        f19 *= f10;
                    } else if (d7 == d9 - 1.0d) {
                        f21 *= f10;
                        f22 *= f10;
                    }
                }
                this.YFl.cubicTo(f12 - f18, fSin - f19, fCos3 + f21, fSin3 + f22, fCos3, fSin3);
            }
            d3 += (double) f14;
            z2 = !z2;
            i3++;
            f12 = fCos3;
            fSin = fSin3;
            fFloatValue5 = f7;
            fFloatValue4 = f6;
            f5 = f5;
            f8 = f8;
            dCeil = d9;
        }
    }

    /* JADX INFO: renamed from: wN */
    private void m56248wN() {
        int iFloor = (int) Math.floor(this.DSW.DSW().floatValue());
        YFl<?, Float> yFl = this.NjR;
        double radians = Math.toRadians((yFl == null ? 0.0d : yFl.DSW().floatValue()) - 90.0d);
        double d3 = iFloor;
        float fFloatValue = this.f63112GA.DSW().floatValue() / 100.0f;
        float fFloatValue2 = this.f63114eT.DSW().floatValue();
        double d4 = fFloatValue2;
        float fCos = (float) (Math.cos(radians) * d4);
        float fSin = (float) (Math.sin(radians) * d4);
        this.YFl.moveTo(fCos, fSin);
        double d5 = (float) (6.283185307179586d / d3);
        double d6 = radians + d5;
        double dCeil = Math.ceil(d3);
        int i3 = 0;
        while (i3 < dCeil) {
            float fCos2 = (float) (Math.cos(d6) * d4);
            double d7 = dCeil;
            float fSin2 = (float) (d4 * Math.sin(d6));
            if (fFloatValue != 0.0f) {
                double dAtan2 = (float) (Math.atan2(fSin, fCos) - 1.5707963267948966d);
                float fCos3 = (float) Math.cos(dAtan2);
                float fSin3 = (float) Math.sin(dAtan2);
                double dAtan3 = (float) (Math.atan2(fSin2, fCos2) - 1.5707963267948966d);
                float f3 = fFloatValue2 * fFloatValue * 0.25f;
                this.YFl.cubicTo(fCos - (fCos3 * f3), fSin - (fSin3 * f3), fCos2 + (((float) Math.cos(dAtan3)) * f3), fSin2 + (f3 * ((float) Math.sin(dAtan3))), fCos2, fSin2);
            } else {
                this.YFl.lineTo(fCos2, fSin2);
            }
            d6 += d5;
            i3++;
            fSin = fSin2;
            fCos = fCos2;
            dCeil = d7;
            d4 = d4;
            d5 = d5;
        }
        PointF pointFDSW = this.qsH.DSW();
        this.YFl.offset(pointFDSW.x, pointFDSW.y);
        this.YFl.close();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5711GA
    public Path AlY() {
        if (this.f63111EH) {
            return this.YFl;
        }
        this.YFl.reset();
        if (this.f63118wN) {
            this.f63111EH = true;
            return this.YFl;
        }
        int i3 = C57181.YFl[this.AlY.ordinal()];
        if (i3 == 1) {
            m56247tN();
        } else if (i3 == 2) {
            m56248wN();
        }
        this.YFl.close();
        this.pDU.YFl(this.YFl);
        this.f63111EH = true;
        return this.YFl;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        m56246Sg();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            InterfaceC5720tN interfaceC5720tN = list.get(i3);
            if (interfaceC5720tN instanceof wXo) {
                wXo wxo = (wXo) interfaceC5720tN;
                if (wxo.m56252Sg() == C5744qO.YFl.SIMULTANEOUSLY) {
                    this.pDU.YFl(wxo);
                    wxo.YFl(this);
                }
            }
        }
    }
}
