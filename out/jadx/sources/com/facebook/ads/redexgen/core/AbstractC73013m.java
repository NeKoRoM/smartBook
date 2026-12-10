package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3m */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC73013m {
    public static final C73003l A00;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            A00 = new C7991FY();
        } else if (Build.VERSION.SDK_INT >= 16) {
            A00 = new C9307b1();
        } else {
            A00 = new C73003l();
        }
    }

    public static int A00(AccessibilityEvent accessibilityEvent) {
        return A00.A00(accessibilityEvent);
    }

    public static void A01(AccessibilityEvent accessibilityEvent, int i3) {
        A00.A01(accessibilityEvent, i3);
    }
}
