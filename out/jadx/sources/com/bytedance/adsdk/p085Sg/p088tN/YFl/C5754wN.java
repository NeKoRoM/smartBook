package com.bytedance.adsdk.p085Sg.p088tN.YFl;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5704eT;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5706nc;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.YFl.wN */
/* JADX INFO: loaded from: classes3.dex */
public class C5754wN implements InterfaceC5748GA<PointF, PointF> {
    private final List<YFl<PointF>> YFl;

    public C5754wN(List<YFl<PointF>> list) {
        this.YFl = list;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    /* JADX INFO: renamed from: Sg */
    public boolean mo56335Sg() {
        return this.YFl.size() == 1 && this.YFl.get(0).m56156wN();
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    public com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<PointF, PointF> YFl() {
        return this.YFl.get(0).m56156wN() ? new C5704eT(this.YFl) : new C5706nc(this.YFl);
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA
    /* JADX INFO: renamed from: tN */
    public List<YFl<PointF>> mo56336tN() {
        return this.YFl;
    }
}
