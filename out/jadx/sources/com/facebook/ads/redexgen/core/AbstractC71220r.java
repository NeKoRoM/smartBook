package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0r */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC71220r {
    public static byte[] A04;
    public boolean A00;
    public final AbstractC71230s A01;
    public final C9237Zs A02;
    public final C8738Rk A03;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-2, 34, 37, 39, Ascii.SUB, 40, 40, Ascii.f52488RS, 36, 35, -43, 33, 36, Ascii.f52483FS, Ascii.f52483FS, Ascii.SUB, Ascii.f52481EM};
    }

    public abstract void A06(Map<String, String> map);

    public AbstractC71220r(C9237Zs c9237Zs, AbstractC71230s abstractC71230s, C8738Rk c8738Rk) {
        this.A02 = c9237Zs;
        this.A01 = abstractC71230s;
        this.A03 = c8738Rk;
    }

    public final void A03() {
        if (this.A00) {
            return;
        }
        if (this.A01 != null) {
            this.A01.A00();
        }
        Map<String, String> extraData = new C8514O8().A03(this.A03).A05();
        A06(extraData);
        this.A00 = true;
        AbstractC8332LC.A04(this.A02, A00(0, 17, 60));
        AbstractC71230s abstractC71230s = this.A01;
    }
}
