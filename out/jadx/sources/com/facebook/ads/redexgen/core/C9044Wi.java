package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wi */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9044Wi implements InterfaceC8123Hi {
    @Override // com.facebook.ads.redexgen.core.InterfaceC8123Hi
    public final C9043Wh A4y(Looper looper, Handler.Callback callback) {
        return new C9043Wh(new Handler(looper, callback));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8123Hi
    public final long A5p() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8123Hi
    public final long AHK() {
        return SystemClock.uptimeMillis();
    }
}
