package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ag */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9287ag extends AbstractC726137 {
    public final AbstractC726137 A00 = new C9288ah(this);
    public final C7980FL A01;

    public C9287ag(C7980FL c7980fl) {
        this.A01 = c7980fl;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC726137
    public final void A07(View view, AccessibilityEvent accessibilityEvent) {
        super.A07(view, accessibilityEvent);
        accessibilityEvent.setClassName(C7980FL.class.getName());
        if ((view instanceof C7980FL) && !A0B()) {
            C7980FL c7980fl = (C7980FL) view;
            if (c7980fl.getLayoutManager() != null) {
                c7980fl.getLayoutManager().A1t(accessibilityEvent);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC726137
    public final void A08(View view, C73073s c73073s) {
        super.A08(view, c73073s);
        c73073s.A0O(C7980FL.class.getName());
        if (!A0B() && this.A01.getLayoutManager() != null) {
            this.A01.getLayoutManager().A1F(c73073s);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC726137
    public final boolean A09(View view, int i3, Bundle bundle) {
        if (super.A09(view, i3, bundle)) {
            return true;
        }
        if (!A0B() && this.A01.getLayoutManager() != null) {
            return this.A01.getLayoutManager().A1V(i3, bundle);
        }
        return false;
    }

    public final AbstractC726137 A0A() {
        return this.A00;
    }

    public final boolean A0B() {
        return this.A01.A1p();
    }
}
