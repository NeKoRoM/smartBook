package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7780Bo extends AbstractC8793Sd {
    public static byte[] A01;
    public final /* synthetic */ C8946V7 A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 120);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{38, 57, 52, 53, Utf8.REPLACEMENT_BYTE, Ascii.f52481EM, 62, 36, 53, 34, 35, 36, 57, 36, 49, 60, Ascii.NAK, 38, 53, 62, 36};
    }

    public C7780Bo(C8946V7 c8946v7) {
        this.A00 = c8946v7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A03(C76349P c76349p) {
        this.A00.A06.A4Q(A00(0, 21, 40), c76349p);
    }
}
