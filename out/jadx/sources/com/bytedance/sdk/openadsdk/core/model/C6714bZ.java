package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.utils.C6987zB;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.bZ */
/* JADX INFO: loaded from: classes13.dex */
public class C6714bZ {
    private long DSW;
    private long NjR;

    /* JADX INFO: renamed from: Sg */
    public long f66721Sg;
    public boolean YFl;

    /* JADX INFO: renamed from: eT */
    private int f66722eT;

    /* JADX INFO: renamed from: nc */
    private long f66723nc;
    private long qsH;

    /* JADX INFO: renamed from: vc */
    private long f66725vc;

    /* JADX INFO: renamed from: wN */
    private long f66726wN;

    /* JADX INFO: renamed from: tN */
    private C6987zB f66724tN = C6987zB.m60194Sg();
    private C6987zB AlY = C6987zB.m60194Sg();

    public long AlY() {
        return this.DSW;
    }

    public long DSW() {
        return this.f66723nc;
    }

    /* JADX INFO: renamed from: Sg */
    public long m59415Sg() {
        return this.f66726wN;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59416Sg(C6987zB c6987zB) {
        this.AlY = c6987zB;
        this.NjR = c6987zB.YFl(this.f66724tN);
    }

    public C6987zB YFl() {
        return this.f66724tN;
    }

    public void YFl(int i3) {
        this.f66722eT = i3;
    }

    public void YFl(long j3) {
        this.f66723nc = j3;
    }

    public void YFl(C6987zB c6987zB) {
        this.f66724tN = c6987zB;
    }

    public void YFl(C6987zB c6987zB, C6987zB c6987zB2, int i3, C6987zB c6987zB3) {
        this.f66726wN = c6987zB.YFl(this.f66724tN);
        this.f66725vc = c6987zB2.YFl(c6987zB);
        this.DSW = i3;
        this.qsH = c6987zB3.YFl(c6987zB2);
    }

    public int qsH() {
        return this.f66722eT;
    }

    /* JADX INFO: renamed from: tN */
    public long m59417tN() {
        return this.f66725vc;
    }

    /* JADX INFO: renamed from: vc */
    public long m59418vc() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: wN */
    public long m59419wN() {
        return this.qsH;
    }
}
