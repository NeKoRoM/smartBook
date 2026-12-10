package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import java.util.List;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fl */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8004Fl extends AbstractC9379cD {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772012L;

    static {
        A04();
    }

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A00 = new byte[]{52, 59, 46, 51, 44, Utf8.REPLACEMENT_BYTE};
    }

    public C8004Fl(List<C71461F> list) {
        super(list);
    }

    public static C8004Fl A02(JSONObject jSONObject, C9237Zs c9237Zs) {
        C8004Fl c8004Fl = new C8004Fl(AbstractC9379cD.A08(jSONObject, c9237Zs, new C9375c9()));
        c8004Fl.A1Y(jSONObject);
        c8004Fl.A0u(A03(0, 6, 107));
        return c8004Fl;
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
