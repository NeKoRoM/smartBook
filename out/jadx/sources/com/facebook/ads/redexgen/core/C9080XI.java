package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9080XI implements InterfaceC8012Ft {
    public final C8035GG A00;
    public final Map<String, C8041GM> A01;
    public final Map<String, C8036GH> A02;
    public final long[] A03;

    public C9080XI(C8035GG c8035gg, Map<String, C8041GM> map, Map<String, C8036GH> map2) {
        Map<String, C8041GM> mapEmptyMap;
        this.A00 = c8035gg;
        this.A02 = map2;
        if (map != null) {
            mapEmptyMap = Collections.unmodifiableMap(map);
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        this.A01 = mapEmptyMap;
        this.A03 = c8035gg.A0F();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final List<C8011Fs> A6x(long j3) {
        return this.A00.A0D(j3, this.A01, this.A02);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final long A7O(int i3) {
        return this.A03[i3];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7P() {
        return this.A03.length;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7r(long j3) {
        int iA0A = AbstractC8161IK.A0A(this.A03, j3, false, false);
        int index = this.A03.length;
        if (iA0A < index) {
            return iA0A;
        }
        return -1;
    }
}
