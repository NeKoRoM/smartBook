package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KP */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8285KP {
    public static void A00(AbstractRunnableC8281KL abstractRunnableC8281KL) {
        new Handler(Looper.getMainLooper()).post(abstractRunnableC8281KL);
    }
}
