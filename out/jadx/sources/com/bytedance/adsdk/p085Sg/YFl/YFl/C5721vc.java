package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5738Sg;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5744qO;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.YFl.vc */
/* JADX INFO: loaded from: classes14.dex */
public class C5721vc implements YFl.InterfaceC28255YFl, InterfaceC5711GA, InterfaceC5715eT {
    private final YFl<?, PointF> AlY;

    /* JADX INFO: renamed from: Sg */
    private final String f63134Sg;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private final NjR f63135tN;

    /* JADX INFO: renamed from: vc */
    private final C5738Sg f63136vc;

    /* JADX INFO: renamed from: wN */
    private final YFl<?, PointF> f63137wN;
    private final Path YFl = new Path();
    private final C5712Sg DSW = new C5712Sg();

    public C5721vc(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, C5738Sg c5738Sg) {
        this.f63134Sg = c5738Sg.YFl();
        this.f63135tN = njR;
        YFl<PointF, PointF> YFl = c5738Sg.m56289tN().YFl();
        this.AlY = YFl;
        YFl<PointF, PointF> YFl2 = c5738Sg.m56288Sg().YFl();
        this.f63137wN = YFl2;
        this.f63136vc = c5738Sg;
        yFl.YFl(YFl);
        yFl.YFl(YFl2);
        YFl.YFl(this);
        YFl2.YFl(this);
    }

    /* JADX INFO: renamed from: Sg */
    private void m56251Sg() {
        this.qsH = false;
        this.f63135tN.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5711GA
    public Path AlY() {
        if (this.qsH) {
            return this.YFl;
        }
        this.YFl.reset();
        if (this.f63136vc.m56290wN()) {
            this.qsH = true;
            return this.YFl;
        }
        PointF pointFDSW = this.AlY.DSW();
        float f3 = pointFDSW.x / 2.0f;
        float f4 = pointFDSW.y / 2.0f;
        float f5 = f3 * 0.55228f;
        float f6 = 0.55228f * f4;
        this.YFl.reset();
        if (this.f63136vc.AlY()) {
            float f7 = -f4;
            this.YFl.moveTo(0.0f, f7);
            float f8 = 0.0f - f5;
            float f9 = -f3;
            float f10 = 0.0f - f6;
            this.YFl.cubicTo(f8, f7, f9, f10, f9, 0.0f);
            float f11 = f6 + 0.0f;
            this.YFl.cubicTo(f9, f11, f8, f4, 0.0f, f4);
            float f12 = f5 + 0.0f;
            this.YFl.cubicTo(f12, f4, f3, f11, f3, 0.0f);
            this.YFl.cubicTo(f3, f10, f12, f7, 0.0f, f7);
        } else {
            float f13 = -f4;
            this.YFl.moveTo(0.0f, f13);
            float f14 = f5 + 0.0f;
            float f15 = 0.0f - f6;
            this.YFl.cubicTo(f14, f13, f3, f15, f3, 0.0f);
            float f16 = f6 + 0.0f;
            this.YFl.cubicTo(f3, f16, f14, f4, 0.0f, f4);
            float f17 = 0.0f - f5;
            float f18 = -f3;
            this.YFl.cubicTo(f17, f4, f18, f16, f18, 0.0f);
            this.YFl.cubicTo(f18, f15, f17, f13, 0.0f, f13);
        }
        PointF pointFDSW2 = this.f63137wN.DSW();
        this.YFl.offset(pointFDSW2.x, pointFDSW2.y);
        this.YFl.close();
        this.DSW.YFl(this.YFl);
        this.qsH = true;
        return this.YFl;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        m56251Sg();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            InterfaceC5720tN interfaceC5720tN = list.get(i3);
            if (interfaceC5720tN instanceof wXo) {
                wXo wxo = (wXo) interfaceC5720tN;
                if (wxo.m56252Sg() == C5744qO.YFl.SIMULTANEOUSLY) {
                    this.DSW.YFl(wxo);
                    wxo.YFl(this);
                }
            }
        }
    }
}
