package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.YFl.YFl.Wwa;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.qsH;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.lG */
/* JADX INFO: loaded from: classes2.dex */
public class C5742lG implements InterfaceC5745tN {
    private final boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private final int f63218Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final qsH f63219tN;

    public C5742lG(String str, int i3, qsH qsh, boolean z2) {
        this.YFl = str;
        this.f63218Sg = i3;
        this.f63219tN = qsh;
        this.AlY = z2;
    }

    /* JADX INFO: renamed from: Sg */
    public qsH m56302Sg() {
        return this.f63219tN;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, YFl yFl) {
        return new Wwa(njR, yFl, this);
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m56303tN() {
        return this.AlY;
    }

    public String toString() {
        return "ShapePath{name=" + this.YFl + ", index=" + this.f63218Sg + '}';
    }
}
