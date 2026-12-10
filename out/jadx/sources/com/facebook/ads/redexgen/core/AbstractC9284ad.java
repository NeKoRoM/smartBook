package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ad */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9284ad extends AbstractC73674r {
    public static byte[] A03;
    public static String[] A04 = {"VI3k6vbyE", "wbKxmRtdnLanYPPQlq0AQ7UHjncjxjam", "7rHsxeXjhwTRluKKUSI3i7DNAgzyS", "RLsJgHk6VqLvU3GrilIJimxIkswsMvKT", "sHDfA32w1RYOD3HMFDMkWGxW2yjuY1ZH", "JEcuqbBofZsfD30FS8fTTaggCipMDK", "8NUawD4TiWbh8YzDjR1LHPIBKq0RidcG", "8EIjrQLLrDPWSel1MFlzfXR6TVhPBcGW"};
    public C7980FL A00;
    public Scroller A01;
    public final AbstractC73694t A02 = new C9285ae(this);

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A03 = new byte[]{-120, -75, 103, -80, -75, -70, -69, -88, -75, -86, -84, 103, -74, -83, 103, -106, -75, -115, -77, -80, -75, -82, -109, -80, -70, -69, -84, -75, -84, -71, 103, -88, -77, -71, -84, -88, -85, -64, 103, -70, -84, -69, 117};
    }

    public abstract int A0C(AbstractC73644o abstractC73644o, int i3, int i4);

    public abstract View A0D(AbstractC73644o abstractC73644o);

    @Deprecated
    public abstract C9298as A0E(AbstractC73644o abstractC73644o);

    public abstract int[] A0H(AbstractC73644o abstractC73644o, View view);

    static {
        A09();
    }

    private final C9298as A05(AbstractC73644o abstractC73644o) {
        return A0E(abstractC73644o);
    }

    private void A07() {
        this.A00.A1g(this.A02);
        this.A00.setOnFlingListener(null);
    }

    private void A08() throws IllegalStateException {
        if (this.A00.getOnFlingListener() == null) {
            this.A00.A1f(this.A02);
            this.A00.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException(A06(0, 43, 56));
    }

    private boolean A0A(AbstractC73644o abstractC73644o, int i3, int i4) {
        C9298as c9298asA05;
        int iA0C;
        if (!(abstractC73644o instanceof InterfaceC737650) || (c9298asA05 = A05(abstractC73644o)) == null || (iA0C = A0C(abstractC73644o, i3, i4)) == -1) {
            return false;
        }
        c9298asA05.A0A(iA0C);
        abstractC73644o.A1L(c9298asA05);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC73674r
    public final boolean A0B(int i3, int i4) {
        AbstractC73644o layoutManager = this.A00.getLayoutManager();
        if (layoutManager == null || this.A00.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.A00.getMinFlingVelocity();
        return (Math.abs(i4) > minFlingVelocity || Math.abs(i3) > minFlingVelocity) && A0A(layoutManager, i3, i4);
    }

    public final void A0F() {
        AbstractC73644o layoutManager;
        View viewA0D;
        if (this.A00 == null || (layoutManager = this.A00.getLayoutManager()) == null || (viewA0D = A0D(layoutManager)) == null) {
            return;
        }
        int[] iArrA0H = A0H(layoutManager, viewA0D);
        if (iArrA0H[0] != 0 || iArrA0H[1] != 0) {
            this.A00.A1c(iArrA0H[0], iArrA0H[1]);
        }
    }

    public final void A0G(C7980FL c7980fl) throws IllegalStateException {
        if (this.A00 == c7980fl) {
            return;
        }
        C7980FL c7980fl2 = this.A00;
        if (A04[3].charAt(14) == 'w') {
            throw new RuntimeException();
        }
        A04[4] = "xzKGxret4GzWIxaR6oK37PWpSNYAUaFQ";
        if (c7980fl2 != null) {
            A07();
        }
        this.A00 = c7980fl;
        if (this.A00 != null) {
            A08();
            this.A01 = new Scroller(this.A00.getContext(), new DecelerateInterpolator());
            A0F();
        }
    }
}
