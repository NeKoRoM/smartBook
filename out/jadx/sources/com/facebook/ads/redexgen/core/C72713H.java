package com.facebook.ads.redexgen.core;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3H */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C72713H extends C74866n {
    @Override // com.facebook.ads.redexgen.core.C73033o
    public Object A00(int i3, int i4, int i5, int i6, boolean z2, boolean z3) {
        return AccessibilityNodeInfo.CollectionItemInfo.obtain(i3, i4, i5, i6, z2);
    }

    @Override // com.facebook.ads.redexgen.core.C73033o
    public Object A01(int i3, int i4, boolean z2, int i5) {
        return AccessibilityNodeInfo.CollectionInfo.obtain(i3, i4, z2);
    }

    @Override // com.facebook.ads.redexgen.core.C73033o
    public final void A03(AccessibilityNodeInfo accessibilityNodeInfo, Object obj) {
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) obj);
    }

    @Override // com.facebook.ads.redexgen.core.C73033o
    public final void A04(AccessibilityNodeInfo accessibilityNodeInfo, Object obj) {
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) obj);
    }
}
