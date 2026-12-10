package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cg */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9408cg extends AbstractRunnableC8294KY {
    public static byte[] A02;
    public final /* synthetic */ C71270w A00;
    public final /* synthetic */ String A01;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{36, 48, 39, 51, 55, 39, 44, 33, 59, Ascii.f52484GS, 33, 35, 50, 50, 43, 44, 37};
    }

    public C9408cg(C71270w c71270w, String str) {
        this.A00 = c71270w;
        this.A01 = str;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC8294KY
    public final void A06() {
        String strA00 = A00(0, 17, 81);
        try {
            this.A00.A06.await();
            if (this.A00.A0J(this.A01)) {
                ((C71591S) this.A00.A02.A05().get(this.A01)).A04((int) (System.currentTimeMillis() / 1000));
                this.A00.A02.A07(this.A01);
                this.A00.A02.A06();
                this.A00.A08();
            }
        } catch (InterruptedException e3) {
            this.A00.A03.A07().AA0(strA00, AbstractC75628E.A1B, new C75638F(e3));
        } catch (JSONException e4) {
            this.A00.A0M();
            this.A00.A03.A07().AA0(strA00, AbstractC75628E.A1A, new C75638F(e4));
        }
    }
}
