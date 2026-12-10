package com.facebook.ads.redexgen.core;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.H7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8086H7 extends AbstractC9417cp<EnumC71100e> {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 115);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{83, 90, 81, 81};
    }

    public C8086H7(String str) {
        super(str);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9417cp
    /* JADX INFO: renamed from: A05, reason: merged with bridge method [inline-methods] */
    public final C71040Y A04(EnumC71100e enumC71100e) {
        return new C71040Y(this, enumC71100e == null ? A00(0, 4, IronSourceConstants.FIRST_INSTANCE_RESULT) : enumC71100e.A03());
    }
}
