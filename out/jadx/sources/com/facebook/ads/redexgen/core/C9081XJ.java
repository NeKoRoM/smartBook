package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XJ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9081XJ implements InterfaceC8012Ft {
    public static String[] A02 = {"pMqUa9o7Pi66iIAdHCcRgosi01w9m70J", "Q2G372PcR6NMCVFvdcIWGsw1VZvsvBxL", "takPUQkqcpNUfrjqvXAHCClvvzFp9sVl", "sc2LAmWPEOLKwCn1cUGTm9GqpAxLjn6x", "0iuUPmPOuolgxX336Fp1RztEIaFVtl7B", "UIHaiW6PpH4n5K9ho2tO2KaA8p8iJpTT", "BRUnQfYxuNAflpssI75kRVaGcWKGRvnk", "WnVwCRA7kxyxt0uxdSw7o9PQn1BHlAo9"};
    public final long[] A00;
    public final C8011Fs[] A01;

    public C9081XJ(C8011Fs[] c8011FsArr, long[] jArr) {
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
        int length = this.A00.length;
        String[] strArr = A02;
        if (strArr[7].charAt(8) == strArr[1].charAt(8)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[7] = "pxSCprQoaQPuhJK6PZvvssuH3BzR25Ek";
        strArr2[1] = "rqpdBLPbnhQEqPyMFAPmP5MUlG4FhBak";
        if (i3 >= length) {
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
