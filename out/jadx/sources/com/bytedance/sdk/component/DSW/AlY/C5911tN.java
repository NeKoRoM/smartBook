package com.bytedance.sdk.component.DSW.AlY;

/* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.AlY.tN */
/* JADX INFO: loaded from: classes14.dex */
public class C5911tN {

    /* JADX INFO: renamed from: Sg */
    private Sg f63848Sg;
    private YFl YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.AlY.tN$Sg */
    public interface Sg {
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.AlY.tN$YFl */
    /* JADX INFO: loaded from: classes2.dex */
    public enum YFl {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.AlY.tN$tN */
    private static class tN {
        private static final C5911tN YFl = new C5911tN();
    }

    private C5911tN() {
        this.YFl = YFl.OFF;
        this.f63848Sg = new C5910Sg();
    }

    public static void YFl(YFl yFl) {
        synchronized (C5911tN.class) {
            tN.YFl.YFl = yFl;
        }
    }
}
