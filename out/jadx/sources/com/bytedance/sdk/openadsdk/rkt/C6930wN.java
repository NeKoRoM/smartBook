package com.bytedance.sdk.openadsdk.rkt;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.pDU;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.rkt.wN */
/* JADX INFO: loaded from: classes8.dex */
class C6930wN implements AlY {
    private int AlY;

    /* JADX INFO: renamed from: Sg */
    private AlY f67384Sg;
    long YFl = System.currentTimeMillis();

    /* JADX INFO: renamed from: tN */
    private int f67385tN;

    /* JADX INFO: renamed from: wN */
    private int f67386wN;

    public C6930wN(AlY alY, int i3, int i4, int i5) {
        this.f67384Sg = alY;
        this.f67385tN = i3;
        this.AlY = i4;
        this.f67386wN = i5;
    }

    @Override // com.bytedance.sdk.openadsdk.rkt.AlY
    public com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl generatorModel() {
        com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl yFlGeneratorModel = this.f67384Sg.generatorModel();
        yFlGeneratorModel.YFl(BuildConfig.VERSION_NAME);
        yFlGeneratorModel.YFl(this.f67385tN);
        yFlGeneratorModel.m59989Sg(this.AlY);
        yFlGeneratorModel.m59995tN(this.f67386wN);
        yFlGeneratorModel.m59990Sg(this.YFl);
        yFlGeneratorModel.m59998vc(NjR.m58904Sg().m58927wN());
        yFlGeneratorModel.AlY(pDU.AlY());
        return yFlGeneratorModel;
    }
}
