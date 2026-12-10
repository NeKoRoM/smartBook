package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW.C5675Sg;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import java.util.Collections;

/* JADX INFO: loaded from: classes13.dex */
public class pDU extends YFl<PointF, PointF> {
    protected C5675Sg<Float> AlY;
    private final PointF DSW;
    private final YFl<Float, Float> NjR;
    private final YFl<Float, Float> qsH;

    /* JADX INFO: renamed from: vc */
    private final PointF f63050vc;

    /* JADX INFO: renamed from: wN */
    protected C5675Sg<Float> f63051wN;

    public pDU(YFl<Float, Float> yFl, YFl<Float, Float> yFl2) {
        super(Collections.emptyList());
        this.f63050vc = new PointF();
        this.DSW = new PointF();
        this.qsH = yFl;
        this.NjR = yFl2;
        YFl(qsH());
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: NjR, reason: merged with bridge method [inline-methods] */
    public PointF DSW() {
        return YFl(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public PointF YFl(YFl<PointF> yFl, float f3) {
        if (this.AlY != null && this.qsH.m56214tN() != null) {
            this.qsH.m56216wN();
            throw null;
        }
        if (this.f63051wN != null && this.NjR.m56214tN() != null) {
            this.NjR.m56216wN();
            throw null;
        }
        this.DSW.set(this.f63050vc.x, 0.0f);
        PointF pointF = this.DSW;
        pointF.set(pointF.x, this.f63050vc.y);
        return this.DSW;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    public void YFl(float f3) {
        this.qsH.YFl(f3);
        this.NjR.YFl(f3);
        this.f63050vc.set(this.qsH.DSW().floatValue(), this.NjR.DSW().floatValue());
        for (int i3 = 0; i3 < this.YFl.size(); i3++) {
            this.YFl.get(i3).YFl();
        }
    }
}
