package com.facebook.ads.redexgen.core;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.DF */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7869DF {
    public final int A00;
    public final String A01;
    public final List<C7868DE> A02;
    public final byte[] A03;

    public C7869DF(int i3, String str, List<C7868DE> list, byte[] bArr) {
        List<C7868DE> listUnmodifiableList;
        this.A00 = i3;
        this.A01 = str;
        if (list == null) {
            listUnmodifiableList = Collections.emptyList();
        } else {
            listUnmodifiableList = Collections.unmodifiableList(list);
        }
        this.A02 = listUnmodifiableList;
        this.A03 = bArr;
    }
}
