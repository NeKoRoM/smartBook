package com.bytedance.adsdk.p085Sg.p091vc;

/* JADX INFO: loaded from: classes7.dex */
public class AlY {

    /* JADX INFO: renamed from: Sg */
    private int f63353Sg;
    private float YFl;

    public void YFl(float f3) {
        float f4 = this.YFl + f3;
        this.YFl = f4;
        int i3 = this.f63353Sg + 1;
        this.f63353Sg = i3;
        if (i3 == Integer.MAX_VALUE) {
            this.YFl = f4 / 2.0f;
            this.f63353Sg = i3 / 2;
        }
    }
}
