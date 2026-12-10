package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.HM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8101HM extends AbstractC9427cz {
    public static byte[] A01;
    public final long A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 38);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-31, -11, Ascii.f52482FF, -76, 7, -3, Ascii.f52490SO, -7, -76, 1, 9, 7, 8, -76, -10, -7, -76, 4, 3, 7, -3, 8, -3, 10, -7, -76, 2, 9, 1, -10, -7, 6, -75};
    }

    public C8101HM(long j3) {
        if (j3 > 0) {
            this.A00 = j3;
            return;
        }
        throw new IllegalArgumentException(A00(0, 33, InterfaceC13347c3.d.b.f99517h));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9427cz
    public final boolean A08(File file, long j3, int i3) {
        return j3 <= this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9427cz, com.facebook.ads.redexgen.core.InterfaceC70810B
    public final /* bridge */ /* synthetic */ void AH9(File file) throws IOException {
        super.AH9(file);
    }
}
