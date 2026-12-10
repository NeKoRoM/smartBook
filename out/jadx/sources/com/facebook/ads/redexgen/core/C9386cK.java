package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9386cK extends AbstractC71220r {
    public static byte[] A02;
    public final C9384cI A00;
    public final InterfaceC8208J7 A01;

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 26);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{70, 69, 74, 74, 65, 86};
    }

    public C9386cK(C9237Zs c9237Zs, AbstractC71230s abstractC71230s, C8738Rk c8738Rk, InterfaceC8208J7 interfaceC8208J7, C9384cI c9384cI) {
        super(c9237Zs, abstractC71230s, c8738Rk);
        this.A01 = interfaceC8208J7;
        this.A00 = c9384cI;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71220r
    public final void A06(Map<String, String> map) {
        if (this.A00 != null && !TextUtils.isEmpty(this.A00.A6r())) {
            this.A02.A0E().A36();
            AbstractC72152M.A02(this.A00.A0X(), AbstractC8360Le.A00(A01(0, 6, 62)));
            this.A01.AA6(this.A00.A6r(), map);
            if (C8187Im.A14(this.A02)) {
                String string = AdPlacementType.MEDIUM_RECTANGLE.toString();
                C8303Kh c8303KhA00 = C8303Kh.A00(this.A02);
                String placementType = this.A00.A6r();
                c8303KhA00.A0E(string, placementType);
            }
        }
    }
}
