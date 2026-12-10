package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Cc */
/* JADX INFO: loaded from: classes13.dex */
public final class C23392Cc {

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f163052a = new LinkedHashSet();

    /* JADX INFO: renamed from: a */
    public final synchronized Set m144019a() {
        ArrayList arrayList;
        try {
            LinkedHashSet linkedHashSet = this.f163052a;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(linkedHashSet, 10));
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                arrayList2.add(((InterfaceC23367Bc) it.next()).mo143982a());
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return CollectionsKt.m151147t1(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144020a(InterfaceC23367Bc... interfaceC23367BcArr) {
        CollectionsKt.m151062G(this.f163052a, interfaceC23367BcArr);
    }
}
