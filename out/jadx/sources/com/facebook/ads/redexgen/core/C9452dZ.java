package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9452dZ {
    public final InterfaceC9456dd A00;
    public final String A01;
    public final Collection<C9467do> A02;
    public final Collection<C9467do> A03;
    public final List<Rect> A04;

    public C9452dZ(String str, InterfaceC9456dd interfaceC9456dd, List<Rect> rects, Collection<C9467do> collection, Collection<C9467do> collection2) {
        this.A01 = str;
        this.A00 = interfaceC9456dd;
        this.A04 = new ArrayList(rects);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
