package com.facebook.ads.redexgen.core;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8q */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C75998q {
    public static C75998q A00 = new C75998q();

    public static C75998q A00() {
        return A00;
    }

    public final C9206ZN A01(C75317j c75317j, boolean z2) {
        return new C9206ZN(c75317j, z2, new C74686V());
    }

    public final Map<String, String> A02(C75317j c75317j) {
        try {
            return A01(c75317j, false).A05();
        } catch (Throwable th) {
            c75317j.A07().A3y(th);
            return C75918i.A01(c75317j);
        }
    }
}
