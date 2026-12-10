package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;

/* JADX INFO: loaded from: classes11.dex */
public class qsH {
    private final boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private final com.bytedance.adsdk.p085Sg.p088tN.YFl.qsH f63236Sg;
    private final YFl YFl;

    /* JADX INFO: renamed from: tN */
    private final AlY f63237tN;

    /* JADX INFO: loaded from: classes3.dex */
    public enum YFl {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public qsH(YFl yFl, com.bytedance.adsdk.p085Sg.p088tN.YFl.qsH qsh, AlY alY, boolean z2) {
        this.YFl = yFl;
        this.f63236Sg = qsh;
        this.f63237tN = alY;
        this.AlY = z2;
    }

    public boolean AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public com.bytedance.adsdk.p085Sg.p088tN.YFl.qsH m56316Sg() {
        return this.f63236Sg;
    }

    public YFl YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public AlY m56317tN() {
        return this.f63237tN;
    }
}
