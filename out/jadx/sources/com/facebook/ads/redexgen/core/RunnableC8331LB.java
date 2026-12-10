package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.LB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8331LB implements Runnable {
    public static String[] A04 = {"nCRFoG2V5rxtp9CJ0zj2vqX2pOjohwfk", "4wjnoNx3VOTWdL7VvzY4PdOFwDa8aAyk", "NZwRvgeKfVOQj3OAbWBZydUCa0", "QhytIBUnuaSIq9HsTJzjLcd0Gyd", "BSNgfeEt9bBv41mFKDcPuiwW51mPbBL", "ThuVKQMdtpTlOVe04IgNONUKoYEgRLHM", "EXwZjrYuwLfsbcbpnacjwuDYCB43acny", "AVskEroBo8UlfYPInQ7Yx5KSddGfFQyi"};
    public final /* synthetic */ C9236Zr A00;
    public final /* synthetic */ InterfaceC8355LZ A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ int[] A03;

    public RunnableC8331LB(int[] iArr, String str, C9236Zr c9236Zr, InterfaceC8355LZ interfaceC8355LZ) {
        this.A03 = iArr;
        this.A02 = str;
        this.A00 = c9236Zr;
        this.A01 = interfaceC8355LZ;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            int[] iArr = this.A03;
            iArr[0] = iArr[0] + 1000;
            int i3 = this.A03[0];
            if (A04[5].charAt(0) == 'R') {
                throw new RuntimeException();
            }
            String[] strArr = A04;
            strArr[6] = "K9ogtrTQz9r2EYsYEG2F5l0cYywtmYZ4";
            strArr[7] = "6mL3lrEUp2ULAISFIzSh85ZjlbRVvlWv";
            if (i3 > 600000) {
                AbstractC8332LC.A02.removeCallbacks(this);
                AbstractC8332LC.A03.remove(this.A02);
            } else {
                if (AbstractC8332LC.A08(this.A00.getPackageManager(), this.A02)) {
                    AbstractC8332LC.A02.removeCallbacks(this);
                    AbstractC8332LC.A03.remove(this.A02);
                    this.A01.ACv(this.A02);
                    return;
                }
                AbstractC8332LC.A02.postDelayed(this, 1000L);
            }
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            if (A04[2].length() != 26) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[4] = "FQThdvyXjGVQZyAeyGp3f4l1pRfTgr0";
            strArr2[3] = "sqm3iAA5OiJF7R8ZxJPsoNc3WTf";
        }
    }
}
