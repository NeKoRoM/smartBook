package com.facebook.ads.redexgen.core;

import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ID */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8154ID implements Comparator<C8155IE> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(C8155IE c8155ie, C8155IE c8155ie2) {
        if (c8155ie.A00 < c8155ie2.A00) {
            return -1;
        }
        return c8155ie2.A00 < c8155ie.A00 ? 1 : 0;
    }
}
