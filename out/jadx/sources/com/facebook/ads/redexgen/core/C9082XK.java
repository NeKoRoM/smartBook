package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9082XK implements InterfaceC8012Ft {
    public final long[] A00;
    public final C8011Fs[] A01;

    public C9082XK(C8011Fs[] c8011FsArr, long[] jArr) {
        this.A01 = c8011FsArr;
        this.A00 = jArr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final List<C8011Fs> A6x(long j3) {
        int iA0B = AbstractC8161IK.A0B(this.A00, j3, true, false);
        if (iA0B == -1 || this.A01[iA0B] == null) {
            return Collections.emptyList();
        }
        return Collections.singletonList(this.A01[iA0B]);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final long A7O(int i3) {
        boolean z2 = true;
        AbstractC8120Hf.A03(i3 >= 0);
        if (i3 >= this.A00.length) {
            z2 = false;
        }
        AbstractC8120Hf.A03(z2);
        return this.A00[i3];
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7P() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8012Ft
    public final int A7r(long j3) {
        int iA0A = AbstractC8161IK.A0A(this.A00, j3, false, false);
        int index = this.A00.length;
        if (iA0A < index) {
            return iA0A;
        }
        return -1;
    }
}
