package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bl */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7777Bl extends C8846TV {
    public static String[] A00 = {"f1NrkMLFHAOxAk1WYXb4ZQBI9BQGMxNf", "ieQbYkP9qXWhodiL", "FasCpRA2RHhykdlBGUblwYUAQMGKU0mS", "sjzKgK2sh59qhJK5Sm5NCXrbKyy", "73hXtYSYooo4yypUFlMlXcqu25ITYI9G", "jFG3gQjXUuH0GALbmhZbm14pHMTfeDNL", "AB4YZhA3BNaHUCHwFjy4bae76Yz8EFa9", "dMMrkYyDXzmdfTW8HhUzXkOm8W"};

    public C7777Bl(C73063r c73063r, int i3, List<C8650QK> list, C8738Rk c8738Rk, Bundle bundle) {
        super(c73063r, i3, list, c8738Rk, bundle);
        c73063r.A1f(this);
        this.A03 = new C8936Ux(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A00() {
        int iA23 = this.A0C.A23();
        if (this.A05 == null || iA23 == -1) {
            return;
        }
        int curPos = this.A05.size();
        if (iA23 < curPos - 1) {
            int i3 = iA23 + 1;
            if (A00[2].charAt(8) != 'R') {
                throw new RuntimeException();
            }
            A00[2] = "QoZYEwWSRtnMYn7R6MgH1oBp1kGEXSrp";
            A0U(i3);
        }
    }

    private void A01(int i3) {
        int visibleItem = this.A0C.A24();
        int lastVisibleItem = this.A0C.A25();
        int firstVisibleItem = this.A0C.A23();
        if (firstVisibleItem != visibleItem) {
            A0S(visibleItem);
        }
        if (firstVisibleItem != lastVisibleItem) {
            A0S(lastVisibleItem);
        }
        A0T(firstVisibleItem);
        A0V(visibleItem, lastVisibleItem, i3);
    }

    @Override // com.facebook.ads.redexgen.core.C8846TV, com.facebook.ads.redexgen.core.AbstractC73694t
    public final void A0L(C7980FL c7980fl, int i3) {
    }

    @Override // com.facebook.ads.redexgen.core.C8846TV, com.facebook.ads.redexgen.core.AbstractC73694t
    public final void A0M(C7980FL c7980fl, int i3, int i4) {
        if (this.A0C.A23() != -1) {
            AbstractC8901UO curCard = (AbstractC8901UO) this.A0C.A1m(this.A0C.A23());
            if (curCard != null && curCard.A18() && !curCard.A17()) {
                curCard.A15();
            }
            A01(i3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.C8846TV
    public final void A0X(View view, boolean z2) {
        view.setAlpha(z2 ? 1.0f : 0.8f);
    }

    @Override // com.facebook.ads.redexgen.core.C8846TV
    public final void A0Z(AbstractC8901UO abstractC8901UO, boolean z2) {
        A0X(abstractC8901UO, z2);
        if (!z2 && abstractC8901UO.A17()) {
            abstractC8901UO.A14();
        }
    }

    @Override // com.facebook.ads.redexgen.core.C8846TV
    public final boolean A0a(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return ((float) rect.width()) / ((float) view.getWidth()) >= 0.75f;
    }

    public final C8738Rk A0b() {
        return this.A04;
    }

    public final void A0c(C8738Rk c8738Rk) {
        this.A04 = c8738Rk;
    }

    public final void A0d(List<C8650QK> list) {
        this.A05 = list;
    }
}
