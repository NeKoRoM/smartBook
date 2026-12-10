package com.facebook.ads.redexgen.core;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.JB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8212JB implements InterfaceC9462dj {
    public final /* synthetic */ C8193Is A00;

    public C8212JB(C8193Is c8193Is) {
        this.A00 = c8193Is;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9462dj
    public final void ADV() {
        ArrayList arrayList;
        synchronized (this.A00.A06) {
            arrayList = new ArrayList(this.A00.A06.size());
            for (Runnable runnable : this.A00.A06.values()) {
                if (runnable != null) {
                    arrayList.add(runnable);
                }
            }
            this.A00.A06.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        if (this.A00.A00 != null) {
            this.A00.A00.ADV();
        }
    }
}
