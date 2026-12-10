package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5752tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5753vc;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.vc */
/* JADX INFO: loaded from: classes.dex */
public class C5746vc implements InterfaceC5745tN {
    private final AlY AlY;
    private final C5749Sg DSW;

    /* JADX INFO: renamed from: GA */
    private final boolean f63243GA;
    private final Wwa.EnumC5740Sg NjR;

    /* JADX INFO: renamed from: Sg */
    private final DSW f63244Sg;
    private final String YFl;
    private final C5749Sg YoT;

    /* JADX INFO: renamed from: eT */
    private final List<C5749Sg> f63245eT;

    /* JADX INFO: renamed from: nc */
    private final float f63246nc;
    private final Wwa.YFl qsH;

    /* JADX INFO: renamed from: tN */
    private final C5752tN f63247tN;

    /* JADX INFO: renamed from: vc */
    private final C5753vc f63248vc;

    /* JADX INFO: renamed from: wN */
    private final C5753vc f63249wN;

    public C5746vc(String str, DSW dsw, C5752tN c5752tN, AlY alY, C5753vc c5753vc, C5753vc c5753vc2, C5749Sg c5749Sg, Wwa.YFl yFl, Wwa.EnumC5740Sg enumC5740Sg, float f3, List<C5749Sg> list, C5749Sg c5749Sg2, boolean z2) {
        this.YFl = str;
        this.f63244Sg = dsw;
        this.f63247tN = c5752tN;
        this.AlY = alY;
        this.f63249wN = c5753vc;
        this.f63248vc = c5753vc2;
        this.DSW = c5749Sg;
        this.qsH = yFl;
        this.NjR = enumC5740Sg;
        this.f63246nc = f3;
        this.f63245eT = list;
        this.YoT = c5749Sg2;
        this.f63243GA = z2;
    }

    public AlY AlY() {
        return this.AlY;
    }

    public C5749Sg DSW() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: GA */
    public boolean m56320GA() {
        return this.f63243GA;
    }

    public Wwa.EnumC5740Sg NjR() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: Sg */
    public DSW m56321Sg() {
        return this.f63244Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, YFl yFl) {
        return new com.bytedance.adsdk.p085Sg.YFl.YFl.NjR(njR, yFl, this);
    }

    public String YFl() {
        return this.YFl;
    }

    public float YoT() {
        return this.f63246nc;
    }

    /* JADX INFO: renamed from: eT */
    public C5749Sg m56322eT() {
        return this.YoT;
    }

    /* JADX INFO: renamed from: nc */
    public List<C5749Sg> m56323nc() {
        return this.f63245eT;
    }

    public Wwa.YFl qsH() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: tN */
    public C5752tN m56324tN() {
        return this.f63247tN;
    }

    /* JADX INFO: renamed from: vc */
    public C5753vc m56325vc() {
        return this.f63248vc;
    }

    /* JADX INFO: renamed from: wN */
    public C5753vc m56326wN() {
        return this.f63249wN;
    }
}
