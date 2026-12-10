package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.U2 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8879U2 extends AbstractRunnableC8294KY {
    public static byte[] A02;
    public static String[] A03 = {"mPUp", "QaVG6HdjpkfaxAZj0g", "f", "awRGdU6dgRZhiPVlhe", "rFOzx0t9VnUrXKVKNhKeQ4JnbF82l9OW", "Jupus4hVDLzI", "SNB8L6kKTybUpjfk2kEtWCUyw", "zmy1APRNrfa5"};
    public final /* synthetic */ C7707Ab A00;
    public final /* synthetic */ C76339O A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 26);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-43, 8, -7, -7, -8, 5, -4, 1, -6, -77, -4, 1, -9, -8, -7, -4, 1, -4, 7, -8, -1, Ascii.f52482FF};
    }

    static {
        A02();
    }

    public C8879U2(C7707Ab c7707Ab, C76339O c76339o) {
        this.A00 = c7707Ab;
        this.A01 = c76339o;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (this.A00.A0I.getState() == EnumC8735Rh.A02) {
            C7707Ab c7707Ab = this.A00;
            String[] strArr = A03;
            if (strArr[2].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            A03[3] = "r7zn";
            if (c7707Ab.A0I.getCurrentPositionInMillis() == A00()) {
                this.A00.A0F.AE0(A00(0, 22, 121));
            }
        }
    }
}
