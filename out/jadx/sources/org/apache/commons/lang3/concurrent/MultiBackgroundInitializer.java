package org.apache.commons.lang3.concurrent;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes8.dex */
public class MultiBackgroundInitializer extends BackgroundInitializer<MultiBackgroundInitializerResults> {

    /* JADX INFO: renamed from: d */
    private final Map f185630d;

    /* JADX INFO: loaded from: classes13.dex */
    public static class MultiBackgroundInitializerResults {

        /* JADX INFO: renamed from: a */
        private final Map f185631a;

        /* JADX INFO: renamed from: b */
        private final Map f185632b;

        /* JADX INFO: renamed from: c */
        private final Map f185633c;

        private MultiBackgroundInitializerResults(Map map, Map map2, Map map3) {
            this.f185631a = map;
            this.f185632b = map2;
            this.f185633c = map3;
        }
    }

    @Override // org.apache.commons.lang3.concurrent.BackgroundInitializer
    /* JADX INFO: renamed from: g */
    protected int mo163297g() {
        Iterator it = this.f185630d.values().iterator();
        int iMo163297g = 1;
        while (it.hasNext()) {
            iMo163297g += ((BackgroundInitializer) it.next()).mo163297g();
        }
        return iMo163297g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.commons.lang3.concurrent.BackgroundInitializer
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public MultiBackgroundInitializerResults mo163298h() {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.f185630d);
        }
        ExecutorService executorServiceM163294d = m163294d();
        for (BackgroundInitializer backgroundInitializer : map.values()) {
            if (backgroundInitializer.m163295e() == null) {
                backgroundInitializer.m163300j(executorServiceM163294d);
            }
            backgroundInitializer.m163301k();
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            try {
                map2.put(entry.getKey(), ((BackgroundInitializer) entry.getValue()).m163293c());
            } catch (ConcurrentException e3) {
                map3.put(entry.getKey(), e3);
            }
        }
        return new MultiBackgroundInitializerResults(map, map2, map3);
    }
}
