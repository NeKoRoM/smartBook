package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC8272KB {
    A04,
    A03,
    A02;

    public static byte[] A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ BuildConfig.API_LEVEL);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{42, 47, 56, 122, 109, 109, 112, 109, 6, Ascii.f52484GS, Ascii.CAN, Ascii.f52484GS, Ascii.f52483FS, 4, Ascii.f52484GS};
    }

    static {
        A01();
    }
}
