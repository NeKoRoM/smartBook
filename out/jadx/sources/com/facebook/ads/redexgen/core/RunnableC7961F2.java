package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.F2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC7961F2 implements Runnable {
    public static String[] A02 = {"x1ImPPPTYQz955", "lS7Iq3mlhvp0NAoRRVHA8Oz5HQvhl3iY", "WP", "d92B", "5RRWdgCxNSFTqcCfS84JRr0EKxmlldxS", "ey8EnIzWKuMibGIPcoL68MAWlf1vFZl7", "obfMwY5lf3G4LNEo9oJdTQQoEgEvrjKt", "oJ"};
    public final /* synthetic */ C7965F6 A00;
    public final /* synthetic */ InterfaceC7968F9 A01;

    public RunnableC7961F2(C7965F6 c7965f6, InterfaceC7968F9 interfaceC7968F9) {
        this.A00 = c7965f6;
        this.A01 = interfaceC7968F9;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            this.A01.ADI(this.A00.A00, this.A00.A01);
        } catch (Throwable th) {
            String[] strArr = A02;
            if (strArr[3].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[1] = "irnzGaE0pC1AeQFnqDAUM03C1zRYWmmH";
            strArr2[4] = "FybO5yP9NPMGTQGFbzlQjGz2anjCZr15";
            AbstractC8286KQ.A00(th, this);
        }
    }
}
