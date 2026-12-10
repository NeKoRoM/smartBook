package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMultimap<K, V> implements Multimap<K, V> {

    /* JADX INFO: renamed from: b */
    private transient Collection f86421b;

    /* JADX INFO: renamed from: c */
    private transient Set f86422c;

    /* JADX INFO: renamed from: d */
    private transient Collection f86423d;

    /* JADX INFO: renamed from: f */
    private transient Map f86424f;

    /* JADX INFO: loaded from: classes10.dex */
    class Entries extends Multimaps.Entries<K, V> {
        Entries() {
        }

        @Override // com.google.common.collect.Multimaps.Entries
        /* JADX INFO: renamed from: b */
        Multimap mo79694b() {
            return AbstractMultimap.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractMultimap.this.mo79637g();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    class EntrySet extends AbstractMultimap<K, V>.Entries implements Set<Map.Entry<K, V>> {
        EntrySet(AbstractMultimap abstractMultimap) {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.m80984b(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.m80988f(this);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    class Values extends AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractMultimap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractMultimap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractMultimap.this.mo79638m();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractMultimap.this.size();
        }
    }

    AbstractMultimap() {
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: b */
    public Collection mo79632b() {
        Collection collection = this.f86421b;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo79634d = mo79634d();
        this.f86421b = collectionMo79634d;
        return collectionMo79634d;
    }

    /* JADX INFO: renamed from: c */
    abstract Map mo79633c();

    @Override // com.google.common.collect.Multimap
    public boolean containsValue(Object obj) {
        Iterator<V> it = mo79621x().values().iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    abstract Collection mo79634d();

    /* JADX INFO: renamed from: e */
    abstract Set mo79635e();

    @Override // com.google.common.collect.Multimap
    public boolean equals(Object obj) {
        return Multimaps.m80803c(this, obj);
    }

    /* JADX INFO: renamed from: f */
    abstract Collection mo79636f();

    /* JADX INFO: renamed from: g */
    abstract Iterator mo79637g();

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return mo79621x().hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean mo79692i(Object obj, Iterable iterable) {
        Preconditions.m79303q(iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && mo80227s(obj).addAll(collection);
        }
        Iterator it = iterable.iterator();
        return it.hasNext() && Iterators.m80423a(mo80227s(obj), it);
    }

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.Multimap
    public Set keySet() {
        Set set = this.f86422c;
        if (set != null) {
            return set;
        }
        Set setMo79635e = mo79635e();
        this.f86422c = setMo79635e;
        return setMo79635e;
    }

    /* JADX INFO: renamed from: m */
    Iterator mo79638m() {
        return Maps.m80684Z(mo79632b().iterator());
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(Object obj, Object obj2) {
        return mo80227s(obj).add(obj2);
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(Object obj, Object obj2) {
        Collection collection = (Collection) mo79621x().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return mo79621x().toString();
    }

    @Override // com.google.common.collect.Multimap
    public Collection values() {
        Collection collection = this.f86423d;
        if (collection != null) {
            return collection;
        }
        Collection collectionMo79636f = mo79636f();
        this.f86423d = collectionMo79636f;
        return collectionMo79636f;
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: x */
    public Map mo79621x() {
        Map map = this.f86424f;
        if (map != null) {
            return map;
        }
        Map mapMo79633c = mo79633c();
        this.f86424f = mapMo79633c;
        return mapMo79633c;
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: y */
    public boolean mo79693y(Object obj, Object obj2) {
        Collection collection = (Collection) mo79621x().get(obj);
        return collection != null && collection.contains(obj2);
    }
}
