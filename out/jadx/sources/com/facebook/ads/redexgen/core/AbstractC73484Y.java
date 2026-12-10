package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4Y */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC73484Y {
    public static byte[] A03;
    public int A00;
    public final Rect A01;
    public final AbstractC73644o A02;

    static {
        A04();
    }

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A03 = new byte[]{-6, -1, 7, -14, -3, -6, -11, -79, 0, 3, -6, -10, -1, 5, -14, 5, -6, 0, -1};
    }

    public abstract int A06();

    public abstract int A07();

    public abstract int A08();

    public abstract int A09();

    public abstract int A0A();

    public abstract int A0B();

    public abstract int A0C(View view);

    public abstract int A0D(View view);

    public abstract int A0E(View view);

    public abstract int A0F(View view);

    public abstract int A0G(View view);

    public abstract int A0H(View view);

    public abstract void A0J(int i3);

    public AbstractC73484Y(AbstractC73644o abstractC73644o) {
        this.A00 = Integer.MIN_VALUE;
        this.A01 = new Rect();
        this.A02 = abstractC73644o;
    }

    public /* synthetic */ AbstractC73484Y(AbstractC73644o abstractC73644o, C9297ar c9297ar) {
        this(abstractC73644o);
    }

    public static C9297ar A00(AbstractC73644o abstractC73644o) {
        return new C9297ar(abstractC73644o);
    }

    public static C9296aq A01(AbstractC73644o abstractC73644o) {
        return new C9296aq(abstractC73644o);
    }

    public static AbstractC73484Y A02(AbstractC73644o abstractC73644o, int i3) {
        switch (i3) {
            case 0:
                return A00(abstractC73644o);
            case 1:
                return A01(abstractC73644o);
            default:
                throw new IllegalArgumentException(A03(0, 19, 19));
        }
    }

    public final int A05() {
        if (Integer.MIN_VALUE == this.A00) {
            return 0;
        }
        return A0B() - this.A00;
    }

    public final void A0I() {
        this.A00 = A0B();
    }
}
