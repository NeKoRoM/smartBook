package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.U7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8884U7 extends AbstractC8737Rj {
    public static byte[] A01;
    public final /* synthetic */ AbstractC8883U6 A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-37, -32, -39, -31, -26, -35, -36, -41, -39, -36, -41, -31, -26, -36, -35, -16};
    }

    public C8884U7(AbstractC8883U6 abstractC8883U6) {
        this.A00 = abstractC8883U6;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8737Rj
    public final void A03() {
        if (!this.A00.A09.A07()) {
            this.A00.A09.A05();
            if (!TextUtils.isEmpty(this.A00.A05.A1U())) {
                Map<String, String> mapA05 = new C8514O8().A03(this.A00.A0C).A02(this.A00.A09).A04(this.A00.A05.A0b()).A05();
                mapA05.put(A00(0, 16, 42), A00(0, 0, 96) + this.A00.A01);
                this.A00.A07.AA6(this.A00.A05.A1U(), mapA05);
                C8303Kh.A00(this.A00.A06).A0E(this.A00.A0B.A83(), this.A00.A05.A1U());
                C71601T.A07(this.A00.A05.A1Q(), this.A00.A06);
                this.A00.A06.A0E().A36();
                if (!this.A00.A03) {
                    AbstractC72152M.A02(this.A00.A05.A0a(), AbstractC8360Le.A00(this.A00.A05.A0c()));
                }
                if (!this.A00.A04) {
                    this.A00.A0A.A4P(this.A00.A0B.A7Z());
                }
            }
        }
    }
}
