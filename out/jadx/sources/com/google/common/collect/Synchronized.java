package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Synchronized {

    /* JADX INFO: loaded from: classes7.dex */
    private static class SynchronizedAsMap<K, V> extends SynchronizedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: h */
        transient Set f87333h;

        /* JADX INFO: renamed from: i */
        transient Collection f87334i;

        SynchronizedAsMap(Map map, Object obj) {
            super(map, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public boolean containsValue(Object obj) {
            return values().contains(obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set entrySet() {
            Set set;
            synchronized (this.f87355c) {
                try {
                    if (this.f87333h == null) {
                        this.f87333h = new SynchronizedAsMapEntries(mo81079o().entrySet(), this.f87355c);
                    }
                    set = this.f87333h;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection get(Object obj) {
            Collection collectionM81064p;
            synchronized (this.f87355c) {
                Collection collection = (Collection) super.get(obj);
                collectionM81064p = collection == null ? null : Synchronized.m81064p(collection, this.f87355c);
            }
            return collectionM81064p;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection values() {
            Collection collection;
            synchronized (this.f87355c) {
                try {
                    if (this.f87334i == null) {
                        this.f87334i = new SynchronizedAsMapValues(mo81079o().values(), this.f87355c);
                    }
                    collection = this.f87334i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class SynchronizedAsMapEntries<K, V> extends SynchronizedSet<Map.Entry<K, Collection<V>>> {
        SynchronizedAsMapEntries(Set set, Object obj) {
            super(set, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            boolean zM80700n;
            synchronized (this.f87355c) {
                zM80700n = Maps.m80700n(mo81081o(), obj);
            }
            return zM80700n;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            boolean zM79773b;
            synchronized (this.f87355c) {
                zM79773b = Collections2.m79773b(mo81081o(), collection);
            }
            return zM79773b;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            boolean zM80984b;
            if (obj == this) {
                return true;
            }
            synchronized (this.f87355c) {
                zM80984b = Sets.m80984b(mo81081o(), obj);
            }
            return zM80984b;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new TransformedIterator<Map.Entry<K, Collection<V>>, Map.Entry<K, Collection<V>>>(super.iterator()) { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapEntries.1
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.common.collect.TransformedIterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry mo79727a(final Map.Entry entry) {
                    return new ForwardingMapEntry<K, Collection<V>>() { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapEntries.1.1
                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
                        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
                        public Map.Entry mo79608I() {
                            return entry;
                        }

                        @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                        public Collection getValue() {
                            return Synchronized.m81064p((Collection) entry.getValue(), SynchronizedAsMapEntries.this.f87355c);
                        }
                    };
                }
            };
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean zM80664F;
            synchronized (this.f87355c) {
                zM80664F = Maps.m80664F(mo81081o(), obj);
            }
            return zM80664F;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            boolean zM80415G;
            synchronized (this.f87355c) {
                zM80415G = Iterators.m80415G(mo81081o().iterator(), collection);
            }
            return zM80415G;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            boolean zM80417I;
            synchronized (this.f87355c) {
                zM80417I = Iterators.m80417I(mo81081o().iterator(), collection);
            }
            return zM80417I;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            Object[] objArrM80863h;
            synchronized (this.f87355c) {
                objArrM80863h = ObjectArrays.m80863h(mo81081o());
            }
            return objArrM80863h;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            Object[] objArrM80864i;
            synchronized (this.f87355c) {
                objArrM80864i = ObjectArrays.m80864i(mo81081o(), objArr);
            }
            return objArrM80864i;
        }
    }

    private static class SynchronizedAsMapValues<V> extends SynchronizedCollection<Collection<V>> {
        SynchronizedAsMapValues(Collection collection, Object obj) {
            super(collection, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new TransformedIterator<Collection<V>, Collection<V>>(super.iterator()) { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapValues.1
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.common.collect.TransformedIterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Collection mo79727a(Collection collection) {
                    return Synchronized.m81064p(collection, SynchronizedAsMapValues.this.f87355c);
                }
            };
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @VisibleForTesting
    static class SynchronizedBiMap<K, V> extends SynchronizedMap<K, V> implements BiMap<K, V>, Serializable {

        /* JADX INFO: renamed from: h */
        private transient Set f87339h;

        /* JADX INFO: renamed from: i */
        private transient BiMap f87340i;

        private SynchronizedBiMap(BiMap biMap, Object obj, BiMap biMap2) {
            super(biMap, obj);
            this.f87340i = biMap2;
        }

        @Override // com.google.common.collect.BiMap
        /* JADX INFO: renamed from: n */
        public BiMap mo79604n() {
            BiMap biMap;
            synchronized (this.f87355c) {
                try {
                    if (this.f87340i == null) {
                        this.f87340i = new SynchronizedBiMap(mo81069m().mo79604n(), this.f87355c, this);
                    }
                    biMap = this.f87340i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return biMap;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedMap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public BiMap mo81079o() {
            return (BiMap) super.mo81079o();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set values() {
            Set set;
            synchronized (this.f87355c) {
                try {
                    if (this.f87339h == null) {
                        this.f87339h = Synchronized.m81061m(mo81069m().values(), this.f87355c);
                    }
                    set = this.f87339h;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @VisibleForTesting
    static class SynchronizedCollection<E> extends SynchronizedObject implements Collection<E> {
        private SynchronizedCollection(Collection collection, Object obj) {
            super(collection, obj);
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            boolean zAdd;
            synchronized (this.f87355c) {
                zAdd = mo81081o().add(obj);
            }
            return zAdd;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            boolean zAddAll;
            synchronized (this.f87355c) {
                zAddAll = mo81081o().addAll(collection);
            }
            return zAddAll;
        }

        @Override // java.util.Collection
        public void clear() {
            synchronized (this.f87355c) {
                mo81081o().clear();
            }
        }

        public boolean contains(Object obj) {
            boolean zContains;
            synchronized (this.f87355c) {
                zContains = mo81081o().contains(obj);
            }
            return zContains;
        }

        public boolean containsAll(Collection collection) {
            boolean zContainsAll;
            synchronized (this.f87355c) {
                zContainsAll = mo81081o().containsAll(collection);
            }
            return zContainsAll;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.f87355c) {
                zIsEmpty = mo81081o().isEmpty();
            }
            return zIsEmpty;
        }

        public Iterator iterator() {
            return mo81081o().iterator();
        }

        /* JADX INFO: renamed from: m */
        Collection mo81081o() {
            return (Collection) super.m81084f();
        }

        public boolean remove(Object obj) {
            boolean zRemove;
            synchronized (this.f87355c) {
                zRemove = mo81081o().remove(obj);
            }
            return zRemove;
        }

        public boolean removeAll(Collection collection) {
            boolean zRemoveAll;
            synchronized (this.f87355c) {
                zRemoveAll = mo81081o().removeAll(collection);
            }
            return zRemoveAll;
        }

        public boolean retainAll(Collection collection) {
            boolean zRetainAll;
            synchronized (this.f87355c) {
                zRetainAll = mo81081o().retainAll(collection);
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public int size() {
            int size;
            synchronized (this.f87355c) {
                size = mo81081o().size();
            }
            return size;
        }

        public Object[] toArray() {
            Object[] array;
            synchronized (this.f87355c) {
                array = mo81081o().toArray();
            }
            return array;
        }

        public Object[] toArray(Object[] objArr) {
            Object[] array;
            synchronized (this.f87355c) {
                array = mo81081o().toArray(objArr);
            }
            return array;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class SynchronizedDeque<E> extends SynchronizedQueue<E> implements Deque<E> {
        @Override // java.util.Deque
        public void addFirst(Object obj) {
            synchronized (this.f87355c) {
                mo81071m().addFirst(obj);
            }
        }

        @Override // java.util.Deque
        public void addLast(Object obj) {
            synchronized (this.f87355c) {
                mo81071m().addLast(obj);
            }
        }

        @Override // java.util.Deque
        public Iterator descendingIterator() {
            Iterator<E> itDescendingIterator;
            synchronized (this.f87355c) {
                itDescendingIterator = mo81071m().descendingIterator();
            }
            return itDescendingIterator;
        }

        @Override // java.util.Deque
        public Object getFirst() {
            Object first;
            synchronized (this.f87355c) {
                first = mo81071m().getFirst();
            }
            return first;
        }

        @Override // java.util.Deque
        public Object getLast() {
            Object last;
            synchronized (this.f87355c) {
                last = mo81071m().getLast();
            }
            return last;
        }

        @Override // java.util.Deque
        public boolean offerFirst(Object obj) {
            boolean zOfferFirst;
            synchronized (this.f87355c) {
                zOfferFirst = mo81071m().offerFirst(obj);
            }
            return zOfferFirst;
        }

        @Override // java.util.Deque
        public boolean offerLast(Object obj) {
            boolean zOfferLast;
            synchronized (this.f87355c) {
                zOfferLast = mo81071m().offerLast(obj);
            }
            return zOfferLast;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedQueue
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Deque mo81081o() {
            return (Deque) super.mo81081o();
        }

        @Override // java.util.Deque
        public Object peekFirst() {
            Object objPeekFirst;
            synchronized (this.f87355c) {
                objPeekFirst = mo81071m().peekFirst();
            }
            return objPeekFirst;
        }

        @Override // java.util.Deque
        public Object peekLast() {
            Object objPeekLast;
            synchronized (this.f87355c) {
                objPeekLast = mo81071m().peekLast();
            }
            return objPeekLast;
        }

        @Override // java.util.Deque
        public Object pollFirst() {
            Object objPollFirst;
            synchronized (this.f87355c) {
                objPollFirst = mo81071m().pollFirst();
            }
            return objPollFirst;
        }

        @Override // java.util.Deque
        public Object pollLast() {
            Object objPollLast;
            synchronized (this.f87355c) {
                objPollLast = mo81071m().pollLast();
            }
            return objPollLast;
        }

        @Override // java.util.Deque
        public Object pop() {
            Object objPop;
            synchronized (this.f87355c) {
                objPop = mo81071m().pop();
            }
            return objPop;
        }

        @Override // java.util.Deque
        public void push(Object obj) {
            synchronized (this.f87355c) {
                mo81071m().push(obj);
            }
        }

        @Override // java.util.Deque
        public Object removeFirst() {
            Object objRemoveFirst;
            synchronized (this.f87355c) {
                objRemoveFirst = mo81071m().removeFirst();
            }
            return objRemoveFirst;
        }

        @Override // java.util.Deque
        public boolean removeFirstOccurrence(Object obj) {
            boolean zRemoveFirstOccurrence;
            synchronized (this.f87355c) {
                zRemoveFirstOccurrence = mo81071m().removeFirstOccurrence(obj);
            }
            return zRemoveFirstOccurrence;
        }

        @Override // java.util.Deque
        public Object removeLast() {
            Object objRemoveLast;
            synchronized (this.f87355c) {
                objRemoveLast = mo81071m().removeLast();
            }
            return objRemoveLast;
        }

        @Override // java.util.Deque
        public boolean removeLastOccurrence(Object obj) {
            boolean zRemoveLastOccurrence;
            synchronized (this.f87355c) {
                zRemoveLastOccurrence = mo81071m().removeLastOccurrence(obj);
            }
            return zRemoveLastOccurrence;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @GwtIncompatible
    private static class SynchronizedEntry<K, V> extends SynchronizedObject implements Map.Entry<K, V> {
        SynchronizedEntry(Map.Entry entry, Object obj) {
            super(entry, obj);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            boolean zEquals;
            synchronized (this.f87355c) {
                zEquals = m81074m().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            Object key;
            synchronized (this.f87355c) {
                key = m81074m().getKey();
            }
            return key;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            Object value;
            synchronized (this.f87355c) {
                value = m81074m().getValue();
            }
            return value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            synchronized (this.f87355c) {
                iHashCode = m81074m().hashCode();
            }
            return iHashCode;
        }

        /* JADX INFO: renamed from: m */
        Map.Entry m81074m() {
            return (Map.Entry) super.m81084f();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object value;
            synchronized (this.f87355c) {
                value = m81074m().setValue(obj);
            }
            return value;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class SynchronizedList<E> extends SynchronizedCollection<E> implements List<E> {
        SynchronizedList(List list, Object obj) {
            super(list, obj);
        }

        @Override // java.util.List
        public void add(int i3, Object obj) {
            synchronized (this.f87355c) {
                mo81072o().add(i3, obj);
            }
        }

        @Override // java.util.List
        public boolean addAll(int i3, Collection collection) {
            boolean zAddAll;
            synchronized (this.f87355c) {
                zAddAll = mo81072o().addAll(i3, collection);
            }
            return zAddAll;
        }

        @Override // java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f87355c) {
                zEquals = mo81072o().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.List
        public Object get(int i3) {
            Object obj;
            synchronized (this.f87355c) {
                obj = mo81072o().get(i3);
            }
            return obj;
        }

        @Override // java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode;
            synchronized (this.f87355c) {
                iHashCode = mo81072o().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int iIndexOf;
            synchronized (this.f87355c) {
                iIndexOf = mo81072o().indexOf(obj);
            }
            return iIndexOf;
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int iLastIndexOf;
            synchronized (this.f87355c) {
                iLastIndexOf = mo81072o().lastIndexOf(obj);
            }
            return iLastIndexOf;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return mo81072o().listIterator();
        }

        @Override // java.util.List
        public ListIterator listIterator(int i3) {
            return mo81072o().listIterator(i3);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List mo81081o() {
            return (List) super.mo81081o();
        }

        @Override // java.util.List
        public Object remove(int i3) {
            Object objRemove;
            synchronized (this.f87355c) {
                objRemove = mo81072o().remove(i3);
            }
            return objRemove;
        }

        @Override // java.util.List
        public Object set(int i3, Object obj) {
            Object obj2;
            synchronized (this.f87355c) {
                obj2 = mo81072o().set(i3, obj);
            }
            return obj2;
        }

        @Override // java.util.List
        public List subList(int i3, int i4) {
            List listM81056h;
            synchronized (this.f87355c) {
                listM81056h = Synchronized.m81056h(mo81072o().subList(i3, i4), this.f87355c);
            }
            return listM81056h;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class SynchronizedListMultimap<K, V> extends SynchronizedMultimap<K, V> implements ListMultimap<K, V> {
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public List mo80228v(Object obj) {
            List listMo80228v;
            synchronized (this.f87355c) {
                listMo80228v = mo81076m().mo80228v(obj);
            }
            return listMo80228v;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public List mo80227s(Object obj) {
            List listM81056h;
            synchronized (this.f87355c) {
                listM81056h = Synchronized.m81056h(mo81076m().mo80227s(obj), this.f87355c);
            }
            return listM81056h;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public ListMultimap mo81076m() {
            return (ListMultimap) super.mo81076m();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class SynchronizedMap<K, V> extends SynchronizedObject implements Map<K, V> {

        /* JADX INFO: renamed from: d */
        transient Set f87341d;

        /* JADX INFO: renamed from: f */
        transient Collection f87342f;

        /* JADX INFO: renamed from: g */
        transient Set f87343g;

        SynchronizedMap(Map map, Object obj) {
            super(map, obj);
        }

        @Override // java.util.Map
        public void clear() {
            synchronized (this.f87355c) {
                mo81079o().clear();
            }
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            boolean zContainsKey;
            synchronized (this.f87355c) {
                zContainsKey = mo81079o().containsKey(obj);
            }
            return zContainsKey;
        }

        public boolean containsValue(Object obj) {
            boolean zContainsValue;
            synchronized (this.f87355c) {
                zContainsValue = mo81079o().containsValue(obj);
            }
            return zContainsValue;
        }

        public Set entrySet() {
            Set set;
            synchronized (this.f87355c) {
                try {
                    if (this.f87343g == null) {
                        this.f87343g = Synchronized.m81061m(mo81079o().entrySet(), this.f87355c);
                    }
                    set = this.f87343g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f87355c) {
                zEquals = mo81079o().equals(obj);
            }
            return zEquals;
        }

        public Object get(Object obj) {
            Object obj2;
            synchronized (this.f87355c) {
                obj2 = mo81079o().get(obj);
            }
            return obj2;
        }

        @Override // java.util.Map
        public int hashCode() {
            int iHashCode;
            synchronized (this.f87355c) {
                iHashCode = mo81079o().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.f87355c) {
                zIsEmpty = mo81079o().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // java.util.Map
        public Set keySet() {
            Set set;
            synchronized (this.f87355c) {
                try {
                    if (this.f87341d == null) {
                        this.f87341d = Synchronized.m81061m(mo81079o().keySet(), this.f87355c);
                    }
                    set = this.f87341d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        /* JADX INFO: renamed from: m */
        Map mo81079o() {
            return (Map) super.m81084f();
        }

        @Override // java.util.Map
        public Object put(Object obj, Object obj2) {
            Object objPut;
            synchronized (this.f87355c) {
                objPut = mo81079o().put(obj, obj2);
            }
            return objPut;
        }

        @Override // java.util.Map
        public void putAll(Map map) {
            synchronized (this.f87355c) {
                mo81079o().putAll(map);
            }
        }

        @Override // java.util.Map
        public Object remove(Object obj) {
            Object objRemove;
            synchronized (this.f87355c) {
                objRemove = mo81079o().remove(obj);
            }
            return objRemove;
        }

        @Override // java.util.Map
        public int size() {
            int size;
            synchronized (this.f87355c) {
                size = mo81079o().size();
            }
            return size;
        }

        public Collection values() {
            Collection collection;
            synchronized (this.f87355c) {
                try {
                    if (this.f87342f == null) {
                        this.f87342f = Synchronized.m81055g(mo81079o().values(), this.f87355c);
                    }
                    collection = this.f87342f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class SynchronizedMultimap<K, V> extends SynchronizedObject implements Multimap<K, V> {

        /* JADX INFO: renamed from: d */
        transient Set f87344d;

        /* JADX INFO: renamed from: f */
        transient Collection f87345f;

        /* JADX INFO: renamed from: g */
        transient Collection f87346g;

        /* JADX INFO: renamed from: h */
        transient Map f87347h;

        /* JADX INFO: renamed from: a */
        public Collection mo80228v(Object obj) {
            Collection collectionMo80228v;
            synchronized (this.f87355c) {
                collectionMo80228v = mo81076m().mo80228v(obj);
            }
            return collectionMo80228v;
        }

        @Override // com.google.common.collect.Multimap
        /* JADX INFO: renamed from: b */
        public Collection mo79632b() {
            Collection collection;
            synchronized (this.f87355c) {
                try {
                    if (this.f87346g == null) {
                        this.f87346g = Synchronized.m81064p(mo81076m().mo79632b(), this.f87355c);
                    }
                    collection = this.f87346g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            synchronized (this.f87355c) {
                mo81076m().clear();
            }
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(Object obj) {
            boolean zContainsKey;
            synchronized (this.f87355c) {
                zContainsKey = mo81076m().containsKey(obj);
            }
            return zContainsKey;
        }

        @Override // com.google.common.collect.Multimap
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f87355c) {
                zEquals = mo81076m().equals(obj);
            }
            return zEquals;
        }

        /* JADX INFO: renamed from: get */
        public Collection mo80227s(Object obj) {
            Collection collectionM81064p;
            synchronized (this.f87355c) {
                collectionM81064p = Synchronized.m81064p(mo81076m().mo80227s(obj), this.f87355c);
            }
            return collectionM81064p;
        }

        @Override // com.google.common.collect.Multimap
        public int hashCode() {
            int iHashCode;
            synchronized (this.f87355c) {
                iHashCode = mo81076m().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Multimap
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.f87355c) {
                zIsEmpty = mo81076m().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // com.google.common.collect.Multimap
        public Set keySet() {
            Set set;
            synchronized (this.f87355c) {
                try {
                    if (this.f87344d == null) {
                        this.f87344d = Synchronized.m81065q(mo81076m().keySet(), this.f87355c);
                    }
                    set = this.f87344d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        /* JADX INFO: renamed from: m */
        Multimap mo81076m() {
            return (Multimap) super.m81084f();
        }

        @Override // com.google.common.collect.Multimap
        public boolean put(Object obj, Object obj2) {
            boolean zPut;
            synchronized (this.f87355c) {
                zPut = mo81076m().put(obj, obj2);
            }
            return zPut;
        }

        @Override // com.google.common.collect.Multimap
        public boolean remove(Object obj, Object obj2) {
            boolean zRemove;
            synchronized (this.f87355c) {
                zRemove = mo81076m().remove(obj, obj2);
            }
            return zRemove;
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            int size;
            synchronized (this.f87355c) {
                size = mo81076m().size();
            }
            return size;
        }

        @Override // com.google.common.collect.Multimap
        public Collection values() {
            Collection collection;
            synchronized (this.f87355c) {
                try {
                    if (this.f87345f == null) {
                        this.f87345f = Synchronized.m81055g(mo81076m().values(), this.f87355c);
                    }
                    collection = this.f87345f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.Multimap
        /* JADX INFO: renamed from: x */
        public Map mo79621x() {
            Map map;
            synchronized (this.f87355c) {
                try {
                    if (this.f87347h == null) {
                        this.f87347h = new SynchronizedAsMap(mo81076m().mo79621x(), this.f87355c);
                    }
                    map = this.f87347h;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return map;
        }

        @Override // com.google.common.collect.Multimap
        /* JADX INFO: renamed from: y */
        public boolean mo79693y(Object obj, Object obj2) {
            boolean zMo79693y;
            synchronized (this.f87355c) {
                zMo79693y = mo81076m().mo79693y(obj, obj2);
            }
            return zMo79693y;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class SynchronizedMultiset<E> extends SynchronizedCollection<E> implements Multiset<E> {

        /* JADX INFO: renamed from: d */
        transient Set f87348d;

        /* JADX INFO: renamed from: f */
        transient Set f87349f;

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: R1 */
        public int mo79679R1(Object obj) {
            int iMo79679R1;
            synchronized (this.f87355c) {
                iMo79679R1 = mo81072o().mo79679R1(obj);
            }
            return iMo79679R1;
        }

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: X0 */
        public int mo79680X0(Object obj, int i3) {
            int iMo79680X0;
            synchronized (this.f87355c) {
                iMo79680X0 = mo81072o().mo79680X0(obj, i3);
            }
            return iMo79680X0;
        }

        @Override // com.google.common.collect.Multiset
        public Set entrySet() {
            Set set;
            synchronized (this.f87355c) {
                try {
                    if (this.f87349f == null) {
                        this.f87349f = Synchronized.m81065q(mo81072o().entrySet(), this.f87355c);
                    }
                    set = this.f87349f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Collection, com.google.common.collect.Multiset
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f87355c) {
                zEquals = mo81072o().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Collection, com.google.common.collect.Multiset
        public int hashCode() {
            int iHashCode;
            synchronized (this.f87355c) {
                iHashCode = mo81072o().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: i */
        public Set mo79697i() {
            Set set;
            synchronized (this.f87355c) {
                try {
                    if (this.f87348d == null) {
                        this.f87348d = Synchronized.m81065q(mo81072o().mo79697i(), this.f87355c);
                    }
                    set = this.f87348d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Multiset mo81081o() {
            return (Multiset) super.mo81081o();
        }

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: q */
        public int mo79686q(Object obj, int i3) {
            int iMo79686q;
            synchronized (this.f87355c) {
                iMo79686q = mo81072o().mo79686q(obj, i3);
            }
            return iMo79686q;
        }

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: r0 */
        public boolean mo79687r0(Object obj, int i3, int i4) {
            boolean zMo79687r0;
            synchronized (this.f87355c) {
                zMo79687r0 = mo81072o().mo79687r0(obj, i3, i4);
            }
            return zMo79687r0;
        }

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: w1 */
        public int mo79688w1(Object obj, int i3) {
            int iMo79688w1;
            synchronized (this.f87355c) {
                iMo79688w1 = mo81072o().mo79688w1(obj, i3);
            }
            return iMo79688w1;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @GwtIncompatible
    @VisibleForTesting
    static class SynchronizedNavigableMap<K, V> extends SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {

        /* JADX INFO: renamed from: h */
        transient NavigableSet f87350h;

        /* JADX INFO: renamed from: i */
        transient NavigableMap f87351i;

        /* JADX INFO: renamed from: j */
        transient NavigableSet f87352j;

        SynchronizedNavigableMap(NavigableMap navigableMap, Object obj) {
            super(navigableMap, obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryM81060l;
            synchronized (this.f87355c) {
                entryM81060l = Synchronized.m81060l(mo81069m().ceilingEntry(obj), this.f87355c);
            }
            return entryM81060l;
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            Object objCeilingKey;
            synchronized (this.f87355c) {
                objCeilingKey = mo81069m().ceilingKey(obj);
            }
            return objCeilingKey;
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            synchronized (this.f87355c) {
                try {
                    NavigableSet navigableSet = this.f87350h;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet navigableSetM81059k = Synchronized.m81059k(mo81069m().descendingKeySet(), this.f87355c);
                    this.f87350h = navigableSetM81059k;
                    return navigableSetM81059k;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            synchronized (this.f87355c) {
                try {
                    NavigableMap navigableMap = this.f87351i;
                    if (navigableMap != null) {
                        return navigableMap;
                    }
                    NavigableMap navigableMapM81058j = Synchronized.m81058j(mo81069m().descendingMap(), this.f87355c);
                    this.f87351i = navigableMapM81058j;
                    return navigableMapM81058j;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            Map.Entry entryM81060l;
            synchronized (this.f87355c) {
                entryM81060l = Synchronized.m81060l(mo81069m().firstEntry(), this.f87355c);
            }
            return entryM81060l;
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            Map.Entry entryM81060l;
            synchronized (this.f87355c) {
                entryM81060l = Synchronized.m81060l(mo81069m().floorEntry(obj), this.f87355c);
            }
            return entryM81060l;
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            Object objFloorKey;
            synchronized (this.f87355c) {
                objFloorKey = mo81069m().floorKey(obj);
            }
            return objFloorKey;
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z2) {
            NavigableMap navigableMapM81058j;
            synchronized (this.f87355c) {
                navigableMapM81058j = Synchronized.m81058j(mo81069m().headMap(obj, z2), this.f87355c);
            }
            return navigableMapM81058j;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            Map.Entry entryM81060l;
            synchronized (this.f87355c) {
                entryM81060l = Synchronized.m81060l(mo81069m().higherEntry(obj), this.f87355c);
            }
            return entryM81060l;
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            Object objHigherKey;
            synchronized (this.f87355c) {
                objHigherKey = mo81069m().higherKey(obj);
            }
            return objHigherKey;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            Map.Entry entryM81060l;
            synchronized (this.f87355c) {
                entryM81060l = Synchronized.m81060l(mo81069m().lastEntry(), this.f87355c);
            }
            return entryM81060l;
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            Map.Entry entryM81060l;
            synchronized (this.f87355c) {
                entryM81060l = Synchronized.m81060l(mo81069m().lowerEntry(obj), this.f87355c);
            }
            return entryM81060l;
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            Object objLowerKey;
            synchronized (this.f87355c) {
                objLowerKey = mo81069m().lowerKey(obj);
            }
            return objLowerKey;
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            synchronized (this.f87355c) {
                try {
                    NavigableSet navigableSet = this.f87352j;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet navigableSetM81059k = Synchronized.m81059k(mo81069m().navigableKeySet(), this.f87355c);
                    this.f87352j = navigableSetM81059k;
                    return navigableSetM81059k;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap mo81079o() {
            return (NavigableMap) super.mo81079o();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            Map.Entry entryM81060l;
            synchronized (this.f87355c) {
                entryM81060l = Synchronized.m81060l(mo81069m().pollFirstEntry(), this.f87355c);
            }
            return entryM81060l;
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            Map.Entry entryM81060l;
            synchronized (this.f87355c) {
                entryM81060l = Synchronized.m81060l(mo81069m().pollLastEntry(), this.f87355c);
            }
            return entryM81060l;
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
            NavigableMap navigableMapM81058j;
            synchronized (this.f87355c) {
                navigableMapM81058j = Synchronized.m81058j(mo81069m().subMap(obj, z2, obj2, z3), this.f87355c);
            }
            return navigableMapM81058j;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z2) {
            NavigableMap navigableMapM81058j;
            synchronized (this.f87355c) {
                navigableMapM81058j = Synchronized.m81058j(mo81069m().tailMap(obj, z2), this.f87355c);
            }
            return navigableMapM81058j;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @GwtIncompatible
    @VisibleForTesting
    static class SynchronizedNavigableSet<E> extends SynchronizedSortedSet<E> implements NavigableSet<E> {

        /* JADX INFO: renamed from: d */
        transient NavigableSet f87353d;

        SynchronizedNavigableSet(NavigableSet navigableSet, Object obj) {
            super(navigableSet, obj);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            Object objCeiling;
            synchronized (this.f87355c) {
                objCeiling = mo81072o().ceiling(obj);
            }
            return objCeiling;
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return mo81072o().descendingIterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            synchronized (this.f87355c) {
                try {
                    NavigableSet navigableSet = this.f87353d;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet navigableSetM81059k = Synchronized.m81059k(mo81072o().descendingSet(), this.f87355c);
                    this.f87353d = navigableSetM81059k;
                    return navigableSetM81059k;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            Object objFloor;
            synchronized (this.f87355c) {
                objFloor = mo81072o().floor(obj);
            }
            return objFloor;
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z2) {
            NavigableSet navigableSetM81059k;
            synchronized (this.f87355c) {
                navigableSetM81059k = Synchronized.m81059k(mo81072o().headSet(obj, z2), this.f87355c);
            }
            return navigableSetM81059k;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            Object objHigher;
            synchronized (this.f87355c) {
                objHigher = mo81072o().higher(obj);
            }
            return objHigher;
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            Object objLower;
            synchronized (this.f87355c) {
                objLower = mo81072o().lower(obj);
            }
            return objLower;
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            Object objPollFirst;
            synchronized (this.f87355c) {
                objPollFirst = mo81072o().pollFirst();
            }
            return objPollFirst;
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            Object objPollLast;
            synchronized (this.f87355c) {
                objPollLast = mo81072o().pollLast();
            }
            return objPollLast;
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
            NavigableSet navigableSetM81059k;
            synchronized (this.f87355c) {
                navigableSetM81059k = Synchronized.m81059k(mo81072o().subSet(obj, z2, obj2, z3), this.f87355c);
            }
            return navigableSetM81059k;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z2) {
            NavigableSet navigableSetM81059k;
            synchronized (this.f87355c) {
                navigableSetM81059k = Synchronized.m81059k(mo81072o().tailSet(obj, z2), this.f87355c);
            }
            return navigableSetM81059k;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet mo81081o() {
            return (NavigableSet) super.mo81081o();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class SynchronizedObject implements Serializable {

        /* JADX INFO: renamed from: b */
        final Object f87354b;

        /* JADX INFO: renamed from: c */
        final Object f87355c;

        SynchronizedObject(Object obj, Object obj2) {
            this.f87354b = Preconditions.m79303q(obj);
            this.f87355c = obj2 == null ? this : obj2;
        }

        /* JADX INFO: renamed from: f */
        Object m81084f() {
            return this.f87354b;
        }

        public String toString() {
            String string;
            synchronized (this.f87355c) {
                string = this.f87354b.toString();
            }
            return string;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
        @Override // java.util.Queue
        public Object element() {
            Object objElement;
            synchronized (this.f87355c) {
                objElement = mo81081o().element();
            }
            return objElement;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Queue mo81081o() {
            return (Queue) super.mo81081o();
        }

        @Override // java.util.Queue
        public boolean offer(Object obj) {
            boolean zOffer;
            synchronized (this.f87355c) {
                zOffer = mo81081o().offer(obj);
            }
            return zOffer;
        }

        @Override // java.util.Queue
        public Object peek() {
            Object objPeek;
            synchronized (this.f87355c) {
                objPeek = mo81081o().peek();
            }
            return objPeek;
        }

        @Override // java.util.Queue
        public Object poll() {
            Object objPoll;
            synchronized (this.f87355c) {
                objPoll = mo81081o().poll();
            }
            return objPoll;
        }

        @Override // java.util.Queue
        public Object remove() {
            Object objRemove;
            synchronized (this.f87355c) {
                objRemove = mo81081o().remove();
            }
            return objRemove;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class SynchronizedRandomAccessList<E> extends SynchronizedList<E> implements RandomAccess {
        SynchronizedRandomAccessList(List list, Object obj) {
            super(list, obj);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class SynchronizedSet<E> extends SynchronizedCollection<E> implements Set<E> {
        SynchronizedSet(Set set, Object obj) {
            super(set, obj);
        }

        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.f87355c) {
                zEquals = mo81081o().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int iHashCode;
            synchronized (this.f87355c) {
                iHashCode = mo81081o().hashCode();
            }
            return iHashCode;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Set mo81081o() {
            return (Set) super.mo81081o();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class SynchronizedSetMultimap<K, V> extends SynchronizedMultimap<K, V> implements SetMultimap<K, V> {

        /* JADX INFO: renamed from: i */
        transient Set f87356i;

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public Set mo80228v(Object obj) {
            Set setMo80228v;
            synchronized (this.f87355c) {
                setMo80228v = mo81076m().mo80228v(obj);
            }
            return setMo80228v;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: b */
        public Set mo79632b() {
            Set set;
            synchronized (this.f87355c) {
                try {
                    if (this.f87356i == null) {
                        this.f87356i = Synchronized.m81061m(mo81076m().mo79632b(), this.f87355c);
                    }
                    set = this.f87356i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public Set mo80227s(Object obj) {
            Set setM81061m;
            synchronized (this.f87355c) {
                setM81061m = Synchronized.m81061m(mo81076m().mo80227s(obj), this.f87355c);
            }
            return setM81061m;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public SetMultimap mo81076m() {
            return (SetMultimap) super.mo81076m();
        }
    }

    static class SynchronizedSortedMap<K, V> extends SynchronizedMap<K, V> implements SortedMap<K, V> {
        SynchronizedSortedMap(SortedMap sortedMap, Object obj) {
            super(sortedMap, obj);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            Comparator<? super K> comparator;
            synchronized (this.f87355c) {
                comparator = mo81079o().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            Object objFirstKey;
            synchronized (this.f87355c) {
                objFirstKey = mo81079o().firstKey();
            }
            return objFirstKey;
        }

        public SortedMap headMap(Object obj) {
            SortedMap sortedMapM81062n;
            synchronized (this.f87355c) {
                sortedMapM81062n = Synchronized.m81062n(mo81079o().headMap(obj), this.f87355c);
            }
            return sortedMapM81062n;
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            Object objLastKey;
            synchronized (this.f87355c) {
                objLastKey = mo81079o().lastKey();
            }
            return objLastKey;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedMap
        /* JADX INFO: renamed from: o */
        public SortedMap mo81079o() {
            return (SortedMap) super.mo81079o();
        }

        public SortedMap subMap(Object obj, Object obj2) {
            SortedMap sortedMapM81062n;
            synchronized (this.f87355c) {
                sortedMapM81062n = Synchronized.m81062n(mo81079o().subMap(obj, obj2), this.f87355c);
            }
            return sortedMapM81062n;
        }

        public SortedMap tailMap(Object obj) {
            SortedMap sortedMapM81062n;
            synchronized (this.f87355c) {
                sortedMapM81062n = Synchronized.m81062n(mo81079o().tailMap(obj), this.f87355c);
            }
            return sortedMapM81062n;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class SynchronizedSortedSet<E> extends SynchronizedSet<E> implements SortedSet<E> {
        SynchronizedSortedSet(SortedSet sortedSet, Object obj) {
            super(sortedSet, obj);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            Comparator<? super E> comparator;
            synchronized (this.f87355c) {
                comparator = mo81081o().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedSet
        public Object first() {
            Object objFirst;
            synchronized (this.f87355c) {
                objFirst = mo81081o().first();
            }
            return objFirst;
        }

        public SortedSet headSet(Object obj) {
            SortedSet sortedSetM81063o;
            synchronized (this.f87355c) {
                sortedSetM81063o = Synchronized.m81063o(mo81081o().headSet(obj), this.f87355c);
            }
            return sortedSetM81063o;
        }

        @Override // java.util.SortedSet
        public Object last() {
            Object objLast;
            synchronized (this.f87355c) {
                objLast = mo81081o().last();
            }
            return objLast;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedSet
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public SortedSet mo81081o() {
            return (SortedSet) super.mo81081o();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            SortedSet sortedSetM81063o;
            synchronized (this.f87355c) {
                sortedSetM81063o = Synchronized.m81063o(mo81081o().subSet(obj, obj2), this.f87355c);
            }
            return sortedSetM81063o;
        }

        public SortedSet tailSet(Object obj) {
            SortedSet sortedSetM81063o;
            synchronized (this.f87355c) {
                sortedSetM81063o = Synchronized.m81063o(mo81081o().tailSet(obj), this.f87355c);
            }
            return sortedSetM81063o;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class SynchronizedSortedSetMultimap<K, V> extends SynchronizedSetMultimap<K, V> implements SortedSetMultimap<K, V> {
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public SortedSet mo80228v(Object obj) {
            SortedSet sortedSetMo80228v;
            synchronized (this.f87355c) {
                sortedSetMo80228v = mo81076m().mo80228v(obj);
            }
            return sortedSetMo80228v;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public SortedSet mo80227s(Object obj) {
            SortedSet sortedSetM81063o;
            synchronized (this.f87355c) {
                sortedSetM81063o = Synchronized.m81063o(mo81076m().mo80227s(obj), this.f87355c);
            }
            return sortedSetM81063o;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public SortedSetMultimap mo81076m() {
            return (SortedSetMultimap) super.mo81076m();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class SynchronizedTable<R, C, V> extends SynchronizedObject implements Table<R, C, V> {
        @Override // com.google.common.collect.Table
        public void clear() {
            synchronized (this.f87355c) {
                m81087m().clear();
            }
        }

        @Override // com.google.common.collect.Table
        public boolean containsValue(Object obj) {
            boolean zContainsValue;
            synchronized (this.f87355c) {
                zContainsValue = m81087m().containsValue(obj);
            }
            return zContainsValue;
        }

        @Override // com.google.common.collect.Table
        /* JADX INFO: renamed from: d */
        public Map mo79740d() {
            Map mapM81057i;
            synchronized (this.f87355c) {
                mapM81057i = Synchronized.m81057i(Maps.m80676R(m81087m().mo79740d(), new Function<Map<C, V>, Map<C, V>>() { // from class: com.google.common.collect.Synchronized.SynchronizedTable.1
                    @Override // com.google.common.base.Function
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Map apply(Map map) {
                        return Synchronized.m81057i(map, SynchronizedTable.this.f87355c);
                    }
                }), this.f87355c);
            }
            return mapM81057i;
        }

        @Override // com.google.common.collect.Table
        public boolean equals(Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            synchronized (this.f87355c) {
                zEquals = m81087m().equals(obj);
            }
            return zEquals;
        }

        @Override // com.google.common.collect.Table
        /* JADX INFO: renamed from: g */
        public Map mo79741g() {
            Map mapM81057i;
            synchronized (this.f87355c) {
                mapM81057i = Synchronized.m81057i(Maps.m80676R(m81087m().mo79741g(), new Function<Map<R, V>, Map<R, V>>() { // from class: com.google.common.collect.Synchronized.SynchronizedTable.2
                    @Override // com.google.common.base.Function
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Map apply(Map map) {
                        return Synchronized.m81057i(map, SynchronizedTable.this.f87355c);
                    }
                }), this.f87355c);
            }
            return mapM81057i;
        }

        @Override // com.google.common.collect.Table
        public int hashCode() {
            int iHashCode;
            synchronized (this.f87355c) {
                iHashCode = m81087m().hashCode();
            }
            return iHashCode;
        }

        /* JADX INFO: renamed from: m */
        Table m81087m() {
            return (Table) super.m81084f();
        }

        @Override // com.google.common.collect.Table
        public int size() {
            int size;
            synchronized (this.f87355c) {
                size = m81087m().size();
            }
            return size;
        }

        @Override // com.google.common.collect.Table
        public Collection values() {
            Collection collectionM81055g;
            synchronized (this.f87355c) {
                collectionM81055g = Synchronized.m81055g(m81087m().values(), this.f87355c);
            }
            return collectionM81055g;
        }

        @Override // com.google.common.collect.Table
        /* JADX INFO: renamed from: w */
        public Set mo79726w() {
            Set setM81061m;
            synchronized (this.f87355c) {
                setM81061m = Synchronized.m81061m(m81087m().mo79726w(), this.f87355c);
            }
            return setM81061m;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static Collection m81055g(Collection collection, Object obj) {
        return new SynchronizedCollection(collection, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static List m81056h(List list, Object obj) {
        return list instanceof RandomAccess ? new SynchronizedRandomAccessList(list, obj) : new SynchronizedList(list, obj);
    }

    /* JADX INFO: renamed from: i */
    static Map m81057i(Map map, Object obj) {
        return new SynchronizedMap(map, obj);
    }

    /* JADX INFO: renamed from: j */
    static NavigableMap m81058j(NavigableMap navigableMap, Object obj) {
        return new SynchronizedNavigableMap(navigableMap, obj);
    }

    /* JADX INFO: renamed from: k */
    static NavigableSet m81059k(NavigableSet navigableSet, Object obj) {
        return new SynchronizedNavigableSet(navigableSet, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static Map.Entry m81060l(Map.Entry entry, Object obj) {
        if (entry == null) {
            return null;
        }
        return new SynchronizedEntry(entry, obj);
    }

    /* JADX INFO: renamed from: m */
    static Set m81061m(Set set, Object obj) {
        return new SynchronizedSet(set, obj);
    }

    /* JADX INFO: renamed from: n */
    static SortedMap m81062n(SortedMap sortedMap, Object obj) {
        return new SynchronizedSortedMap(sortedMap, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static SortedSet m81063o(SortedSet sortedSet, Object obj) {
        return new SynchronizedSortedSet(sortedSet, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static Collection m81064p(Collection collection, Object obj) {
        if (collection instanceof SortedSet) {
            return m81063o((SortedSet) collection, obj);
        }
        if (collection instanceof Set) {
            return m81061m((Set) collection, obj);
        }
        return collection instanceof List ? m81056h((List) collection, obj) : m81055g(collection, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static Set m81065q(Set set, Object obj) {
        return set instanceof SortedSet ? m81063o((SortedSet) set, obj) : m81061m(set, obj);
    }
}
