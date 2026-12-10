package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0u */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C71250u {
    public static InterfaceC71200p A00;

    public final InterfaceC71200p A00(C9237Zs c9237Zs, AdPlacementType adPlacementType) {
        if (A00 != null) {
            return A00;
        }
        switch (C71240t.A00[adPlacementType.ordinal()]) {
            case 1:
                return new C8040GL();
            case 2:
                if (C8187Im.A1H(c9237Zs)) {
                    return new C8039GK();
                }
                return new C8040GL();
            case 3:
                return new C9401cZ();
            case 4:
                return new C9396cU(c9237Zs);
            case 5:
                return new C8038GJ(c9237Zs);
            case 6:
                return new C8009Fq();
            default:
                return null;
        }
    }
}
