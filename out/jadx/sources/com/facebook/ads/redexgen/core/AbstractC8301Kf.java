package com.facebook.ads.redexgen.core;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8301Kf {
    public static final AtomicReference<InterfaceC8300Ke> A00 = new AtomicReference<>(null);

    public static InterfaceC8300Ke A00() {
        InterfaceC8300Ke errorLogger = A00.get();
        if (errorLogger == null) {
            return new C8992Vs();
        }
        return errorLogger;
    }

    public static void A01(InterfaceC8300Ke interfaceC8300Ke) {
        A00.set(interfaceC8300Ke);
    }
}
