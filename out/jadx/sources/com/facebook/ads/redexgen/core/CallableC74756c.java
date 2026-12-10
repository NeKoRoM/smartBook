package com.facebook.ads.redexgen.core;

import android.net.TrafficStats;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6c */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class CallableC74756c implements Callable<Boolean> {
    public static byte[] A02;
    public final C74746b A00;
    public final /* synthetic */ C74786f A01;

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-34, -46, -29, -36, -26, -31, -25, -38, -43, -42, -32};
    }

    public CallableC74756c(C74786f c74786f, C74746b c74746b) {
        this.A01 = c74786f;
        this.A00 = c74746b;
    }

    private final Boolean A00() throws Throwable {
        String strA01;
        if (AbstractC8286KQ.A02(this)) {
            return null;
        }
        try {
            TrafficStats.setThreadStatsTag(61453);
            if (this.A00.A04) {
                strA01 = A01(0, 6, 72);
            } else {
                strA01 = A01(6, 5, 72);
            }
            String str = this.A00.A08;
            String creativeType = this.A00.A07;
            C707606 c707606 = new C707606(str, creativeType, this.A00.A06, strA01, this.A00.A02, this.A00.A05);
            c707606.A04 = this.A00.A03;
            c707606.A02 = this.A00.A01;
            c707606.A05 = this.A00.A04;
            if (C74816i.A06(this.A01.A04)) {
                C74786f.A0F.put(this.A00.A08, c707606);
            }
            return Boolean.valueOf(C74786f.A03(this.A01.A04.A01()).AFn(c707606) != null);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            return null;
        }
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
        if (AbstractC8286KQ.A02(this)) {
            return null;
        }
        try {
            return A00();
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
            return null;
        }
    }
}
