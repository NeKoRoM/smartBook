package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9398cW implements InterfaceC74706X {
    public static byte[] A04;
    public final /* synthetic */ InterfaceC71280x A00;
    public final /* synthetic */ C8039GK A01;
    public final /* synthetic */ C7941Ei A02;
    public final /* synthetic */ C8430Mm A03;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-109, -82, -74, -71, -78, -79, 109, -63, -68, 109, -79, -68, -60, -69, -71, -68, -82, -79, 109, -82, 109, -70, -78, -79, -74, -82, 123};
    }

    public C9398cW(C8039GK c8039gk, C8430Mm c8430Mm, InterfaceC71280x interfaceC71280x, C7941Ei c7941Ei) {
        this.A01 = c8039gk;
        this.A03 = c8430Mm;
        this.A00 = interfaceC71280x;
        this.A02 = c7941Ei;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABT() {
        AdErrorType adErrorType = AdErrorType.CACHE_FAILURE_ERROR;
        String strA00 = A00(0, 27, 69);
        this.A02.A0E().A38(C8376Lu.A01(this.A01.A00), adErrorType.getErrorCode(), strA00);
        this.A00.ACN(this.A01, C8242Jg.A01(adErrorType, strA00));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC74706X
    public final void ABc() {
        this.A03.A0J();
        this.A00.ABO(this.A01, this.A03);
        this.A02.A0E().A44(this.A01.A01 != null);
    }
}
