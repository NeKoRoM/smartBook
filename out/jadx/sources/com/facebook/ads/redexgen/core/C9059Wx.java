package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wx */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9059Wx extends C8088H9 {
    public static byte[] A02;
    public final int A00;
    public final Map<String, List<String>> A01;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{Ascii.NAK, 34, 52, 55, 40, 41, 52, 34, 103, 36, 40, 35, 34, 125, 103};
    }

    public C9059Wx(int i3, Map<String, List<String>> map, C8082H3 c8082h3) {
        super(A00(0, 15, 77) + i3, c8082h3, 1);
        this.A00 = i3;
        this.A01 = map;
    }
}
