package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.43 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC731843 {
    public static final C731742 A00;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            A00 = new C9302aw();
        } else {
            A00 = new C731742();
        }
    }

    public static void A00(EdgeEffect edgeEffect, float f3, float f4) {
        A00.A00(edgeEffect, f3, f4);
    }
}
