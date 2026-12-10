package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class AbstractMapBasedMultimap<K, V> extends AbstractMultimap<K, V> implements Serializable {

    /* JADX INFO: renamed from: g */
    private transient Map f86378g;

    /* JADX INFO: renamed from: h */
    private transient int f86379h;

    /* JADX INFO: loaded from: classes3.dex */
    private class AsMap extends Maps.ViewCachingAbstractMap<K, Collection<V>> {

        /* JADX INFO: renamed from: f */
        final transient Map f86380f;

        /* JADX INFO: loaded from: classes5.dex */
        class AsMapEntries extends Maps.EntrySet<K, Collection<V>> {
            AsMapEntries() {
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return Collections2.m79778g(AsMap.this.f86380f.entrySet(), obj);
            }

            @Override // com.google.common.collect.Maps.EntrySet
            /* JADX INFO: renamed from: g */
            Map mo79648g() {
                return AsMap.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return AsMap.this.new AsMapIterator();
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AbstractMapBasedMultimap.this.m79623C(entry.getKey());
                return true;
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        class AsMapIterator implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: b */
            final Iterator f86383b;

            /* JADX INFO: renamed from: c */
            Collection f86384c;

            AsMapIterator() {
                this.f86383b = AsMap.this.f86380f.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                Map.Entry entry = (Map.Entry) this.f86383b.next();
                this.f86384c = (Collection) entry.getValue();
                return AsMap.this.m79647g(entry);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86383b.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                Preconditions.m79310x(this.f86384c != null, "no calls to next() since the last call to remove()");
                this.f86383b.remove();
                AbstractMapBasedMultimap.m79629s(AbstractMapBasedMultimap.this, this.f86384c.size());
                this.f86384c.clear();
                this.f86384c = null;
            }
        }

        AsMap(Map map) {
            this.f86380f = map;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: a */
        protected Set mo79644a() {
            return new AsMapEntries();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f86380f == AbstractMapBasedMultimap.this.f86378g) {
                AbstractMapBasedMultimap.this.clear();
            } else {
                Iterators.m80427e(new AsMapIterator());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return Maps.m80668J(this.f86380f, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection collection = (Collection) Maps.m80669K(this.f86380f, obj);
            if (collection == null) {
                return null;
            }
            return AbstractMapBasedMultimap.this.mo79616E(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object obj) {
            return this == obj || this.f86380f.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection collection = (Collection) this.f86380f.remove(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionMo79620u = AbstractMapBasedMultimap.this.mo79620u();
            collectionMo79620u.addAll(collection);
            AbstractMapBasedMultimap.m79629s(AbstractMapBasedMultimap.this, collection.size());
            collection.clear();
            return collectionMo79620u;
        }

        /* JADX INFO: renamed from: g */
        Map.Entry m79647g(Map.Entry entry) {
            Object key = entry.getKey();
            return Maps.m80707u(key, AbstractMapBasedMultimap.this.mo79616E(key, (Collection) entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f86380f.hashCode();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return AbstractMapBasedMultimap.this.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f86380f.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f86380f.toString();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private abstract class Itr<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        final Iterator f86386b;

        /* JADX INFO: renamed from: c */
        Object f86387c = null;

        /* JADX INFO: renamed from: d */
        Collection f86388d = null;

        /* JADX INFO: renamed from: f */
        Iterator f86389f = Iterators.m80437o();

        Itr() {
            this.f86386b = AbstractMapBasedMultimap.this.f86378g.entrySet().iterator();
        }

        /* JADX INFO: renamed from: a */
        abstract Object mo79642a(Object obj, Object obj2);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f86386b.hasNext() || this.f86389f.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f86389f.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f86386b.next();
                this.f86387c = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                this.f86388d = collection;
                this.f86389f = collection.iterator();
            }
            return mo79642a(NullnessCasts.m80854a(this.f86387c), this.f86389f.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f86389f.remove();
            Collection collection = this.f86388d;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f86386b.remove();
            }
            AbstractMapBasedMultimap.m79627q(AbstractMapBasedMultimap.this);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private class KeySet extends Maps.KeySet<K, Collection<V>> {
        KeySet(Map map) {
            super(map);
        }

        @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterators.m80427e(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return mo80739h().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return this == obj || mo80739h().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return mo80739h().keySet().hashCode();
        }

        @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            final Iterator<Map.Entry<K, V>> it = mo80739h().entrySet().iterator();
            return new Iterator<K>() { // from class: com.google.common.collect.AbstractMapBasedMultimap.KeySet.1

                /* JADX INFO: renamed from: b */
                Map.Entry f86392b;

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return it.hasNext();
                }

                @Override // java.util.Iterator
                public Object next() {
                    Map.Entry entry = (Map.Entry) it.next();
                    this.f86392b = entry;
                    return entry.getKey();
                }

                @Override // java.util.Iterator
                public void remove() {
                    Preconditions.m79310x(this.f86392b != null, "no calls to next() since the last call to remove()");
                    Collection collection = (Collection) this.f86392b.getValue();
                    it.remove();
                    AbstractMapBasedMultimap.m79629s(AbstractMapBasedMultimap.this, collection.size());
                    collection.clear();
                    this.f86392b = null;
                }
            };
        }

        @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int size;
            Collection collection = (Collection) mo80739h().remove(obj);
            if (collection != null) {
                size = collection.size();
                collection.clear();
                AbstractMapBasedMultimap.m79629s(AbstractMapBasedMultimap.this, size);
            } else {
                size = 0;
            }
            return size > 0;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    class NavigableAsMap extends AbstractMapBasedMultimap<K, V>.SortedAsMap implements NavigableMap<K, Collection<V>> {
        NavigableAsMap(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry<K, V> entryCeilingEntry = mo79653j().ceilingEntry(obj);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m79647g(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo79653j().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return new NavigableAsMap(mo79653j().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry<K, V> entryFirstEntry = mo79653j().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m79647g(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry<K, V> entryFloorEntry = mo79653j().floorEntry(obj);
            if (entryFloorEntry == null) {
                return null;
            }
            return m79647g(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo79653j().floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z2) {
            return new NavigableAsMap(mo79653j().headMap(obj, z2));
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry<K, V> entryHigherEntry = mo79653j().higherEntry(obj);
            if (entryHigherEntry == null) {
                return null;
            }
            return m79647g(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo79653j().higherKey(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet mo79651h() {
            return new NavigableKeySet(mo79653j());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry<K, V> entryLastEntry = mo79653j().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m79647g(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry<K, V> entryLowerEntry = mo79653j().lowerEntry(obj);
            if (entryLowerEntry == null) {
                return null;
            }
            return m79647g(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo79653j().lowerKey(obj);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, com.google.common.collect.AbstractMapBasedMultimap.AsMap, com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return mo79652i();
        }

        /* JADX INFO: renamed from: o */
        Map.Entry m79657o(Iterator it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Collection collectionMo79620u = AbstractMapBasedMultimap.this.mo79620u();
            collectionMo79620u.addAll((Collection) entry.getValue());
            it.remove();
            return Maps.m80707u(entry.getKey(), AbstractMapBasedMultimap.this.mo79615D(collectionMo79620u));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public NavigableMap mo79653j() {
            return (NavigableMap) super.mo79653j();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return m79657o(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return m79657o(descendingMap().entrySet().iterator());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedAsMap, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
            return new NavigableAsMap(mo79653j().subMap(obj, z2, obj2, z3));
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z2) {
            return new NavigableAsMap(mo79653j().tailMap(obj, z2));
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    class NavigableKeySet extends AbstractMapBasedMultimap<K, V>.SortedKeySet implements NavigableSet<K> {
        NavigableKeySet(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo79661h().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return new NavigableKeySet(mo79661h().descendingMap());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo79661h().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z2) {
            return new NavigableKeySet(mo79661h().headMap(obj, z2));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo79661h().higherKey(obj);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableSet headSet(Object obj) {
            return headSet(obj, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableMap mo79661h() {
            return (NavigableMap) super.mo79661h();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public NavigableSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo79661h().lowerKey(obj);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public NavigableSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Iterators.m80414F(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Iterators.m80414F(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
            return new NavigableKeySet(mo79661h().subMap(obj, z2, obj2, z3));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z2) {
            return new NavigableKeySet(mo79661h().tailMap(obj, z2));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class RandomAccessWrappedList extends AbstractMapBasedMultimap<K, V>.WrappedList implements RandomAccess {
        RandomAccessWrappedList(AbstractMapBasedMultimap abstractMapBasedMultimap, Object obj, List list, WrappedCollection wrappedCollection) {
            super(obj, list, wrappedCollection);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class SortedAsMap extends AbstractMapBasedMultimap<K, V>.AsMap implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: h */
        SortedSet f86397h;

        SortedAsMap(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return mo79653j().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo79653j().firstKey();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: h */
        public SortedSet mo79651h() {
            return new SortedKeySet(mo79653j());
        }

        public SortedMap headMap(Object obj) {
            return new SortedAsMap(mo79653j().headMap(obj));
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.AsMap, com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: i */
        public SortedSet keySet() {
            SortedSet sortedSet = this.f86397h;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet sortedSetMo79651h = mo79651h();
            this.f86397h = sortedSetMo79651h;
            return sortedSetMo79651h;
        }

        /* JADX INFO: renamed from: j */
        SortedMap mo79653j() {
            return (SortedMap) this.f86380f;
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo79653j().lastKey();
        }

        public SortedMap subMap(Object obj, Object obj2) {
            return new SortedAsMap(mo79653j().subMap(obj, obj2));
        }

        public SortedMap tailMap(Object obj) {
            return new SortedAsMap(mo79653j().tailMap(obj));
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private class SortedKeySet extends AbstractMapBasedMultimap<K, V>.KeySet implements SortedSet<K> {
        SortedKeySet(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo79661h().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo79661h().firstKey();
        }

        /* JADX INFO: renamed from: h */
        SortedMap mo79661h() {
            return (SortedMap) super.mo80739h();
        }

        public SortedSet headSet(Object obj) {
            return new SortedKeySet(mo79661h().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo79661h().lastKey();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return new SortedKeySet(mo79661h().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return new SortedKeySet(mo79661h().tailMap(obj));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    class WrappedCollection extends AbstractCollection<V> {

        /* JADX INFO: renamed from: b */
        final Object f86400b;

        /* JADX INFO: renamed from: c */
        Collection f86401c;

        /* JADX INFO: renamed from: d */
        final WrappedCollection f86402d;

        /* JADX INFO: renamed from: f */
        final Collection f86403f;

        /* JADX INFO: loaded from: classes10.dex */
        class WrappedIterator implements Iterator<V> {

            /* JADX INFO: renamed from: b */
            final Iterator f86405b;

            /* JADX INFO: renamed from: c */
            final Collection f86406c;

            WrappedIterator() {
                Collection collection = WrappedCollection.this.f86401c;
                this.f86406c = collection;
                this.f86405b = AbstractMapBasedMultimap.m79622B(collection);
            }

            WrappedIterator(Iterator it) {
                this.f86406c = WrappedCollection.this.f86401c;
                this.f86405b = it;
            }

            /* JADX INFO: renamed from: a */
            Iterator m79672a() {
                m79673b();
                return this.f86405b;
            }

            /* JADX INFO: renamed from: b */
            void m79673b() {
                WrappedCollection.this.m79670g();
                if (WrappedCollection.this.f86401c != this.f86406c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m79673b();
                return this.f86405b.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                m79673b();
                return this.f86405b.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f86405b.remove();
                AbstractMapBasedMultimap.m79627q(AbstractMapBasedMultimap.this);
                WrappedCollection.this.m79671h();
            }
        }

        WrappedCollection(Object obj, Collection collection, WrappedCollection wrappedCollection) {
            this.f86400b = obj;
            this.f86401c = collection;
            this.f86402d = wrappedCollection;
            this.f86403f = wrappedCollection == null ? null : wrappedCollection.m79668e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            m79670g();
            boolean zIsEmpty = this.f86401c.isEmpty();
            boolean zAdd = this.f86401c.add(obj);
            if (zAdd) {
                AbstractMapBasedMultimap.m79626p(AbstractMapBasedMultimap.this);
                if (zIsEmpty) {
                    m79666b();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = this.f86401c.addAll(collection);
            if (zAddAll) {
                AbstractMapBasedMultimap.m79628r(AbstractMapBasedMultimap.this, this.f86401c.size() - size);
                if (size == 0) {
                    m79666b();
                }
            }
            return zAddAll;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        void m79666b() {
            WrappedCollection wrappedCollection = this.f86402d;
            if (wrappedCollection != null) {
                wrappedCollection.m79666b();
            } else {
                AbstractMapBasedMultimap.this.f86378g.put(this.f86400b, this.f86401c);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f86401c.clear();
            AbstractMapBasedMultimap.m79629s(AbstractMapBasedMultimap.this, size);
            m79671h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m79670g();
            return this.f86401c.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            m79670g();
            return this.f86401c.containsAll(collection);
        }

        /* JADX INFO: renamed from: d */
        WrappedCollection m79667d() {
            return this.f86402d;
        }

        /* JADX INFO: renamed from: e */
        Collection m79668e() {
            return this.f86401c;
        }

        @Override // java.util.Collection
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            m79670g();
            return this.f86401c.equals(obj);
        }

        /* JADX INFO: renamed from: f */
        Object m79669f() {
            return this.f86400b;
        }

        /* JADX INFO: renamed from: g */
        void m79670g() {
            Collection collection;
            WrappedCollection wrappedCollection = this.f86402d;
            if (wrappedCollection != null) {
                wrappedCollection.m79670g();
                if (this.f86402d.m79668e() != this.f86403f) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f86401c.isEmpty() || (collection = (Collection) AbstractMapBasedMultimap.this.f86378g.get(this.f86400b)) == null) {
                    return;
                }
                this.f86401c = collection;
            }
        }

        /* JADX INFO: renamed from: h */
        void m79671h() {
            WrappedCollection wrappedCollection = this.f86402d;
            if (wrappedCollection != null) {
                wrappedCollection.m79671h();
            } else if (this.f86401c.isEmpty()) {
                AbstractMapBasedMultimap.this.f86378g.remove(this.f86400b);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            m79670g();
            return this.f86401c.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            m79670g();
            return new WrappedIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m79670g();
            boolean zRemove = this.f86401c.remove(obj);
            if (zRemove) {
                AbstractMapBasedMultimap.m79627q(AbstractMapBasedMultimap.this);
                m79671h();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zRemoveAll = this.f86401c.removeAll(collection);
            if (zRemoveAll) {
                AbstractMapBasedMultimap.m79628r(AbstractMapBasedMultimap.this, this.f86401c.size() - size);
                m79671h();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            Preconditions.m79303q(collection);
            int size = size();
            boolean zRetainAll = this.f86401c.retainAll(collection);
            if (zRetainAll) {
                AbstractMapBasedMultimap.m79628r(AbstractMapBasedMultimap.this, this.f86401c.size() - size);
                m79671h();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m79670g();
            return this.f86401c.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m79670g();
            return this.f86401c.toString();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class WrappedList extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements List<V> {

        /* JADX INFO: loaded from: classes8.dex */
        private class WrappedListIterator extends AbstractMapBasedMultimap<K, V>.WrappedCollection.WrappedIterator implements ListIterator<V> {
            WrappedListIterator() {
                super();
            }

            public WrappedListIterator(int i3) {
                super(WrappedList.this.m79674j().listIterator(i3));
            }

            /* JADX INFO: renamed from: c */
            private ListIterator m79675c() {
                return (ListIterator) m79672a();
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                boolean zIsEmpty = WrappedList.this.isEmpty();
                m79675c().add(obj);
                AbstractMapBasedMultimap.m79626p(AbstractMapBasedMultimap.this);
                if (zIsEmpty) {
                    WrappedList.this.m79666b();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m79675c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m79675c().nextIndex();
            }

            @Override // java.util.ListIterator
            public Object previous() {
                return m79675c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m79675c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                m79675c().set(obj);
            }
        }

        WrappedList(Object obj, List list, WrappedCollection wrappedCollection) {
            super(obj, list, wrappedCollection);
        }

        @Override // java.util.List
        public void add(int i3, Object obj) {
            m79670g();
            boolean zIsEmpty = m79668e().isEmpty();
            m79674j().add(i3, obj);
            AbstractMapBasedMultimap.m79626p(AbstractMapBasedMultimap.this);
            if (zIsEmpty) {
                m79666b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i3, Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zAddAll = m79674j().addAll(i3, collection);
            if (zAddAll) {
                AbstractMapBasedMultimap.m79628r(AbstractMapBasedMultimap.this, m79668e().size() - size);
                if (size == 0) {
                    m79666b();
                }
            }
            return zAddAll;
        }

        @Override // java.util.List
        public Object get(int i3) {
            m79670g();
            return m79674j().get(i3);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m79670g();
            return m79674j().indexOf(obj);
        }

        /* JADX INFO: renamed from: j */
        List m79674j() {
            return (List) m79668e();
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m79670g();
            return m79674j().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            m79670g();
            return new WrappedListIterator();
        }

        @Override // java.util.List
        public ListIterator listIterator(int i3) {
            m79670g();
            return new WrappedListIterator(i3);
        }

        @Override // java.util.List
        public Object remove(int i3) {
            m79670g();
            Object objRemove = m79674j().remove(i3);
            AbstractMapBasedMultimap.m79627q(AbstractMapBasedMultimap.this);
            m79671h();
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i3, Object obj) {
            m79670g();
            return m79674j().set(i3, obj);
        }

        @Override // java.util.List
        public List subList(int i3, int i4) {
            m79670g();
            return AbstractMapBasedMultimap.this.m79631F(m79669f(), m79674j().subList(i3, i4), m79667d() == null ? this : m79667d());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    class WrappedNavigableSet extends AbstractMapBasedMultimap<K, V>.WrappedSortedSet implements NavigableSet<V> {
        WrappedNavigableSet(Object obj, NavigableSet navigableSet, WrappedCollection wrappedCollection) {
            super(obj, navigableSet, wrappedCollection);
        }

        /* JADX INFO: renamed from: l */
        private NavigableSet m79676l(NavigableSet navigableSet) {
            return new WrappedNavigableSet(this.f86400b, navigableSet, m79667d() == null ? this : m79667d());
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo79677j().ceiling(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return new WrappedCollection.WrappedIterator(mo79677j().descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return m79676l(mo79677j().descendingSet());
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo79677j().floor(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z2) {
            return m79676l(mo79677j().headSet(obj, z2));
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo79677j().higher(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.AbstractMapBasedMultimap.WrappedSortedSet
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public NavigableSet mo79677j() {
            return (NavigableSet) super.mo79677j();
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo79677j().lower(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Iterators.m80414F(iterator());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Iterators.m80414F(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
            return m79676l(mo79677j().subSet(obj, z2, obj2, z3));
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z2) {
            return m79676l(mo79677j().tailSet(obj, z2));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    class WrappedSet extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements Set<V> {
        WrappedSet(Object obj, Set set) {
            super(obj, set, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap.WrappedCollection, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean zM80995m = Sets.m80995m((Set) this.f86401c, collection);
            if (zM80995m) {
                AbstractMapBasedMultimap.m79628r(AbstractMapBasedMultimap.this, this.f86401c.size() - size);
                m79671h();
            }
            return zM80995m;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    class WrappedSortedSet extends AbstractMapBasedMultimap<K, V>.WrappedCollection implements SortedSet<V> {
        WrappedSortedSet(Object obj, SortedSet sortedSet, WrappedCollection wrappedCollection) {
            super(obj, sortedSet, wrappedCollection);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo79677j().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            m79670g();
            return mo79677j().first();
        }

        @Override // java.util.SortedSet
        public SortedSet headSet(Object obj) {
            m79670g();
            return new WrappedSortedSet(m79669f(), mo79677j().headSet(obj), m79667d() == null ? this : m79667d());
        }

        /* JADX INFO: renamed from: j */
        SortedSet mo79677j() {
            return (SortedSet) m79668e();
        }

        @Override // java.util.SortedSet
        public Object last() {
            m79670g();
            return mo79677j().last();
        }

        @Override // java.util.SortedSet
        public SortedSet subSet(Object obj, Object obj2) {
            m79670g();
            return new WrappedSortedSet(m79669f(), mo79677j().subSet(obj, obj2), m79667d() == null ? this : m79667d());
        }

        @Override // java.util.SortedSet
        public SortedSet tailSet(Object obj) {
            m79670g();
            return new WrappedSortedSet(m79669f(), mo79677j().tailSet(obj), m79667d() == null ? this : m79667d());
        }
    }

    protected AbstractMapBasedMultimap(Map map) {
        Preconditions.m79290d(map.isEmpty());
        this.f86378g = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static Iterator m79622B(Collection collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m79623C(Object obj) {
        Collection collection = (Collection) Maps.m80670L(this.f86378g, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f86379h -= size;
        }
    }

    /* JADX INFO: renamed from: p */
    static /* synthetic */ int m79626p(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i3 = abstractMapBasedMultimap.f86379h;
        abstractMapBasedMultimap.f86379h = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: q */
    static /* synthetic */ int m79627q(AbstractMapBasedMultimap abstractMapBasedMultimap) {
        int i3 = abstractMapBasedMultimap.f86379h;
        abstractMapBasedMultimap.f86379h = i3 - 1;
        return i3;
    }

    /* JADX INFO: renamed from: r */
    static /* synthetic */ int m79628r(AbstractMapBasedMultimap abstractMapBasedMultimap, int i3) {
        int i4 = abstractMapBasedMultimap.f86379h + i3;
        abstractMapBasedMultimap.f86379h = i4;
        return i4;
    }

    /* JADX INFO: renamed from: s */
    static /* synthetic */ int m79629s(AbstractMapBasedMultimap abstractMapBasedMultimap, int i3) {
        int i4 = abstractMapBasedMultimap.f86379h - i3;
        abstractMapBasedMultimap.f86379h = i4;
        return i4;
    }

    /* JADX INFO: renamed from: A */
    Collection mo79614A() {
        return mo79615D(mo79620u());
    }

    /* JADX INFO: renamed from: D */
    Collection mo79615D(Collection collection) {
        return Collections.unmodifiableCollection(collection);
    }

    /* JADX INFO: renamed from: E */
    Collection mo79616E(Object obj, Collection collection) {
        return new WrappedCollection(obj, collection, null);
    }

    /* JADX INFO: renamed from: F */
    final List m79631F(Object obj, List list, WrappedCollection wrappedCollection) {
        return list instanceof RandomAccess ? new RandomAccessWrappedList(this, obj, list, wrappedCollection) : new WrappedList(obj, list, wrappedCollection);
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    public Collection mo80228v(Object obj) {
        Collection collection = (Collection) this.f86378g.remove(obj);
        if (collection == null) {
            return mo79614A();
        }
        Collection collectionMo79620u = mo79620u();
        collectionMo79620u.addAll(collection);
        this.f86379h -= collection.size();
        collection.clear();
        return mo79615D(collectionMo79620u);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: b */
    public Collection mo79632b() {
        return super.mo79632b();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: c */
    Map mo79633c() {
        return new AsMap(this.f86378g);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        Iterator<V> it = this.f86378g.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        this.f86378g.clear();
        this.f86379h = 0;
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return this.f86378g.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: d */
    Collection mo79634d() {
        return this instanceof SetMultimap ? new AbstractMultimap.EntrySet(this) : new AbstractMultimap.Entries();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: e */
    Set mo79635e() {
        return new KeySet(this.f86378g);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: f */
    Collection mo79636f() {
        return new AbstractMultimap.Values();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: g */
    Iterator mo79637g() {
        return new AbstractMapBasedMultimap<K, V>.Itr<Map.Entry<K, V>>(this) { // from class: com.google.common.collect.AbstractMapBasedMultimap.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.AbstractMapBasedMultimap.Itr
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo79642a(Object obj, Object obj2) {
                return Maps.m80707u(obj, obj2);
            }
        };
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    public Collection mo80227s(Object obj) {
        Collection collectionMo79639v = (Collection) this.f86378g.get(obj);
        if (collectionMo79639v == null) {
            collectionMo79639v = mo79639v(obj);
        }
        return mo79616E(obj, collectionMo79639v);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: m */
    Iterator mo79638m() {
        return new AbstractMapBasedMultimap<K, V>.Itr<V>(this) { // from class: com.google.common.collect.AbstractMapBasedMultimap.1
            @Override // com.google.common.collect.AbstractMapBasedMultimap.Itr
            /* JADX INFO: renamed from: a */
            Object mo79642a(Object obj, Object obj2) {
                return obj2;
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean put(Object obj, Object obj2) {
        Collection collection = (Collection) this.f86378g.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.f86379h++;
            return true;
        }
        Collection collectionMo79639v = mo79639v(obj);
        if (!collectionMo79639v.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f86379h++;
        this.f86378g.put(obj, collectionMo79639v);
        return true;
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return this.f86379h;
    }

    /* JADX INFO: renamed from: u */
    abstract Collection mo79620u();

    /* JADX INFO: renamed from: v */
    Collection mo79639v(Object obj) {
        return mo79620u();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Collection values() {
        return super.values();
    }

    /* JADX INFO: renamed from: w */
    final Map m79640w() {
        Map map = this.f86378g;
        if (map instanceof NavigableMap) {
            return new NavigableAsMap((NavigableMap) this.f86378g);
        }
        return map instanceof SortedMap ? new SortedAsMap((SortedMap) this.f86378g) : new AsMap(this.f86378g);
    }

    /* JADX INFO: renamed from: z */
    final Set m79641z() {
        Map map = this.f86378g;
        if (map instanceof NavigableMap) {
            return new NavigableKeySet((NavigableMap) this.f86378g);
        }
        return map instanceof SortedMap ? new SortedKeySet((SortedMap) this.f86378g) : new KeySet(this.f86378g);
    }
}
