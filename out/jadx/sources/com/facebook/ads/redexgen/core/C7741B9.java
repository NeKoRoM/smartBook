package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.B9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7741B9 extends AbstractC8797Sh {
    public static byte[] A01;
    public final /* synthetic */ C8597PT A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{19, 4, 4, Ascii.f52481EM, 4};
    }

    public C7741B9(C8597PT c8597pt) {
        this.A00 = c8597pt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.AbstractC76068x
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final void A03(C8798Si c8798Si) {
        new Handler(Looper.getMainLooper()).post(new RunnableC8595PR(this));
        this.A00.A0B.AE1(A00(0, 5, WebSocketProtocol.PAYLOAD_SHORT), this.A00.A03());
    }
}
