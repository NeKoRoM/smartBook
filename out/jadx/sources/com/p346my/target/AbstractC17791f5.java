package com.p346my.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.f5 */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC17791f5 {

    /* JADX INFO: renamed from: a */
    public final Map f128096a = new HashMap();

    /* JADX INFO: renamed from: com.my.target.f5$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo116764a();

        /* JADX INFO: renamed from: a */
        void mo116765a(Object obj);
    }

    /* JADX INFO: renamed from: a */
    public void m116762a(String str, Object obj) {
        synchronized (this.f128096a) {
            try {
                List list = (List) this.f128096a.get(str);
                if (list == null) {
                    return;
                }
                if (obj == null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).mo116764a();
                    }
                } else {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((a) it2.next()).mo116765a(obj);
                    }
                }
                this.f128096a.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m116763a(String str, a aVar) {
        boolean z2;
        synchronized (this.f128096a) {
            try {
                if (this.f128096a.containsKey(str)) {
                    List list = (List) this.f128096a.get(str);
                    if (list != null) {
                        list.add(aVar);
                    }
                    z2 = true;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aVar);
                    this.f128096a.put(str, arrayList);
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }
}
