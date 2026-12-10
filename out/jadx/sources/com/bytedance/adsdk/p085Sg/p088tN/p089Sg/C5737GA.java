package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.C5716lG;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.InterfaceC5748GA;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.GA */
/* JADX INFO: loaded from: classes7.dex */
public class C5737GA implements InterfaceC5745tN {

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC5748GA<Float, Float> f63192Sg;
    private final String YFl;

    public C5737GA(String str, InterfaceC5748GA<Float, Float> interfaceC5748GA) {
        this.YFl = str;
        this.f63192Sg = interfaceC5748GA;
    }

    /* JADX INFO: renamed from: Sg */
    public InterfaceC5748GA<Float, Float> m56285Sg() {
        return this.f63192Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, YFl yFl) {
        return new C5716lG(njR, yFl, this);
    }

    public String YFl() {
        return this.YFl;
    }
}
