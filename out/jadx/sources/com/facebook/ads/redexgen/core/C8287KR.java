package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KR */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8287KR implements InterfaceC8760S6 {
    public static byte[] A01;
    public final boolean A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ WebSocketProtocol.PAYLOAD_SHORT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{75, Ascii.f52490SO, 48, Ascii.f52483FS, Ascii.f52484GS, 7, Ascii.SYN, Ascii.f52484GS, 7, 73, 83, 42, Ascii.f52484GS, Ascii.ESC, Ascii.f52484GS, 17, Ascii.f52490SO, Ascii.f52484GS, 88, Ascii.f52480CR, 10, Ascii.DC4, 66, 88, Ascii.f52488RS, 57, 44, 57, 56, 62, 119, 109};
    }

    public C8287KR(boolean z2) {
        this.A00 = z2;
    }

    private void A02(Map<String, List<String>> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                for (String header : map.get(str)) {
                    String str2 = str + A00(1, 1, 74) + header;
                }
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8760S6
    public final boolean A9X() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8760S6
    public final void AAO(HttpURLConnection httpURLConnection, Object obj) throws IOException {
        String str = httpURLConnection.getRequestMethod() + A00(0, 1, 21) + httpURLConnection.getURL().toString();
        if (obj instanceof String) {
            String str2 = A00(2, 9, 13) + ((String) obj);
        }
        A02(httpURLConnection.getRequestProperties());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8760S6
    public final void AAP(InterfaceC8743Rp interfaceC8743Rp) {
        if (interfaceC8743Rp != null) {
            String str = A00(11, 13, 6) + interfaceC8743Rp.getUrl();
            String str2 = A00(24, 8, 51) + interfaceC8743Rp.A8R();
            A02(interfaceC8743Rp.A7X());
        }
    }
}
