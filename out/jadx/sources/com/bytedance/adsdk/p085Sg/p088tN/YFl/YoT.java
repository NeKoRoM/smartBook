package com.bytedance.adsdk.p085Sg.p088tN.YFl;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.rkt;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;

/* JADX INFO: loaded from: classes5.dex */
public class YoT implements InterfaceC5745tN {
    private final C5749Sg AlY;
    private final C5749Sg DSW;
    private final C5749Sg NjR;

    /* JADX INFO: renamed from: Sg */
    private final InterfaceC5748GA<PointF, PointF> f63258Sg;
    private final C5754wN YFl;
    private final C5749Sg qsH;

    /* JADX INFO: renamed from: tN */
    private final DSW f63259tN;

    /* JADX INFO: renamed from: vc */
    private final C5749Sg f63260vc;

    /* JADX INFO: renamed from: wN */
    private final AlY f63261wN;

    public YoT() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public YoT(C5754wN c5754wN, InterfaceC5748GA<PointF, PointF> interfaceC5748GA, DSW dsw, C5749Sg c5749Sg, AlY alY, C5749Sg c5749Sg2, C5749Sg c5749Sg3, C5749Sg c5749Sg4, C5749Sg c5749Sg5) {
        this.YFl = c5754wN;
        this.f63258Sg = interfaceC5748GA;
        this.f63259tN = dsw;
        this.AlY = c5749Sg;
        this.f63261wN = alY;
        this.qsH = c5749Sg2;
        this.NjR = c5749Sg3;
        this.f63260vc = c5749Sg4;
        this.DSW = c5749Sg5;
    }

    public C5749Sg AlY() {
        return this.AlY;
    }

    public C5749Sg DSW() {
        return this.NjR;
    }

    public C5749Sg NjR() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: Sg */
    public InterfaceC5748GA<PointF, PointF> m56337Sg() {
        return this.f63258Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, YFl yFl) {
        return null;
    }

    public C5754wN YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: nc */
    public rkt m56338nc() {
        return new rkt(this);
    }

    public C5749Sg qsH() {
        return this.f63260vc;
    }

    /* JADX INFO: renamed from: tN */
    public DSW m56339tN() {
        return this.f63259tN;
    }

    /* JADX INFO: renamed from: vc */
    public C5749Sg m56340vc() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: wN */
    public AlY m56341wN() {
        return this.f63261wN;
    }
}
