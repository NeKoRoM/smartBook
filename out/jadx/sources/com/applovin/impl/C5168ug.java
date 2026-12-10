package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.ug */
/* JADX INFO: loaded from: classes11.dex */
public class C5168ug implements Set, RandomAccess {

    /* JADX INFO: renamed from: a */
    private final ArrayList f59630a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final HashSet f59631b = new HashSet();

    /* JADX INFO: renamed from: a */
    public Comparable m52995a() {
        return (Comparable) this.f59630a.get(size() - 1);
    }

    /* JADX INFO: renamed from: a */
    public Comparable m52996a(int i3) {
        return (Comparable) this.f59630a.get(i3);
    }

    /* JADX INFO: renamed from: a */
    public void m52997a(int i3, Comparable comparable) {
        this.f59631b.remove((Comparable) this.f59630a.get(i3));
        this.f59630a.set(i3, comparable);
        this.f59631b.add(comparable);
    }

    @Override // java.util.Set, java.util.Collection
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(Comparable comparable) {
        if (contains(comparable)) {
            return false;
        }
        if (isEmpty() || comparable.compareTo(m52995a()) > 0) {
            this.f59630a.add(comparable);
        } else {
            this.f59630a.add(m52999b(comparable), comparable);
        }
        return this.f59631b.add(comparable);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z2 = false;
            while (it.hasNext()) {
                if (add((Comparable) it.next()) || z2) {
                    z2 = true;
                }
            }
            return z2;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m52999b(Comparable comparable) {
        int iBinarySearch = Collections.binarySearch(this.f59630a, comparable);
        if (iBinarySearch < 0) {
            return ~iBinarySearch;
        }
        Comparable comparableM52996a = m52996a(iBinarySearch);
        while (iBinarySearch >= 0 && comparableM52996a == m52996a(iBinarySearch)) {
            iBinarySearch--;
        }
        return iBinarySearch + 1;
    }

    /* JADX INFO: renamed from: b */
    public Comparable m53000b(int i3) {
        Comparable comparable = (Comparable) this.f59630a.remove(i3);
        this.f59631b.remove(comparable);
        return comparable;
    }

    /* JADX INFO: renamed from: c */
    public int m53001c(Comparable comparable) {
        int iBinarySearch = Collections.binarySearch(this.f59630a, comparable);
        if (iBinarySearch < 0) {
            return ~iBinarySearch;
        }
        Comparable comparableM52996a = m52996a(iBinarySearch);
        while (iBinarySearch < size() && comparableM52996a == m52996a(iBinarySearch)) {
            iBinarySearch++;
        }
        return iBinarySearch;
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f59630a.clear();
        this.f59631b.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f59631b.contains(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f59631b.containsAll(collection);
    }

    /* JADX INFO: renamed from: d */
    public int m53002d(Comparable comparable) {
        if (comparable == null || !contains(comparable)) {
            return -1;
        }
        return m52999b(comparable);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f59630a.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f59630a.iterator();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        int iM53002d = m53002d((Comparable) obj);
        if (iM53002d == -1) {
            return false;
        }
        this.f59630a.remove(iM53002d);
        return this.f59631b.remove(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        while (true) {
            boolean z2 = false;
            for (Object obj : collection) {
                if (z2 || remove(obj)) {
                    z2 = true;
                }
            }
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        boolean z2 = false;
        for (int size = size() - 1; size >= 0; size--) {
            Comparable comparable = (Comparable) this.f59630a.get(size);
            if (!collection.contains(comparable)) {
                this.f59630a.remove(size);
                this.f59631b.remove(comparable);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.f59630a.size();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return this.f59630a.toArray();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return this.f59630a.toArray(objArr);
    }
}
