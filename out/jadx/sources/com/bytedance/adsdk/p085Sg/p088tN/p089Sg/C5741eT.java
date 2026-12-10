package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.C5710EH;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.eT */
/* JADX INFO: loaded from: classes4.dex */
public class C5741eT implements InterfaceC5745tN {
    private final C5749Sg AlY;

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC5748GA<PointF, PointF> f63215Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final InterfaceC5748GA<PointF, PointF> f63216tN;

    /* JADX INFO: renamed from: wN */
    private final boolean f63217wN;

    public C5741eT(String str, InterfaceC5748GA<PointF, PointF> interfaceC5748GA, InterfaceC5748GA<PointF, PointF> interfaceC5748GA2, C5749Sg c5749Sg, boolean z2) {
        this.YFl = str;
        this.f63215Sg = interfaceC5748GA;
        this.f63216tN = interfaceC5748GA2;
        this.AlY = c5749Sg;
        this.f63217wN = z2;
    }

    public InterfaceC5748GA<PointF, PointF> AlY() {
        return this.f63215Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public C5749Sg m56299Sg() {
        return this.AlY;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, YFl yFl) {
        return new C5710EH(njR, yFl, this);
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public InterfaceC5748GA<PointF, PointF> m56300tN() {
        return this.f63216tN;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f63215Sg + ", size=" + this.f63216tN + '}';
    }

    /* JADX INFO: renamed from: wN */
    public boolean m56301wN() {
        return this.f63217wN;
    }
}
