package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.ye */
/* JADX INFO: loaded from: classes7.dex */
public class C5314ye {

    /* JADX INFO: renamed from: a */
    private final List f60656a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: com.applovin.impl.ye$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo46677a(AbstractC4360fe abstractC4360fe);
    }

    /* JADX INFO: renamed from: a */
    public void m54152a(AbstractC4360fe abstractC4360fe) {
        Iterator it = new ArrayList(this.f60656a).iterator();
        while (it.hasNext()) {
            ((a) it.next()).mo46677a(abstractC4360fe);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m54153a(a aVar) {
        this.f60656a.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m54154b(a aVar) {
        this.f60656a.remove(aVar);
    }
}
