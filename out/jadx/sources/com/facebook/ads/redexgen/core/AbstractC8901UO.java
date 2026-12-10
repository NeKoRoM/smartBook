package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8901UO extends AbstractC8550Oi {
    public static byte[] A00;

    static {
        A0D();
    }

    public static String A0C(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 22);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A00 = new byte[]{106, 111, 111, 110, Ascii.DEL, 106, 98, 103, 120};
    }

    public abstract void A14();

    public abstract void A15();

    public abstract void A16();

    public abstract boolean A17();

    public abstract boolean A18();

    public AbstractC8901UO(C8554Om c8554Om, boolean z2) {
        super(c8554Om, z2);
        if (C8187Im.A12(c8554Om.A05())) {
            if (c8554Om.A09() != null) {
                c8554Om.A09().setCTAClickListener(getCtaButton());
            }
            getTitleDescContainer().setCTAClickListener(getCtaButton());
        }
    }

    public final void A13() {
        if (C8187Im.A12(this.A06.A05()) && this.A06.A09() != null) {
            this.A06.A09().setCTAClickListener(getCtaButton());
        }
    }

    public void setAdDetailsClickListener(AbstractC8520OE abstractC8520OE) {
        if (C8187Im.A12(this.A06.A05()) && abstractC8520OE != null) {
            abstractC8520OE.setOnClickListener(AbstractC8547Of.A03(getCtaButton(), A0C(0, 9, 29)));
        }
    }

    public void setupNativeCtaExtension(C8650QK c8650qk) {
    }
}
