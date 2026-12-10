package com.facebook.ads.redexgen.core;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fm */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8005Fm extends AbstractC9379cD implements Serializable {
    public static byte[] A00 = null;
    public static String[] A01 = {"", "DwBpRdjhynFrlzLsBFrR", "QSeBoONoLaQYOKTzvkglRPiKzJDmlw8V", "7gQnCJoaPerIMpa6ilCeIjK7d9DzDLkx", "0G82UgBGsFbmab2LaOSe1R1N", "BET7yFkEMT8u6XlB2K", "", "QGCw11GNV2Lw2F7bA4MSMYlzIGOyIq"};
    public static final long serialVersionUID = 5751287062553772011L;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 54);
            if (A01[5].length() != 18) {
                throw new RuntimeException();
            }
            A01[4] = "xBe8M";
            bArrCopyOfRange[i6] = b3;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{86, 81, 75, 90, 77, 76, 75, 86, 75, 86, 94, 83};
    }

    static {
        A04();
    }

    public C8005Fm(List<C71461F> list) {
        super(list);
    }

    public static C8005Fm A02(JSONObject jSONObject, C9237Zs c9237Zs) {
        C8005Fm c8005Fm = new C8005Fm(AbstractC9379cD.A08(jSONObject, c9237Zs, new C9376cA()));
        c8005Fm.A1Y(jSONObject);
        c8005Fm.A0u(A03(0, 12, 9));
        return c8005Fm;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71451E
    public final int A0R() {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71451E
    public final int A0S() {
        return 0;
    }
}
