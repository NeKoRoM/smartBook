package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ci */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9410ci extends AbstractRunnableC8294KY {
    public static byte[] A02;
    public final /* synthetic */ C71270w A00;
    public final /* synthetic */ JSONObject A01;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{117, 97, 118, 98, 102, 118, 125, 112, 106, 76, 112, 114, 99, 99, 122, 125, 116};
    }

    public C9410ci(C71270w c71270w, JSONObject jSONObject) {
        this.A00 = c71270w;
        this.A01 = jSONObject;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        try {
            this.A00.A05.await();
            synchronized (this.A00.A02) {
                try {
                    this.A00.A02.A0B(this.A01);
                    this.A00.A06.countDown();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e3) {
            this.A00.A03.A07().AA0(A00(0, 17, 25), AbstractC75628E.A1B, new C75638F(e3));
        } catch (JSONException e4) {
            this.A00.A0M();
            this.A00.A03.A07().AA0(A00(0, 17, 25), AbstractC75628E.A1A, new C75638F(e4));
        }
    }
}
