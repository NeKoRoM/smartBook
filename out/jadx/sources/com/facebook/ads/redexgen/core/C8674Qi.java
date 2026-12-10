package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qi */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8674Qi {
    public static byte[] A07;
    public final C8822T7 A02;
    public final C8819T4 A04;
    public final String A05;
    public final Map<String, String> A06;
    public final AbstractC8796Sg A03 = new AbstractC8796Sg() { // from class: com.facebook.ads.redexgen.X.9X
        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.facebook.ads.redexgen.core.AbstractC76068x
        /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
        public final void A03(C76359Q c76359q) {
            C8820T5 c8820t5 = new C8820T5(this.A00.A05, c76359q.A03(), c76359q.A01(), c76359q.A02());
            if (c76359q.A00() >= 0.05d) {
                c8820t5.A06(c76359q.A01());
            }
            C8674Qi.A00(this.A00);
            this.A00.A04.A0C(c8820t5);
        }
    };
    public int A01 = 0;
    public int A00 = 0;

    static {
        A04();
    }

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 31);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A07 = new byte[]{-116, -99, -116, -107, -101, -122, -112, -107, -117, -116, -97, 3, Ascii.f52489SI, -2, 10, 2, -4, 0, Ascii.f52482FF, Ascii.DC2, Ascii.f52493VT, 17, -90, -78, -95, -83, -91, -77};
    }

    public C8674Qi(C8822T7 c8822t7, String str, Map<String, String> extraParams) {
        this.A05 = str;
        this.A02 = c8822t7;
        this.A06 = extraParams;
        this.A04 = new C8819T4(this.A05);
        this.A02.getEventBus().A05(this.A03);
    }

    public static /* synthetic */ int A00(C8674Qi c8674Qi) {
        int i3 = c8674Qi.A01;
        c8674Qi.A01 = i3 + 1;
        return i3;
    }

    public final Map<String, String> A05() {
        String strA04 = C8819T4.A04(this.A04.A0B());
        HashMap map = new HashMap();
        if (this.A06 != null) {
            map.putAll(this.A06);
        }
        if (strA04 == null) {
            strA04 = A02(0, 0, 25);
        }
        map.put(A02(22, 6, 33), strA04);
        map.put(A02(11, 11, WebSocketProtocol.PAYLOAD_SHORT), String.valueOf(this.A01));
        int i3 = this.A00 + 1;
        this.A00 = i3;
        map.put(A02(0, 11, 8), String.valueOf(i3));
        return map;
    }

    public final void A06() {
        this.A02.getEventBus().A06(this.A03);
    }
}
