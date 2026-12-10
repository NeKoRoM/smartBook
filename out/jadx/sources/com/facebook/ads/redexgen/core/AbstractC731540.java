package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.40 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC731540 {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.3y] */
    public static C73133y A00(final InterfaceC73143z interfaceC73143z) {
        return new AccessibilityNodeProvider() { // from class: com.facebook.ads.redexgen.X.3y
            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
                return (AccessibilityNodeInfo) interfaceC73143z.A4s(i3);
            }

            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i3) {
                return interfaceC73143z.A63(str, i3);
            }

            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final AccessibilityNodeInfo findFocus(int i3) {
                return (AccessibilityNodeInfo) interfaceC73143z.A64(i3);
            }

            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final boolean performAction(int i3, int i4, Bundle bundle) {
                return interfaceC73143z.AEQ(i3, i4, bundle);
            }
        };
    }
}
