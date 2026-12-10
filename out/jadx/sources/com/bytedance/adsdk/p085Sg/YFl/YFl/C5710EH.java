package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.AlY;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5741eT;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5744qO;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.YFl.EH */
/* JADX INFO: loaded from: classes14.dex */
public class C5710EH implements YFl.InterfaceC28255YFl, InterfaceC5711GA, InterfaceC5715eT {
    private final boolean AlY;
    private final YFl<?, PointF> DSW;

    /* JADX INFO: renamed from: eT */
    private boolean f63079eT;
    private final YFl<?, Float> qsH;

    /* JADX INFO: renamed from: tN */
    private final String f63081tN;

    /* JADX INFO: renamed from: vc */
    private final YFl<?, PointF> f63082vc;

    /* JADX INFO: renamed from: wN */
    private final NjR f63083wN;
    private final Path YFl = new Path();

    /* JADX INFO: renamed from: Sg */
    private final RectF f63078Sg = new RectF();
    private final C5712Sg NjR = new C5712Sg();

    /* JADX INFO: renamed from: nc */
    private YFl<Float, Float> f63080nc = null;

    public C5710EH(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, C5741eT c5741eT) {
        this.f63081tN = c5741eT.YFl();
        this.AlY = c5741eT.m56301wN();
        this.f63083wN = njR;
        YFl<PointF, PointF> YFl = c5741eT.AlY().YFl();
        this.f63082vc = YFl;
        YFl<PointF, PointF> YFl2 = c5741eT.m56300tN().YFl();
        this.DSW = YFl2;
        YFl<Float, Float> YFl3 = c5741eT.m56299Sg().YFl();
        this.qsH = YFl3;
        yFl.YFl(YFl);
        yFl.YFl(YFl2);
        yFl.YFl(YFl3);
        YFl.YFl(this);
        YFl2.YFl(this);
        YFl3.YFl(this);
    }

    /* JADX INFO: renamed from: Sg */
    private void m56238Sg() {
        this.f63079eT = false;
        this.f63083wN.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5711GA
    public Path AlY() {
        YFl<Float, Float> yFl;
        if (this.f63079eT) {
            return this.YFl;
        }
        this.YFl.reset();
        if (this.AlY) {
            this.f63079eT = true;
            return this.YFl;
        }
        PointF pointFDSW = this.DSW.DSW();
        float f3 = pointFDSW.x / 2.0f;
        float f4 = pointFDSW.y / 2.0f;
        YFl<?, Float> yFl2 = this.qsH;
        float fNjR = yFl2 == null ? 0.0f : ((AlY) yFl2).NjR();
        if (fNjR == 0.0f && (yFl = this.f63080nc) != null) {
            fNjR = Math.min(yFl.DSW().floatValue(), Math.min(f3, f4));
        }
        float fMin = Math.min(f3, f4);
        if (fNjR > fMin) {
            fNjR = fMin;
        }
        PointF pointFDSW2 = this.f63082vc.DSW();
        this.YFl.moveTo(pointFDSW2.x + f3, (pointFDSW2.y - f4) + fNjR);
        this.YFl.lineTo(pointFDSW2.x + f3, (pointFDSW2.y + f4) - fNjR);
        if (fNjR > 0.0f) {
            RectF rectF = this.f63078Sg;
            float f5 = pointFDSW2.x;
            float f6 = fNjR * 2.0f;
            float f7 = pointFDSW2.y;
            rectF.set((f5 + f3) - f6, (f7 + f4) - f6, f5 + f3, f7 + f4);
            this.YFl.arcTo(this.f63078Sg, 0.0f, 90.0f, false);
        }
        this.YFl.lineTo((pointFDSW2.x - f3) + fNjR, pointFDSW2.y + f4);
        if (fNjR > 0.0f) {
            RectF rectF2 = this.f63078Sg;
            float f8 = pointFDSW2.x;
            float f9 = pointFDSW2.y;
            float f10 = fNjR * 2.0f;
            rectF2.set(f8 - f3, (f9 + f4) - f10, (f8 - f3) + f10, f9 + f4);
            this.YFl.arcTo(this.f63078Sg, 90.0f, 90.0f, false);
        }
        this.YFl.lineTo(pointFDSW2.x - f3, (pointFDSW2.y - f4) + fNjR);
        if (fNjR > 0.0f) {
            RectF rectF3 = this.f63078Sg;
            float f11 = pointFDSW2.x;
            float f12 = pointFDSW2.y;
            float f13 = fNjR * 2.0f;
            rectF3.set(f11 - f3, f12 - f4, (f11 - f3) + f13, (f12 - f4) + f13);
            this.YFl.arcTo(this.f63078Sg, 180.0f, 90.0f, false);
        }
        this.YFl.lineTo((pointFDSW2.x + f3) - fNjR, pointFDSW2.y - f4);
        if (fNjR > 0.0f) {
            RectF rectF4 = this.f63078Sg;
            float f14 = pointFDSW2.x;
            float f15 = fNjR * 2.0f;
            float f16 = pointFDSW2.y;
            rectF4.set((f14 + f3) - f15, f16 - f4, f14 + f3, (f16 - f4) + f15);
            this.YFl.arcTo(this.f63078Sg, 270.0f, 90.0f, false);
        }
        this.YFl.close();
        this.NjR.YFl(this.YFl);
        this.f63079eT = true;
        return this.YFl;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        m56238Sg();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            InterfaceC5720tN interfaceC5720tN = list.get(i3);
            if (interfaceC5720tN instanceof wXo) {
                wXo wxo = (wXo) interfaceC5720tN;
                if (wxo.m56252Sg() == C5744qO.YFl.SIMULTANEOUSLY) {
                    this.NjR.YFl(wxo);
                    wxo.YFl(this);
                } else if (interfaceC5720tN instanceof C5716lG) {
                    this.f63080nc = ((C5716lG) interfaceC5720tN).m56245Sg();
                }
            } else if (interfaceC5720tN instanceof C5716lG) {
                this.f63080nc = ((C5716lG) interfaceC5720tN).m56245Sg();
            }
        }
    }
}
