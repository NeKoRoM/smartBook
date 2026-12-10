package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8i */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C75918i {
    public static HashMap<String, String> A00;
    public static byte[] A01;
    public static String[] A02 = {"iAmMZEnTjRyKTNBZ", "vq5cthhr", "805H8tMQ6F09oxi1Jl38UficVRLMtQ", "JBRmxZg7", "Cn5UKxgX5LOr", "xwoZ6hhdKgqxJaNY", "yguqyABz11m3k", "UOBi89mTAaMo"};

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A02[5].length() != 16) {
                throw new RuntimeException();
            }
            A02[0] = "gDribvuqSsGNU0u3";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 70);
            i6++;
        }
    }

    public static void A02() {
        A01 = new byte[]{-69, -54, -54, -68, -49, -61, -58, -66, -60, -45, -45, -47, -60, -48, -56, 6, Ascii.NAK, Ascii.NAK, Ascii.ESC, 10, Ascii.ETB, Ascii.CAN, -15, 4, -3, -13, -5, -12, -38, -36, -47, -46, -39, -34, -30, 0, 4, 7, -10, 3, 4, 8, -7, 0, -51, -66, -59, -39, -48, -65, -52, -51, -61, -55, -56, -31, -45, -31, -31, -41, -35, -36, -19, -41, -46, -54, -41, -51, -37, -40, -46, -51};
    }

    static {
        A02();
    }

    public static synchronized Map<String, String> A01(C75317j c75317j) {
        if (A00 != null) {
            return new HashMap(A00);
        }
        A00 = new HashMap<>();
        A00.put(A00(22, 6, 105), c75317j.getPackageName());
        A03(c75317j, A00, null);
        return new HashMap(A00);
    }

    public static synchronized void A03(C75317j c75317j, Map<String, String> map, String str) {
        map.put(A00(41, 3, InterfaceC13347c3.d.b.f99518i), A00(65, 7, 35));
        map.put(A00(44, 11, 52), c75317j.A04().A8g());
        map.put(A00(33, 2, 73), c75317j.A04().A8f());
        map.put(A00(35, 6, 107), C75728O.A04);
        C75728O c75728o = new C75728O(c75317j, str);
        map.put(A00(15, 7, 127), c75728o.A06());
        map.put(A00(8, 7, 61), c75728o.A05());
        map.put(A00(0, 8, 52), String.valueOf(c75728o.A04()));
        map.put(A00(28, 5, 71), c75728o.A0A());
        map.put(A00(55, 10, 72), c75317j.A08().A02());
    }
}
