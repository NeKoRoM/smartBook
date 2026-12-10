package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9079XH implements InterfaceC8012Ft {
    public static final C9079XH A01 = new C9079XH();
    public final List<C8011Fs> A00;

    public C9079XH() {
        this.A00 = Collections.emptyList();
    }

    public C9079XH(C8011Fs c8011Fs) {
        this.A00 = Collections.singletonList(c8011Fs);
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
