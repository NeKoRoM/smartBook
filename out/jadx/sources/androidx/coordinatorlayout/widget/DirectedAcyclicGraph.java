package androidx.coordinatorlayout.widget;

import androidx.annotation.RestrictTo;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public final class DirectedAcyclicGraph<T> {

    /* JADX INFO: renamed from: a */
    private final Pools.Pool f34944a = new Pools.SimplePool(10);

    /* JADX INFO: renamed from: b */
    private final SimpleArrayMap f34945b = new SimpleArrayMap();

    /* JADX INFO: renamed from: c */
    private final ArrayList f34946c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final HashSet f34947d = new HashSet();

    /* JADX INFO: renamed from: e */
    private void m26320e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f34945b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                m26320e(arrayList2.get(i3), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: f */
    private ArrayList m26321f() {
        ArrayList arrayList = (ArrayList) this.f34944a.mo27660a();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* JADX INFO: renamed from: k */
    private void m26322k(ArrayList arrayList) {
        arrayList.clear();
        this.f34944a.mo27661b(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m26323a(Object obj, Object obj2) {
        if (!this.f34945b.containsKey(obj) || !this.f34945b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListM26321f = (ArrayList) this.f34945b.get(obj);
        if (arrayListM26321f == null) {
            arrayListM26321f = m26321f();
            this.f34945b.put(obj, arrayListM26321f);
        }
        arrayListM26321f.add(obj2);
    }

    /* JADX INFO: renamed from: b */
    public void m26324b(Object obj) {
        if (this.f34945b.containsKey(obj)) {
            return;
        }
        this.f34945b.put(obj, null);
    }

    /* JADX INFO: renamed from: c */
    public void m26325c() {
        int size = this.f34945b.getSize();
        for (int i3 = 0; i3 < size; i3++) {
            ArrayList arrayList = (ArrayList) this.f34945b.m2633k(i3);
            if (arrayList != null) {
                m26322k(arrayList);
            }
        }
        this.f34945b.clear();
    }

    /* JADX INFO: renamed from: d */
    public boolean m26326d(Object obj) {
        return this.f34945b.containsKey(obj);
    }

    /* JADX INFO: renamed from: g */
    public List m26327g(Object obj) {
        return (List) this.f34945b.get(obj);
    }

    /* JADX INFO: renamed from: h */
    public List m26328h(Object obj) {
        int size = this.f34945b.getSize();
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < size; i3++) {
            ArrayList arrayList2 = (ArrayList) this.f34945b.m2633k(i3);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f34945b.m2629g(i3));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public ArrayList m26329i() {
        this.f34946c.clear();
        this.f34947d.clear();
        int size = this.f34945b.getSize();
        for (int i3 = 0; i3 < size; i3++) {
            m26320e(this.f34945b.m2629g(i3), this.f34946c, this.f34947d);
        }
        return this.f34946c;
    }

    /* JADX INFO: renamed from: j */
    public boolean m26330j(Object obj) {
        int size = this.f34945b.getSize();
        for (int i3 = 0; i3 < size; i3++) {
            ArrayList arrayList = (ArrayList) this.f34945b.m2633k(i3);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }
}
