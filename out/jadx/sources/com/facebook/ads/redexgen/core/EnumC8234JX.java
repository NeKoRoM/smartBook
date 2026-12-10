package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.JX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC8234JX {
    A06(-1, 100, 1, 0),
    A07(-1, 120, 2, 1),
    A08(-1, 300, 3, 2),
    A09(-1, CommonGatewayClient.CODE_400, 4, 3),
    A0A(-1, 50, 5, 4),
    A0B(-1, -1, 6, 5);

    public static byte[] A04;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{Ascii.DLE, Ascii.f52484GS, 17, Ascii.f52492US, Ascii.DLE, Ascii.f52482FF, 7, 105, 104, 104, 95, 82, 94, 80, 95, 67, 72, 38, 37, 39, 91, 86, 90, 84, 91, 71, 76, 32, 35, 35, 115, 126, 114, 124, 115, 111, 100, Ascii.f52489SI, Ascii.f52493VT, Ascii.f52493VT, 91, 86, 90, 84, 91, 71, 76, 38, 35, 82, 69, 67, 84, 95, 68, 89, 78, 65, 77, 73, 67};
    }

    static {
        A02();
    }

    EnumC8234JX(int i3, int i4, int i5, int i6) {
        this.A03 = i3;
        this.A01 = i4;
        this.A02 = i5;
        this.A00 = i6;
    }

    @Nullable
    public static EnumC8234JX A00(int i3) {
        for (EnumC8234JX enumC8234JX : values()) {
            if (enumC8234JX.A00 == i3) {
                return enumC8234JX;
            }
        }
        return null;
    }

    public final int A04() {
        return this.A01;
    }

    public final int A05() {
        return this.A02;
    }

    public final int A06() {
        return this.A03;
    }
}
