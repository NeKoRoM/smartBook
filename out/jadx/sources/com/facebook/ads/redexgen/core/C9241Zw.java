package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zw */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9241Zw implements InterfaceC70910L {
    public static byte[] A01;
    public static String[] A02 = {"DkadTd3hzRbbbOHMxE7l2HcIgF77c2Wg", "0ZuZJmAU8cZIcQf3szyGmXM5AilOTJtQ", "s7OtZpyonCiYFMYFU1WCjmQvHXym6FPj", "3vySfQzjuhiXchKud6RTPthf0ulaYdWV", "CDvhYqwZm7dYJUP65EPDHmFcAmisUun7", "F", "FueLju8lXT0mR7zmJE5", "4fFvsSsvSh6WJapTHyxRGbQ9SIVR6447"};
    public final /* synthetic */ C9236Zr A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {-89, -85, -97, -91, -93};
        String[] strArr = A02;
        if (strArr[4].charAt(11) == strArr[0].charAt(11)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[4] = "8YVOAkqjlCZIfPO923uAjm7vB9HJVDjx";
        strArr2[0] = "zjuPMStvlm1D7VGZIKzQB2odE0473uv0";
        A01 = bArr;
    }

    static {
        A01();
    }

    public C9241Zw(C9236Zr c9236Zr) {
        this.A00 = c9236Zr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70910L
    public final void A9u(Throwable th) {
        this.A00.A07().AA0(A00(0, 5, 39), AbstractC75628E.A1e, new C75638F(th));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70910L
    public final void AA5(Throwable th) {
        this.A00.A07().AA0(A00(0, 5, 39), AbstractC75628E.A1g, new C75638F(th));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70910L
    public final void AEs(String str, int i3, String str2, Long l2, Long l3, C707606 c707606) {
        C74816i.A05(this.A00, c707606.A06, c707606.A08, c707606.A09, c707606.A07, c707606.A03, i3, str2, l2, l3, null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70910L
    public final void AEt(String str, boolean z2, C707606 c707606) {
        C74816i.A04(this.A00, new C74806h(c707606.A06, c707606.A08, c707606.A07, c707606.A03, str), z2);
    }
}
