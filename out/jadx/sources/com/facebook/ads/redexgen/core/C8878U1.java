package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.U1 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8878U1 implements InterfaceC8336LG {
    public static String[] A01 = {"", "vSeS2rx23zUd4am5Wdo", "UtlZDzt7", "dNEruPHPdkyj182N7GwirLXq8Db2eecB", "b1VGcsOgsecYYY6uN1zNid8VodysKnsR", "yg", "RqC1uxvv784HDfNbZXUq5U9jCsQW0kUg", "5jFX4DLWV5nBObgEbVC73yk5ncCVY3Kv"};
    public final /* synthetic */ C7707Ab A00;

    public C8878U1(C7707Ab c7707Ab) {
        this.A00 = c7707Ab;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ABb() {
        this.A00.A0F.ABi(this.A00.A0A);
        this.A00.A0F.ABK();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8336LG
    public final void ADF(float f3) {
        int i3;
        float duration = (this.A00.A0A - f3) + (this.A00.A0V ? 0 : this.A00.A0I.getDuration());
        C7707Ab c7707Ab = this.A00;
        if (A01[4].charAt(2) != 'V') {
            throw new RuntimeException();
        }
        A01[7] = "iUY2DHYRiluzyO05ci2O9gzQrrq6c2GK";
        if (!c7707Ab.A0V) {
            i3 = this.A00.A09;
        } else {
            C7707Ab c7707Ab2 = this.A00;
            String[] strArr = A01;
            if (strArr[5].length() != strArr[1].length()) {
                A01[4] = "jZVNpY3PkhFJgbxs6TiKD4bRtw9FJmgD";
                i3 = c7707Ab2.A0A;
            } else {
                throw new RuntimeException();
            }
        }
        float seenTime = i3;
        this.A00.A0F.AHJ(duration / seenTime);
    }
}
