package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.C5721vc;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5753vc;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.Sg */
/* JADX INFO: loaded from: classes14.dex */
public class C5738Sg implements InterfaceC5745tN {
    private final boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC5748GA<PointF, PointF> f63199Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final C5753vc f63200tN;

    /* JADX INFO: renamed from: wN */
    private final boolean f63201wN;

    public C5738Sg(String str, InterfaceC5748GA<PointF, PointF> interfaceC5748GA, C5753vc c5753vc, boolean z2, boolean z3) {
        this.YFl = str;
        this.f63199Sg = interfaceC5748GA;
        this.f63200tN = c5753vc;
        this.AlY = z2;
        this.f63201wN = z3;
    }

    public boolean AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public InterfaceC5748GA<PointF, PointF> m56288Sg() {
        return this.f63199Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, YFl yFl) {
        return new C5721vc(njR, yFl, this);
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public C5753vc m56289tN() {
        return this.f63200tN;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m56290wN() {
        return this.f63201wN;
    }
}
