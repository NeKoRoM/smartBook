package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3x */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC73123x {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.3v] */
    public static C73103v A00(final InterfaceC73113w interfaceC73113w) {
        return new AccessibilityNodeProvider() { // from class: com.facebook.ads.redexgen.X.3v
            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
                return (AccessibilityNodeInfo) interfaceC73113w.A4s(i3);
            }

            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i3) {
                return interfaceC73113w.A63(str, i3);
            }

            @Override // android.view.accessibility.AccessibilityNodeProvider
            public final boolean performAction(int i3, int i4, Bundle bundle) {
                return interfaceC73113w.AEQ(i3, i4, bundle);
            }
        };
    }
}
