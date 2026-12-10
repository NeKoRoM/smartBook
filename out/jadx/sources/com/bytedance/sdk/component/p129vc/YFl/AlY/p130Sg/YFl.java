package com.bytedance.sdk.component.p129vc.YFl.AlY.p130Sg;

/* JADX INFO: loaded from: classes7.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private int f64653Sg;
    private int YFl;

    YFl(int i3, int i4, long j3) {
        if (i4 < i3) {
            throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
        }
        this.YFl = i3;
        this.f64653Sg = i4;
    }

    public static YFl AlY() {
        return new YFl(1, 100, -1L);
    }

    /* JADX INFO: renamed from: tN */
    public static YFl m57536tN() {
        return new YFl(1, 100, 172800000L);
    }

    /* JADX INFO: renamed from: wN */
    public static YFl m57537wN() {
        return new YFl(3, 100, 172800000L);
    }

    /* JADX INFO: renamed from: Sg */
    public int m57538Sg() {
        return this.f64653Sg;
    }

    public int YFl() {
        return this.YFl;
    }
}
