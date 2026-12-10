package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.HG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8095HG extends AbstractC9417cp<EnumC70960Q> {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 44);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{-56, -49, -58, -58};
    }

    public C8095HG(String str) {
        super(str);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9417cp
    /* JADX INFO: renamed from: A05, reason: merged with bridge method [inline-methods] */
    public final C71040Y A04(EnumC70960Q enumC70960Q) {
        return new C71040Y(this, enumC70960Q == null ? A00(0, 4, 46) : A00(0, 0, 18) + enumC70960Q.A03());
    }
}
