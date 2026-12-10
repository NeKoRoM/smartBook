package com.facebook.ads.redexgen.core;

import com.json.InterfaceC13347c3;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9214ZV implements InterfaceC70990T {
    public static byte[] A01;
    public final C75317j A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-93, -73, -56, -82, -118, -71, -78, -78, -87, -80, -87, -40, -47, -47, -56, -49, -99, -125, -39, -24, -2, -52, -3, -20, -11, -5, -26, -117, -102, -109, -109, -118, -111, -68, -53, -60, -60, -69, -62, -75, -62, -59, -67, -67, -69, -70};
    }

    public C9214ZV(C75317j c75317j) {
        this.A00 = c75317j;
    }

    private void A02(int i3, String str, JSONObject jSONObject, boolean z2, int i4) {
        C75638F c75638f = new C75638F(A00(4, 6, 44));
        c75638f.A07(jSONObject);
        c75638f.A05(1);
        c75638f.A09(z2);
        c75638f.A04(i4);
        try {
            jSONObject.put(A00(33, 13, 62), C755688.A0H(this.A00));
        } catch (JSONException unused) {
        }
        this.A00.A07().AA1(A00(27, 6, 13), i3 + 4000, c75638f);
        if (this.A00.A04().A9O()) {
            String str2 = A00(10, 8, 75) + str + A00(0, 1, 99) + i3 + A00(1, 3, 118) + jSONObject.toString();
        }
    }

    public static boolean A03(EnumC71010V enumC71010V) {
        for (EnumC71010V enumC71010V2 : C9206ZN.A06) {
            if (enumC71010V2.equals(enumC71010V)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70990T
    public final void AA2(EnumC71010V enumC71010V, JSONObject jSONObject, int i3) {
        A02(enumC71010V.A03(), enumC71010V.toString(), jSONObject, A03(enumC71010V), i3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC70990T
    public final void AAN(int i3, JSONObject jSONObject) {
        A02(i3, A00(18, 9, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) + i3, jSONObject, false, 0);
    }
}
