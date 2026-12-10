package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.YFl.YFl.rkt;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;

/* JADX INFO: loaded from: classes14.dex */
public class YoT implements InterfaceC5745tN {
    private final com.bytedance.adsdk.p085Sg.p088tN.YFl.YoT AlY;

    /* JADX INFO: renamed from: Sg */
    private final C5749Sg f63212Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final C5749Sg f63213tN;

    /* JADX INFO: renamed from: wN */
    private final boolean f63214wN;

    public YoT(String str, C5749Sg c5749Sg, C5749Sg c5749Sg2, com.bytedance.adsdk.p085Sg.p088tN.YFl.YoT yoT, boolean z2) {
        this.YFl = str;
        this.f63212Sg = c5749Sg;
        this.f63213tN = c5749Sg2;
        this.AlY = yoT;
        this.f63214wN = z2;
    }

    public com.bytedance.adsdk.p085Sg.p088tN.YFl.YoT AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public C5749Sg m56296Sg() {
        return this.f63212Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, YFl yFl) {
        return new rkt(njR, yFl, this);
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public C5749Sg m56297tN() {
        return this.f63213tN;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m56298wN() {
        return this.f63214wN;
    }
}
