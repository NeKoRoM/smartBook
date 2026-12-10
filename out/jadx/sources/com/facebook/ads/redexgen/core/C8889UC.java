package com.facebook.ads.redexgen.core;

import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8889UC extends AbstractRunnableC8294KY {
    public static byte[] A01;
    public final /* synthetic */ C8597PT A00;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ IronSourceConstants.FIRST_INSTANCE_RESULT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{87, 104, 101, 100, 110, 33, 118, 96, 114, 33, 111, 100, 119, 100, 115, 33, 113, 115, 100, 113, 96, 115, 100, 101};
    }

    public C8889UC(C8597PT c8597pt) {
        this.A00 = c8597pt;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (!this.A00.A03) {
            this.A00.A0I(A00(0, 24, BuildConfig.API_LEVEL));
        }
    }
}
