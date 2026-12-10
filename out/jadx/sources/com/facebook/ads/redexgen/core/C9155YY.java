package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9155YY extends AbstractC7816CO {
    public static byte[] A03;
    public final long A00;
    public final List<C9155YY> A01;
    public final List<C9154YX> A02;

    static {
        A05();
    }

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ IronSourceConstants.FIRST_INSTANCE_RESULT);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{121, 58, 54, 55, 45, 56, 48, 55, 60, 43, 42, 99, 121, Ascii.CAN, 84, 93, 89, 78, 93, 75, 2, Ascii.CAN};
    }

    public C9155YY(int i3, long j3) {
        super(i3);
        this.A00 = j3;
        this.A02 = new ArrayList();
        this.A01 = new ArrayList();
    }

    public final C9155YY A06(int i3) {
        int size = this.A01.size();
        for (int i4 = 0; i4 < size; i4++) {
            C9155YY c9155yy = this.A01.get(i4);
            int childrenSize = ((AbstractC7816CO) c9155yy).A00;
            if (childrenSize == i3) {
                return c9155yy;
            }
        }
        return null;
    }

    public final C9154YX A07(int i3) {
        int size = this.A02.size();
        for (int i4 = 0; i4 < size; i4++) {
            C9154YX c9154yx = this.A02.get(i4);
            int childrenSize = ((AbstractC7816CO) c9154yx).A00;
            if (childrenSize == i3) {
                return c9154yx;
            }
        }
        return null;
    }

    public final void A08(C9155YY c9155yy) {
        this.A01.add(c9155yy);
    }

    public final void A09(C9154YX c9154yx) {
        this.A02.add(c9154yx);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7816CO
    public final String toString() {
        return AbstractC7816CO.A02(super.A00) + A04(13, 9, 74) + Arrays.toString(this.A02.toArray()) + A04(0, 13, 43) + Arrays.toString(this.A01.toArray());
    }
}
