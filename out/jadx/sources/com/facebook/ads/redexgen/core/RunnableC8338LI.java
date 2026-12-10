package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.os.Build;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.LI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC8338LI implements Runnable {
    public static byte[] A04;
    public static String[] A05 = {"rpDB7rKXNsFsWkDz6IFMGYiQm5SIurhV", "Zw7gqQaUB6b8OXSgkCM5acQChbi0fPQB", "ij96xAlSFdb9T8", "9lv2KZaF3yGNFfkp5oM5AxENUzlVWnoh", "BtiLNkHShKV4ox8o5K74B7kMcT6dIDQ3", "4qYR1HKsivt0y2MxZdwkaRz4cXsJEuH0", "44IOIp9GJ1CB282l", "5xjMlDyVDQDeuAskdNZft2cHBWd2iktp"};
    public final /* synthetic */ C71601T A00;
    public final /* synthetic */ C8341LL A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{56, 62, 40, Utf8.REPLACEMENT_BYTE, 46, 33, 36, 46, 38};
    }

    static {
        A01();
    }

    public RunnableC8338LI(C8341LL c8341ll, String str, C71601T c71601t, String str2) {
        this.A01 = c8341ll;
        this.A03 = str;
        this.A00 = c71601t;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (!this.A01.A00) {
                return;
            }
            boolean z2 = false;
            this.A01.A00 = false;
            Activity activityA0D = this.A01.A03.A0D();
            boolean z3 = false;
            int i3 = Build.VERSION.SDK_INT;
            String[] strArr = A05;
            if (strArr[1].charAt(30) != strArr[4].charAt(30)) {
                throw new RuntimeException();
            }
            A05[2] = "zngGPNErwRp983";
            if (i3 >= 24) {
                if (activityA0D != null && activityA0D.isInMultiWindowMode()) {
                    z2 = true;
                }
                z3 = z2;
            }
            if (!z3 && C8316Kw.A00().A03()) {
                return;
            }
            this.A01.A05(this.A03 != null ? this.A03 : A00(0, 9, 80), this.A00, this.A02);
        } catch (Throwable th) {
            if (A05[2].length() != 14) {
                AbstractC8286KQ.A00(th, this);
            } else {
                A05[2] = "Mnh0XYPOQy81qp";
                AbstractC8286KQ.A00(th, this);
            }
        }
    }
}
