package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.List;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fn */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8006Fn extends AbstractC9379cD {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772012L;

    static {
        A04();
    }

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 91);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{Utf8.REPLACEMENT_BYTE, 60, 51, 51, 56, 47};
    }

    public C8006Fn(List<C71461F> list) {
        super(list);
    }

    public static C8006Fn A02(JSONObject jSONObject, C9237Zs c9237Zs) {
        C8006Fn c8006Fn = new C8006Fn(AbstractC9379cD.A08(jSONObject, c9237Zs, new C9378cC()));
        c8006Fn.A1Y(jSONObject);
        c8006Fn.A0u(A03(0, 6, 6));
        return c8006Fn;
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
