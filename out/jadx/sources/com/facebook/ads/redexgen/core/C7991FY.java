package com.facebook.ads.redexgen.core;

import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.FY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C7991FY extends C9307b1 {
    @Override // com.facebook.ads.redexgen.core.C73003l
    public final int A00(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getContentChangeTypes();
    }

    @Override // com.facebook.ads.redexgen.core.C73003l
    public final void A01(AccessibilityEvent accessibilityEvent, int i3) {
        accessibilityEvent.setContentChangeTypes(i3);
    }
}
