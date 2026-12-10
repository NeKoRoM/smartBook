package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8856Tf extends AbstractRunnableC8294KY {
    public static byte[] A02;
    public static String[] A03 = {"ziFc1AxLwl06l9cm2ro8EEkTqcfxuLTc", "Ot3h47XlIqwqlb0VDKX34tYNREgAb88h", "XErmhi3UBKLFfekLEXmFG5T5AXnu", "x4ahbzSdp8w2tJq97wkZytqruvrbxvGd", "5eNtQA6JlDjBFR49aczWqHsgt2phfPFu", "5gzf4", "tgwS2khKEZgsCudiehRL6tpdm2kFQW", "Wy"};
    public final /* synthetic */ C76459a A00;
    public final /* synthetic */ C76339O A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 14);
            if (A03[5].length() != 5) {
                throw new RuntimeException();
            }
            A03[2] = "VyWbJGKy3Ebs7lO";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{42, Ascii.f52484GS, Ascii.f52490SO, Ascii.f52490SO, Ascii.f52480CR, Ascii.SUB, 1, 6, Ascii.f52489SI, 72, 1, 6, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, 1, 6, 1, Ascii.f52483FS, Ascii.f52480CR, 4, 17};
    }

    static {
        A02();
    }

    public C8856Tf(C76459a c76459a, C76339O c76339o) {
        this.A00 = c76459a;
        this.A01 = c76339o;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        if (this.A00.A0J.getState() == EnumC8735Rh.A02 && this.A00.A0J.getCurrentPositionInMillis() == A00()) {
            this.A00.A0M(A00(0, 22, 102));
        }
    }
}
