package com.bytedance.sdk.openadsdk.core.settings;

import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class YoT {
    private static final AtomicInteger YFl = new AtomicInteger(1);

    protected static void YFl(int i3) {
        boolean z2 = true;
        if (i3 == 1 || i3 == 2) {
            try {
                AtomicInteger atomicInteger = YFl;
                if (atomicInteger.get() != i3) {
                    try {
                        atomicInteger.set(i3);
                    } catch (Throwable th) {
                        th = th;
                        com.bytedance.sdk.component.utils.YoT.YFl("SdkSwitch", th.getMessage());
                    }
                } else {
                    z2 = false;
                }
            } catch (Throwable th2) {
                th = th2;
                z2 = false;
            }
            if (z2) {
                Log.e("SdkSwitch", "switch status changed: " + YFl());
                if (YFl()) {
                    com.bytedance.sdk.openadsdk.AlY.YFl.AlY.m57860Sg();
                } else {
                    com.bytedance.sdk.openadsdk.AlY.YFl.AlY.m57861tN();
                }
            }
        }
    }

    public static boolean YFl() {
        return YFl.get() == 1;
    }
}
