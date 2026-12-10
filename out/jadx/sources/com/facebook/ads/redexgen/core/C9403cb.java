package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cb */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9403cb extends AbstractC8737Rj {
    public static byte[] A01;
    public final /* synthetic */ C8040GL A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{78, 77, 66, 66, 73, 94};
    }

    public C9403cb(C8040GL c8040gl) {
        this.A00 = c8040gl;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8737Rj
    public final void A03() {
        if (!this.A00.A07.A07()) {
            this.A00.A07.A05();
            this.A00.A04.A0E().A46(this.A00.A02 != null);
            this.A00.A04.A0E().A36();
            AbstractC72152M.A02(this.A00.A03.A0a(), AbstractC8360Le.A00(A00(0, 6, 63)));
            this.A00.A05.AA6(this.A00.A03.A1U(), new C8514O8().A03(this.A00.A0C).A02(this.A00.A07).A04(this.A00.A03.A0b()).A05());
            if (C8187Im.A14(this.A00.A04)) {
                C8303Kh.A00(this.A00.A04).A0E(AdPlacementType.BANNER.toString(), this.A00.A03.A1U());
            }
            C71601T.A07(this.A00.A03 == null ? null : this.A00.A03.A1Q(), this.A00.A04);
            this.A00.A0C.A0V();
        }
    }
}
