package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9h */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C76529h extends Exception {
    public final int A00;
    public final int A01;

    public C76529h(int i3, String str, Throwable th, int i4) {
        super(str, th);
        this.A01 = i3;
        this.A00 = i4;
    }

    public static C76529h A00(IOException iOException) {
        return new C76529h(0, null, iOException, -1);
    }

    public static C76529h A01(Exception exc, int i3) {
        return new C76529h(1, null, exc, i3);
    }

    public static C76529h A02(RuntimeException runtimeException) {
        return new C76529h(2, null, runtimeException, -1);
    }
}
