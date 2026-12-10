package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9078XG implements InterfaceC8012Ft {
    public final List<C8011Fs> A00;

    public C9078XG(List<C8011Fs> list) {
        this.A00 = Collections.unmodifiableList(list);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final List<C8011Fs> A6x(long j3) {
        return j3 >= 0 ? this.A00 : Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final long A7O(int i3) {
        AbstractC8120Hf.A03(i3 == 0);
        return 0L;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7P() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7r(long j3) {
        return j3 < 0 ? 0 : -1;
    }
}
