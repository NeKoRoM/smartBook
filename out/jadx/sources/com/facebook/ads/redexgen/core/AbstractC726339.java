package com.facebook.ads.redexgen.core;

import android.view.MotionEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.39 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC726339 {
    public static boolean A00(MotionEvent motionEvent, int i3) {
        return (motionEvent.getSource() & i3) == i3;
    }
}
