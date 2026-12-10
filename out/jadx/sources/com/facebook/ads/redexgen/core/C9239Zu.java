package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zu */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9239Zu implements InterfaceC8723RV {
    public static byte[] A04;
    public static String[] A05 = {"5xwnqBcSwQdKZIKpCxhEhIB1ehz5rbXz", "SVnny4sMHrVxDT0mCWgznsGyNwA0K29Q", "WSedDxIDZVsWQqxlis9Ww20KqcWIyEnI", "k4ruqDXMLqmQWww9EukWiXBxmglEjOwQ", "qeuUn3ZO1g9cCLbTYKy8rfCeNqsjP", "lwrAvEwGJvKZaAaN19YZU8UxJCWRUSKU", "KAMWqSOuX5oAD", "9nA6fjXGqk7Q6o3drz3rA7fb0omaCvC"};
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ CallableC74736a A02;
    public final /* synthetic */ C74746b A03;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 48);
            if (A05[5].charAt(12) == 'F') {
                throw new RuntimeException();
            }
            A05[5] = "k7DX94ZUmS6mjbqg2Uqpnt5MM6ksEeAZ";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        if (A05[5].charAt(12) == 'F') {
            throw new RuntimeException();
        }
        A05[4] = "84A19LE3N5skcLW3UxwckiEcHwoNq";
        A04 = new byte[]{Ascii.DC2, Ascii.f52493VT, 8, Ascii.f52493VT, Ascii.f52482FF, Ascii.DC4, Ascii.f52493VT, -9, -22, -27, -26, -16};
    }

    static {
        A01();
    }

    public C9239Zu(CallableC74736a callableC74736a, C74746b c74746b, long j3, long j4) {
        this.A02 = callableC74736a;
        this.A03 = c74746b;
        this.A00 = j3;
        this.A01 = j4;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8723RV
    public final void ABm(boolean z2) {
        if (C74816i.A06(this.A02.A01.A04)) {
            C74806h c74806h = new C74806h(this.A03.A06, this.A03.A07, A00(7, 5, 81), this.A03.A02, this.A03.A08);
            C74816i.A04(this.A02.A01.A04, c74806h, z2);
            if (!z2) {
                C74816i.A05(this.A02.A01.A04, this.A03.A06, this.A03.A07, this.A03.A08, A00(7, 5, 81), this.A03.A02, IronSourceConstants.IS_CALLBACK_AD_DISPLAYED, null, Long.valueOf(this.A00), Long.valueOf(System.currentTimeMillis() - this.A01), null);
            }
            C74786f.A0A().put(c74806h.A04, c74806h);
        }
        try {
            this.A02.A00.put(true);
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8723RV
    public final void ABu(Throwable th) {
        if (C74816i.A06(this.A02.A01.A04)) {
            C74816i.A05(this.A02.A01.A04, this.A03.A06, this.A03.A07, this.A03.A08, A00(7, 5, 81), this.A03.A02, 2119, th != null ? th.toString() : A00(0, 7, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR), null, Long.valueOf(System.currentTimeMillis() - this.A01), null);
        }
        try {
            this.A02.A00.put(false);
        } catch (InterruptedException unused) {
        }
    }
}
