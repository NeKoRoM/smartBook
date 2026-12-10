package com.facebook.ads.redexgen.core;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.af */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9286af extends AbstractC73604k {
    public static String[] A01 = {"ofgeN", "GcYePxlnDkyLzFZQt8gXTfFAd", "bIohWxIGlUqKJ41hMBKnFxYrg", "ROugplE3NXuve66PKoPS6E1ZAyp", "eD20R2wAf", "s8oLKbIochRuLWrY7HR296xJjla", "faP6eJ6K6STeOEuOEXCJ6OuUaXzDbpLW", "oXM2gF3tn"};
    public boolean A00 = true;

    public abstract boolean A0R(AbstractC738256 abstractC738256);

    public abstract boolean A0S(AbstractC738256 abstractC738256);

    public abstract boolean A0T(AbstractC738256 abstractC738256, int i3, int i4, int i5, int i6);

    public abstract boolean A0U(AbstractC738256 abstractC738256, AbstractC738256 abstractC738257, int i3, int i4, int i5, int i6);

    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final boolean A0D(AbstractC738256 abstractC738256) {
        return !this.A00 || abstractC738256.A0Z();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final boolean A0E(AbstractC738256 abstractC738256, C73594j c73594j, C73594j c73594j2) {
        if (c73594j != null && (c73594j.A01 != c73594j2.A01 || c73594j.A03 != c73594j2.A03)) {
            return A0T(abstractC738256, c73594j.A01, c73594j.A03, c73594j2.A01, c73594j2.A03);
        }
        return A0R(abstractC738256);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final boolean A0F(AbstractC738256 abstractC738256, C73594j c73594j, C73594j c73594j2) {
        int i3 = c73594j.A01;
        int oldLeft = c73594j.A03;
        View view = abstractC738256.A0H;
        int oldTop = c73594j2 == null ? view.getLeft() : c73594j2.A01;
        String[] strArr = A01;
        if (strArr[7].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[7] = "jyZdeafgD";
        strArr2[4] = "NUmje91r8";
        int top = c73594j2 == null ? view.getTop() : c73594j2.A03;
        if (!abstractC738256.A0a() && (i3 != oldTop || oldLeft != top)) {
            view.layout(oldTop, top, view.getWidth() + oldTop, view.getHeight() + top);
            return A0T(abstractC738256, i3, oldLeft, oldTop, top);
        }
        return A0S(abstractC738256);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final boolean A0G(AbstractC738256 abstractC738256, C73594j c73594j, C73594j c73594j2) {
        if (c73594j.A01 != c73594j2.A01 || c73594j.A03 != c73594j2.A03) {
            return A0T(abstractC738256, c73594j.A01, c73594j.A03, c73594j2.A01, c73594j2.A03);
        }
        A0O(abstractC738256);
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73604k
    public final boolean A0H(AbstractC738256 abstractC738256, AbstractC738256 abstractC738257, C73594j c73594j, C73594j c73594j2) {
        int i3;
        int i4;
        int i5 = c73594j.A01;
        int i6 = c73594j.A03;
        if (abstractC738257.A0f()) {
            i3 = c73594j.A01;
            i4 = c73594j.A03;
        } else {
            i3 = c73594j2.A01;
            i4 = c73594j2.A03;
        }
        return A0U(abstractC738256, abstractC738257, i5, i6, i3, i4);
    }

    public final void A0N(AbstractC738256 abstractC738256) {
        A0C(abstractC738256);
    }

    public final void A0O(AbstractC738256 abstractC738256) {
        A0C(abstractC738256);
    }

    public final void A0P(AbstractC738256 abstractC738256) {
        A0C(abstractC738256);
    }

    public final void A0Q(AbstractC738256 abstractC738256, boolean z2) {
        A0C(abstractC738256);
    }
}
