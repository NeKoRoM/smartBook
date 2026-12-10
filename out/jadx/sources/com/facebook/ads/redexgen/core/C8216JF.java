package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.JF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8216JF {
    public static byte[] A02;
    public final InterfaceC8208J7 A00;
    public final String A01;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-15, -13, -32, -14, -9, -18, -29};
    }

    public C8216JF(String str, InterfaceC8208J7 interfaceC8208J7) {
        this.A01 = str;
        this.A00 = interfaceC8208J7;
    }

    public static void A02(EnumC8215JE enumC8215JE, Map<String, String> map, String str, InterfaceC8208J7 interfaceC8208J7) {
        A03(enumC8215JE.A03(), map, str, interfaceC8208J7);
    }

    public static void A03(String str, Map<String, String> map, String str2, InterfaceC8208J7 interfaceC8208J7) {
        if (!AbstractC8218JH.A0B(str2, str)) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put(A00(0, 7, 81), str);
        interfaceC8208J7.AA3(str2, map);
    }

    public final void A04(EnumC8215JE enumC8215JE, Map<String, String> data) {
        A05(enumC8215JE.A03(), data);
    }

    public final void A05(String str, Map<String, String> data) {
        A03(str, data, this.A01, this.A00);
    }
}
