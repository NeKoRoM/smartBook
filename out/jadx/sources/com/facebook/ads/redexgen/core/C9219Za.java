package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Za */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9219Za implements InterfaceC8742Ro {
    public static byte[] A01;
    public final C9236Zr A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{82, 39, 76, 72, 39, 90, 101, 101, 102, 39, 88, 101, Ascii.DEL, 126, 99, 100, 109, 39, 94, 101, 97, 111, 100, Ascii.f52482FF, 10, Ascii.f52483FS, Ascii.f52493VT, 84, Ascii.CAN, Ascii.f52488RS, Ascii.f52483FS, Ascii.ETB, Ascii.f52480CR};
    }

    public C9219Za(C9236Zr c9236Zr) {
        this.A00 = c9236Zr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8742Ro
    public final Map<String, String> A6A(boolean z2) {
        HashMap map = new HashMap();
        if (!AbstractC74556H.A00().A04()) {
            map.put(A00(0, 23, 64), C75998q.A00().A01(this.A00, true).A03());
        }
        map.put(A00(23, 10, 51), AbstractC76028t.A06(new C75728O(this.A00), this.A00, z2));
        return map;
    }
}
