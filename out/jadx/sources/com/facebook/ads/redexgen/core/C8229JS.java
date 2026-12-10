package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.JS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8229JS implements InterfaceC9474dv {
    public final List<InterfaceC8777SN> A00 = new ArrayList();

    @Override // com.facebook.ads.redexgen.core.InterfaceC9474dv
    public final InterfaceC8777SN A6C(int i3) {
        this.A00.get(i3);
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC8777SN> iterator() {
        return this.A00.iterator();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9474dv
    public final int size() {
        return this.A00.size();
    }
}
