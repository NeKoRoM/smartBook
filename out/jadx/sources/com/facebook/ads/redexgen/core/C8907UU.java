package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UU */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8907UU extends AbstractRunnableC8294KY {
    public static String[] A02 = {"LRx", "usnMdIZ0FvkqiUZevNTWLktoEg5pLAC7", "DXfpDntuFVUaB3iAC9xpEYaXMcysh68b", "KPagnGwIHNxRQqHn90bhIF", "OiThbZ96vqk0YqBrWrlbCPGqj", "zO4ylzajSSdkzzLOGvXbKRrkPLlgkkF6", "2QDKj7W9IPpyibsxcOZVzQQBEZY6mcrJ", "j8cJ2BFMipeHC45SmF0VkU4zcd"};
    public final /* synthetic */ C8903UQ A00;
    public final /* synthetic */ boolean A01;

    public C8907UU(C8903UQ c8903uq, boolean z2) {
        this.A00 = c8903uq;
        this.A01 = z2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        boolean z2;
        AbstractC8408MQ abstractC8408MQA09 = this.A00.A0L.A09();
        if (abstractC8408MQA09 != null) {
            if (this.A01) {
                z2 = false;
            } else {
                boolean zA0A = abstractC8408MQA09.A0A();
                if (A02[4].length() != 25) {
                    throw new RuntimeException();
                }
                A02[4] = "GjOMFYo3T7nhomgErVvGRCVPy";
                if (zA0A) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            abstractC8408MQA09.setPageDetailsVisible(z2);
            abstractC8408MQA09.setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }
}
