package com.facebook.ads.redexgen.core;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CY */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7826CY implements InterfaceC9049Wn, Comparator<C8108HT> {
    public long A00;
    public final long A01;
    public final TreeSet<C8108HT> A02 = new TreeSet<>(this);

    public C7826CY(long j3) {
        this.A01 = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C8108HT c8108ht, C8108HT c8108ht2) {
        if (c8108ht.A00 - c8108ht2.A00 == 0) {
            return c8108ht.compareTo(c8108ht2);
        }
        return c8108ht.A00 < c8108ht2.A00 ? -1 : 1;
    }

    private void A01(InterfaceC8104HP interfaceC8104HP, long j3) {
        while (this.A00 + j3 > this.A01 && !this.A02.isEmpty()) {
            try {
                interfaceC8104HP.AFc(this.A02.first());
            } catch (C8102HN unused) {
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8103HO
    public final void ADe(InterfaceC8104HP interfaceC8104HP, C8108HT c8108ht) {
        this.A02.add(c8108ht);
        this.A00 += c8108ht.A01;
        A01(interfaceC8104HP, 0L);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8103HO
    public final void ADf(InterfaceC8104HP interfaceC8104HP, C8108HT c8108ht) {
        this.A02.remove(c8108ht);
        this.A00 -= c8108ht.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8103HO
    public final void ADg(InterfaceC8104HP interfaceC8104HP, C8108HT c8108ht, C8108HT c8108ht2) {
        ADf(interfaceC8104HP, c8108ht);
        ADe(interfaceC8104HP, c8108ht2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9049Wn
    public final void ADh(InterfaceC8104HP interfaceC8104HP, String str, long j3, long j4) {
        A01(interfaceC8104HP, j4);
    }
}
