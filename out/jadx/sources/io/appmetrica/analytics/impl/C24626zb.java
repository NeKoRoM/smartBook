package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zb */
/* JADX INFO: loaded from: classes4.dex */
public final class C24626zb {

    /* JADX INFO: renamed from: a */
    public final C23863W2 f166060a;

    /* JADX INFO: renamed from: b */
    public final C24147h2 f166061b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f166062c;

    public C24626zb(C23863W2 c23863w2, C24147h2 c24147h2) {
        ArrayList arrayList = new ArrayList();
        this.f166062c = arrayList;
        this.f166060a = c23863w2;
        arrayList.add(c23863w2);
        this.f166061b = c24147h2;
        arrayList.add(c24147h2);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145990a() {
        Iterator it = this.f166062c.iterator();
        while (it.hasNext()) {
            ((InterfaceC24530vj) it.next()).onCreate();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145991a(C24209ja c24209ja) {
        this.f166062c.add(c24209ja);
    }
}
