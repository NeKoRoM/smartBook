package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Locale;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.SP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC8779SP {
    A03(A01(37, 3, WebSocketProtocol.PAYLOAD_SHORT)),
    A04(A01(40, 7, 55));

    public static byte[] A01;
    public String A00;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 117);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{48, 50, 58, 108, 75, 83, 68, 73, 76, 65, 5, 86, 64, 87, 83, 64, 87, 5, 87, 64, 86, 85, 74, 75, 86, 64, Ascii.f52492US, 5, 0, 86, 51, 40, 45, 40, 41, 49, 40, 106, 104, 96, 55, 44, 41, 44, 45, 53, 44};
    }

    static {
        A02();
    }

    EnumC8779SP(String str) {
        this.A00 = str;
    }

    public static EnumC8779SP A00(String str) {
        for (EnumC8779SP enumC8779SP : values()) {
            if (enumC8779SP.A00.equals(str)) {
                return enumC8779SP;
            }
        }
        throw new IllegalArgumentException(String.format(Locale.US, A01(3, 27, 80), str));
    }
}
