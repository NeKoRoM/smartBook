package com.bytedance.adsdk.p085Sg;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.EH */
/* JADX INFO: loaded from: classes14.dex */
abstract class AbstractC5677EH<K, V> {

    /* JADX INFO: renamed from: Sg */
    AbstractC5677EH<K, V>.Sg f62978Sg;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.EH$Sg */
    /* JADX INFO: loaded from: classes6.dex */
    final class Sg implements Set<K> {
        Sg() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            AbstractC5677EH.this.mo56163tN();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractC5677EH.this.YFl(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return AbstractC5677EH.YFl(AbstractC5677EH.this.mo56161Sg(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return AbstractC5677EH.YFl(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iYFl = AbstractC5677EH.this.YFl() - 1; iYFl >= 0; iYFl--) {
                Object objYFl = AbstractC5677EH.this.YFl(iYFl, 0);
                iHashCode += objYFl == null ? 0 : objYFl.hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return AbstractC5677EH.this.YFl() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new YFl(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iYFl = AbstractC5677EH.this.YFl(obj);
            if (iYFl < 0) {
                return false;
            }
            AbstractC5677EH.this.YFl(iYFl);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return AbstractC5677EH.m56159Sg(AbstractC5677EH.this.mo56161Sg(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return AbstractC5677EH.m56160tN(AbstractC5677EH.this.mo56161Sg(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return AbstractC5677EH.this.YFl();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return AbstractC5677EH.this.m56162Sg(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) AbstractC5677EH.this.YFl(tArr, 0);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.EH$YFl */
    /* JADX INFO: loaded from: classes4.dex */
    final class YFl<T> implements Iterator<T> {
        boolean AlY = false;

        /* JADX INFO: renamed from: Sg */
        int f62979Sg;
        final int YFl;

        /* JADX INFO: renamed from: tN */
        int f62980tN;

        YFl(int i3) {
            this.YFl = i3;
            this.f62979Sg = AbstractC5677EH.this.YFl();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f62980tN < this.f62979Sg;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t2 = (T) AbstractC5677EH.this.YFl(this.f62980tN, this.YFl);
            this.f62980tN++;
            this.AlY = true;
            return t2;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.AlY) {
                throw new IllegalStateException();
            }
            int i3 = this.f62980tN - 1;
            this.f62980tN = i3;
            this.f62979Sg--;
            this.AlY = false;
            AbstractC5677EH.this.YFl(i3);
        }
    }

    AbstractC5677EH() {
    }

    /* JADX INFO: renamed from: Sg */
    public static <K, V> boolean m56159Sg(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    public static <K, V> boolean YFl(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean YFl(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    public static <K, V> boolean m56160tN(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public Set<K> AlY() {
        if (this.f62978Sg == null) {
            this.f62978Sg = new Sg();
        }
        return this.f62978Sg;
    }

    /* JADX INFO: renamed from: Sg */
    protected abstract Map<K, V> mo56161Sg();

    /* JADX INFO: renamed from: Sg */
    public Object[] m56162Sg(int i3) {
        int iYFl = YFl();
        Object[] objArr = new Object[iYFl];
        for (int i4 = 0; i4 < iYFl; i4++) {
            objArr[i4] = YFl(i4, i3);
        }
        return objArr;
    }

    protected abstract int YFl();

    protected abstract int YFl(Object obj);

    protected abstract Object YFl(int i3, int i4);

    protected abstract void YFl(int i3);

    public <T> T[] YFl(T[] tArr, int i3) {
        int iYFl = YFl();
        if (tArr.length < iYFl) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iYFl));
        }
        for (int i4 = 0; i4 < iYFl; i4++) {
            tArr[i4] = YFl(i4, i3);
        }
        if (tArr.length > iYFl) {
            tArr[iYFl] = null;
        }
        return tArr;
    }

    /* JADX INFO: renamed from: tN */
    protected abstract void mo56163tN();
}
