package com.bytedance.adsdk.p085Sg.p088tN.YFl;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.pDU;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class NjR implements InterfaceC5748GA<PointF, PointF> {

    /* JADX INFO: renamed from: Sg */
    private final C5749Sg f63257Sg;
    private final C5749Sg YFl;

    public NjR(C5749Sg c5749Sg, C5749Sg c5749Sg2) {
        this.YFl = c5749Sg;
        this.f63257Sg = c5749Sg2;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    /* JADX INFO: renamed from: Sg */
    public boolean mo56335Sg() {
        return this.YFl.mo56335Sg() && this.f63257Sg.mo56335Sg();
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    public YFl<PointF, PointF> YFl() {
        return new pDU(this.YFl.YFl(), this.f63257Sg.YFl());
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    /* JADX INFO: renamed from: tN */
    public List<com.bytedance.adsdk.p085Sg.DSW.YFl<PointF>> mo56336tN() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
