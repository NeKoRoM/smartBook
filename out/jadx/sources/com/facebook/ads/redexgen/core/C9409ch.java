package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ch */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9409ch extends AbstractRunnableC8294KY {
    public static byte[] A02;
    public final /* synthetic */ C71270w A00;
    public final /* synthetic */ String A01;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-77, -65, -78, -66, -62, -78, -69, -80, -58, -84, -80, -82, -67, -67, -74, -69, -76};
    }

    public C9409ch(C71270w c71270w, String str) {
        this.A00 = c71270w;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        try {
            this.A00.A06.await();
            synchronized (this.A00.A02) {
                try {
                    Iterator<String> itKeys = this.A00.A02.A05().keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (this.A00.A0J(this.A01)) {
                            this.A00.A0E((C71591S) this.A00.A02.A05().get(next), next, next.equals(this.A01));
                        }
                    }
                    this.A00.A02.A06();
                    this.A00.A08();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e3) {
            InterfaceC75618D interfaceC75618DA07 = this.A00.A03.A07();
            String encryptedId = A00(0, 17, 22);
            interfaceC75618DA07.AA0(encryptedId, AbstractC75628E.A1B, new C75638F(e3));
        } catch (JSONException e4) {
            this.A00.A0M();
            InterfaceC75618D interfaceC75618DA08 = this.A00.A03.A07();
            String encryptedId2 = A00(0, 17, 22);
            interfaceC75618DA08.AA0(encryptedId2, AbstractC75628E.A1A, new C75638F(e4));
        }
    }
}
