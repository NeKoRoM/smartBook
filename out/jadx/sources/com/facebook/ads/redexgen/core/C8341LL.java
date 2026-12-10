package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.LL */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8341LL {
    public static byte[] A05;
    public static String[] A06 = {"hdh4k6eZclrlxxYg19ck", "OIQuDIQFpzBifrZrtJIvg4BasUaQd63c", "6y0NffGMqcG8EugdtirNjkqg6svCH2Zl", "13Ua2r6CYJwc6p6BI5coDxRAaPqMz7yS", "7WkbYpbXunBRly3lB1oHckvOip2eqLp6", "2PYz6J8qU0vRqLO17bgOak7iCaiihwk", "gvpJ77qQnx", "SLFhDDNvl2CxgKHJ1vqMDyCxDe74woQD"};
    public boolean A00 = false;
    public final Handler A01 = new Handler(Looper.getMainLooper());
    public final AbstractC9379cD A02;
    public final C9237Zs A03;
    public final InterfaceC8339LJ A04;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 2);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{84, 91, 94, 84, 92, 104, 68, 88, 66, 69, 84, 82};
    }

    static {
        A03();
    }

    public C8341LL(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD, InterfaceC8339LJ interfaceC8339LJ) {
        this.A03 = c9237Zs;
        this.A04 = interfaceC8339LJ;
        this.A02 = abstractC9379cD;
    }

    public static C8341LL A01(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD, InterfaceC8339LJ interfaceC8339LJ) {
        Object creativeAsCtaLoggingHelper = c9237Zs.A0H();
        if (creativeAsCtaLoggingHelper == null) {
            creativeAsCtaLoggingHelper = new C8341LL(c9237Zs, abstractC9379cD, interfaceC8339LJ);
            c9237Zs.A0O(creativeAsCtaLoggingHelper);
        }
        return (C8341LL) creativeAsCtaLoggingHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(String str, C71601T c71601t, String str2) {
        Map<String, String> mapA05 = new C8514O8().A03(null).A02(null).A05();
        mapA05.put(A02(0, 12, 53), str);
        this.A03.A09().AA9(str2, mapA05);
        if (c71601t != null) {
            C71601T.A06(c71601t, this.A03);
        }
        if (C8187Im.A2J(this.A03)) {
            HashMap map = new HashMap();
            map.put(AbstractC9414cm.A03, Boolean.TRUE.toString());
            map.put(AbstractC9414cm.A04, Boolean.TRUE.toString());
            map.put(AbstractC9414cm.A05, Boolean.TRUE.toString());
            this.A03.A09().AAI(str2, map);
        }
        this.A04.ACa();
    }

    private void A06(String str, C71601T c71601t, String str2, long j3) {
        this.A00 = true;
        this.A01.postDelayed(new RunnableC8338LI(this, str, c71601t, str2), j3);
    }

    public static boolean A07(C9237Zs c9237Zs) {
        return C8187Im.A1W(c9237Zs) && C8322L2.A0H(c9237Zs);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    public final C8340LK A0A(AbstractC9379cD abstractC9379cD) {
        boolean z2;
        if (C8187Im.A1c(this.A03)) {
            z2 = abstractC9379cD.A17() && A07(this.A03);
            return new C8340LK(z2, z2);
        }
        boolean zA17 = abstractC9379cD.A17();
        if (zA17) {
            boolean zA07 = A07(this.A03);
            String[] strArr = A06;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[2] = "D5RQoHah0ZffyX7n6MMHscTeZuBHZQ8g";
            strArr2[4] = "oKN8Sif1fTCm3hFJqGEcKAR8lt3N8fjA";
            z2 = zA07;
        }
        return new C8340LK(zA17, z2);
    }

    public final void A0B() {
        this.A00 = false;
        this.A01.removeCallbacksAndMessages(null);
    }

    public final void A0C(String str, C71601T c71601t, String str2) {
        A0B();
        A06(str, c71601t, str2, this.A02 != null ? this.A02.A0T() : 2000L);
    }

    public final void A0D(String str, C71601T c71601t, String str2) {
        A0B();
        A06(str, c71601t, str2, this.A02 != null ? this.A02.A0U() : 2000L);
    }
}
