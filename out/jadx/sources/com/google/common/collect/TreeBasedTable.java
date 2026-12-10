package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class TreeBasedTable<R, C, V> extends StandardRowSortedTable<R, C, V> {

    /* JADX INFO: renamed from: j */
    private final Comparator f87372j;

    /* JADX INFO: loaded from: classes4.dex */
    private static class Factory<C, V> implements Supplier<TreeMap<C, V>>, Serializable {

        /* JADX INFO: renamed from: b */
        final Comparator f87376b;

        @Override // com.google.common.base.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TreeMap get() {
            return new TreeMap(this.f87376b);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private class TreeRow extends StandardTable<R, C, V>.Row implements SortedMap<C, V> {

        /* JADX INFO: renamed from: f */
        final Object f87377f;

        /* JADX INFO: renamed from: g */
        final Object f87378g;

        /* JADX INFO: renamed from: h */
        transient SortedMap f87379h;

        TreeRow(TreeBasedTable treeBasedTable, Object obj) {
            this(obj, null, null);
        }

        TreeRow(Object obj, Object obj2, Object obj3) {
            super(obj);
            this.f87377f = obj2;
            this.f87378g = obj3;
            Preconditions.m79290d(obj2 == null || obj3 == null || m81107g(obj2, obj3) <= 0);
        }

        @Override // com.google.common.collect.StandardTable.Row
        /* JADX INFO: renamed from: c */
        void mo81042c() {
            m81111k();
            SortedMap sortedMap = this.f87379h;
            if (sortedMap == null || !sortedMap.isEmpty()) {
                return;
            }
            TreeBasedTable.this.f87296d.remove(this.f87323b);
            this.f87379h = null;
            this.f87324c = null;
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return TreeBasedTable.this.m81104G();
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return m81110j(obj) && super.containsKey(obj);
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            m81043d();
            Map map = this.f87324c;
            if (map != null) {
                return ((SortedMap) map).firstKey();
            }
            throw new NoSuchElementException();
        }

        /* JADX INFO: renamed from: g */
        int m81107g(Object obj, Object obj2) {
            return comparator().compare(obj, obj2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.StandardTable.Row
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedMap mo81041b() {
            m81111k();
            SortedMap sortedMapTailMap = this.f87379h;
            if (sortedMapTailMap == null) {
                return null;
            }
            Object obj = this.f87377f;
            if (obj != null) {
                sortedMapTailMap = sortedMapTailMap.tailMap(obj);
            }
            Object obj2 = this.f87378g;
            return obj2 != null ? sortedMapTailMap.headMap(obj2) : sortedMapTailMap;
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            Preconditions.m79290d(m81110j(Preconditions.m79303q(obj)));
            return new TreeRow(this.f87323b, this.f87377f, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SortedSet keySet() {
            return new Maps.SortedKeySet(this);
        }

        /* JADX INFO: renamed from: j */
        boolean m81110j(Object obj) {
            Object obj2;
            Object obj3;
            return obj != null && ((obj2 = this.f87377f) == null || m81107g(obj2, obj) <= 0) && ((obj3 = this.f87378g) == null || m81107g(obj3, obj) > 0);
        }

        /* JADX INFO: renamed from: k */
        void m81111k() {
            SortedMap sortedMap = this.f87379h;
            if (sortedMap == null || (sortedMap.isEmpty() && TreeBasedTable.this.f87296d.containsKey(this.f87323b))) {
                this.f87379h = (SortedMap) TreeBasedTable.this.f87296d.get(this.f87323b);
            }
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            m81043d();
            Map map = this.f87324c;
            if (map != null) {
                return ((SortedMap) map).lastKey();
            }
            throw new NoSuchElementException();
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Preconditions.m79290d(m81110j(Preconditions.m79303q(obj)));
            return super.put(obj, obj2);
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            Preconditions.m79290d(m81110j(Preconditions.m79303q(obj)) && m81110j(Preconditions.m79303q(obj2)));
            return new TreeRow(this.f87323b, obj, obj2);
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            Preconditions.m79290d(m81110j(Preconditions.m79303q(obj)));
            return new TreeRow(this.f87323b, obj, this.f87378g);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static /* synthetic */ Iterator m81103H(Map map) {
        return map.keySet().iterator();
    }

    /* JADX INFO: renamed from: G */
    public Comparator m81104G() {
        return this.f87372j;
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public SortedMap mo80111B(Object obj) {
        return new TreeRow(this, obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo79720b(Object obj, Object obj2) {
        return super.mo79720b(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: d */
    public SortedMap mo79740d() {
        return super.mo79740d();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ Object mo79723f(Object obj, Object obj2) {
        return super.mo79723f(obj, obj2);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ Map mo79741g() {
        return super.mo79741g();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ Map mo80112o(Object obj) {
        return super.mo80112o(obj);
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: p */
    public /* bridge */ /* synthetic */ Set mo80113p() {
        return super.mo80113p();
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo80114q(Object obj) {
        return super.mo80114q(obj);
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: s */
    public /* bridge */ /* synthetic */ boolean mo80115s(Object obj) {
        return super.mo80115s(obj);
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: t */
    Iterator mo81034t() {
        final Comparator comparatorM81104G = m81104G();
        final UnmodifiableIterator unmodifiableIteratorM80409A = Iterators.m80409A(Iterables.m80407w(this.f87296d.values(), new Function() { // from class: com.google.common.collect.c
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return TreeBasedTable.m81103H((Map) obj);
            }
        }), comparatorM81104G);
        return new AbstractIterator<C>(this) { // from class: com.google.common.collect.TreeBasedTable.1

            /* JADX INFO: renamed from: d */
            Object f87373d;

            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: a */
            protected Object mo79611a() {
                while (unmodifiableIteratorM80409A.hasNext()) {
                    Object next = unmodifiableIteratorM80409A.next();
                    Object obj = this.f87373d;
                    if (obj == null || comparatorM81104G.compare(next, obj) != 0) {
                        this.f87373d = next;
                        return next;
                    }
                }
                this.f87373d = null;
                return m79612b();
            }
        };
    }

    @Override // com.google.common.collect.AbstractTable
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.AbstractTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: w */
    public /* bridge */ /* synthetic */ Set mo79726w() {
        return super.mo79726w();
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: x */
    public /* bridge */ /* synthetic */ Object mo80116x(Object obj, Object obj2, Object obj3) {
        return super.mo80116x(obj, obj2, obj3);
    }

    @Override // com.google.common.collect.StandardTable
    /* JADX INFO: renamed from: y */
    public /* bridge */ /* synthetic */ Object mo80117y(Object obj, Object obj2) {
        return super.mo80117y(obj, obj2);
    }
}
