package com.bytedance.sdk.openadsdk.component.p160wN;

import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.wN.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C6582Sg {
    private int AlY;

    /* JADX INFO: renamed from: Sg */
    private int f66058Sg;
    private int YFl;

    /* JADX INFO: renamed from: tN */
    private Wwa f66059tN;

    /* JADX INFO: renamed from: vc */
    private boolean f66060vc;

    /* JADX INFO: renamed from: wN */
    private String f66061wN;

    public C6582Sg(int i3, int i4, int i5, String str) {
        this.YFl = i3;
        this.f66058Sg = i4;
        this.AlY = i5;
        this.f66061wN = str;
    }

    public C6582Sg(int i3, int i4, Wwa wwa) {
        this.YFl = i3;
        this.f66058Sg = i4;
        this.f66059tN = wwa;
    }

    public Wwa AlY() {
        return this.f66059tN;
    }

    /* JADX INFO: renamed from: Sg */
    public int m58632Sg() {
        return this.YFl;
    }

    public void YFl(boolean z2) {
        this.f66060vc = z2;
    }

    public boolean YFl() {
        return this.f66060vc;
    }

    /* JADX INFO: renamed from: tN */
    public int m58633tN() {
        return this.f66058Sg;
    }

    /* JADX INFO: renamed from: vc */
    public String m58634vc() {
        return this.f66061wN;
    }

    /* JADX INFO: renamed from: wN */
    public int m58635wN() {
        return this.AlY;
    }
}
