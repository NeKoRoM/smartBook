package com.yandex.mobile.ads.impl;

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
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractC22155o<K, V> extends AbstractC22282q<K, V> implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;

    /* JADX INFO: renamed from: e */
    private transient Map<K, Collection<V>> f156066e;

    /* JADX INFO: renamed from: f */
    private transient int f156067f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$a */
    class a extends rp0<K, Collection<V>> {

        /* JADX INFO: renamed from: d */
        final transient Map<K, Collection<V>> f156068d;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes11.dex */
        class C28397a extends op0<K, Collection<V>> {
            C28397a() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(@CheckForNull Object obj) {
                Set<Map.Entry<K, Collection<V>>> setEntrySet = a.this.f156068d.entrySet();
                setEntrySet.getClass();
                try {
                    return setEntrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public final Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return a.this.new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean remove(@CheckForNull Object obj) {
                Object objRemove;
                Set<Map.Entry<K, Collection<V>>> setEntrySet = a.this.f156068d.entrySet();
                setEntrySet.getClass();
                try {
                    if (!setEntrySet.contains(obj)) {
                        return false;
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    Objects.requireNonNull(entry);
                    AbstractC22155o abstractC22155o = AbstractC22155o.this;
                    Object key = entry.getKey();
                    Map map = abstractC22155o.f156066e;
                    map.getClass();
                    try {
                        objRemove = map.remove(key);
                    } catch (ClassCastException | NullPointerException unused) {
                        objRemove = null;
                    }
                    Collection collection = (Collection) objRemove;
                    if (collection == null) {
                        return true;
                    }
                    int size = collection.size();
                    collection.clear();
                    abstractC22155o.f156067f -= size;
                    return true;
                } catch (ClassCastException | NullPointerException unused2) {
                    return false;
                }
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$a$b */
        /* JADX INFO: loaded from: classes12.dex */
        class b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: b */
            final Iterator<Map.Entry<K, Collection<V>>> f156071b;

            /* JADX INFO: renamed from: c */
            @CheckForNull
            Collection<V> f156072c;

            b() {
                this.f156071b = a.this.f156068d.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f156071b.hasNext();
            }

            @Override // java.util.Iterator
            public final Object next() {
                Map.Entry<K, Collection<V>> next = this.f156071b.next();
                this.f156072c = next.getValue();
                return a.this.m139309a(next);
            }

            @Override // java.util.Iterator
            public final void remove() {
                if (!(this.f156072c != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.f156071b.remove();
                AbstractC22155o.this.f156067f -= this.f156072c.size();
                this.f156072c.clear();
                this.f156072c = null;
            }
        }

        a(Map<K, Collection<V>> map) {
            this.f156068d = map;
        }

        /* JADX INFO: renamed from: a */
        final Map.Entry<K, Collection<V>> m139309a(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            AbstractC22155o abstractC22155o = AbstractC22155o.this;
            Collection<V> value = entry.getValue();
            AbstractC22031m abstractC22031m = (AbstractC22031m) abstractC22155o;
            abstractC22031m.getClass();
            List list = (List) value;
            return new xf0(key, list instanceof RandomAccess ? new f(abstractC22031m, key, list, null) : new j(key, list, null));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final void clear() {
            Map<K, Collection<V>> map = this.f156068d;
            AbstractC22155o abstractC22155o = AbstractC22155o.this;
            if (map == abstractC22155o.f156066e) {
                abstractC22155o.m139305d();
                return;
            }
            b bVar = new b();
            while (bVar.hasNext()) {
                bVar.next();
                bVar.remove();
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(@CheckForNull Object obj) {
            Map<K, Collection<V>> map = this.f156068d;
            map.getClass();
            try {
                return map.containsKey(obj);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean equals(@CheckForNull Object obj) {
            return this == obj || this.f156068d.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public final Object get(@CheckForNull Object obj) {
            Collection<V> collection;
            Map<K, Collection<V>> map = this.f156068d;
            map.getClass();
            try {
                collection = map.get(obj);
            } catch (ClassCastException | NullPointerException unused) {
                collection = null;
            }
            Collection<V> collection2 = collection;
            if (collection2 == null) {
                return null;
            }
            AbstractC22031m abstractC22031m = (AbstractC22031m) AbstractC22155o.this;
            abstractC22031m.getClass();
            List list = (List) collection2;
            return list instanceof RandomAccess ? new f(abstractC22031m, obj, list, null) : new j(obj, list, null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int hashCode() {
            return this.f156068d.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC22155o.this.m139932b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @CheckForNull
        public final Object remove(@CheckForNull Object obj) {
            Collection<V> collectionRemove = this.f156068d.remove(obj);
            if (collectionRemove == null) {
                return null;
            }
            List<V> list = ((wy0) AbstractC22155o.this).f160695g.get();
            list.addAll(collectionRemove);
            AbstractC22155o.this.f156067f -= collectionRemove.size();
            collectionRemove.clear();
            return list;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final int size() {
            return this.f156068d.size();
        }

        @Override // java.util.AbstractMap
        public final String toString() {
            return this.f156068d.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$b */
    /* JADX INFO: loaded from: classes11.dex */
    abstract class b<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b */
        final Iterator<Map.Entry<K, Collection<V>>> f156074b;

        /* JADX INFO: renamed from: c */
        @CheckForNull
        K f156075c = null;

        /* JADX INFO: renamed from: d */
        @CheckForNull
        Collection<V> f156076d = null;

        /* JADX INFO: renamed from: e */
        Iterator<V> f156077e = xl0.INSTANCE;

        b() {
            this.f156074b = AbstractC22155o.this.f156066e.entrySet().iterator();
        }

        /* JADX INFO: renamed from: a */
        abstract T mo139005a(K k3, V v2);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f156074b.hasNext() || this.f156077e.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.f156077e.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f156074b.next();
                this.f156075c = next.getKey();
                Collection<V> value = next.getValue();
                this.f156076d = value;
                this.f156077e = value.iterator();
            }
            return mo139005a(this.f156075c, this.f156077e.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            this.f156077e.remove();
            Collection<V> collection = this.f156076d;
            Objects.requireNonNull(collection);
            if (collection.isEmpty()) {
                this.f156074b.remove();
            }
            AbstractC22155o.this.f156067f--;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$c */
    /* JADX INFO: loaded from: classes7.dex */
    private class c extends pp0<K, Collection<V>> {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$c$a */
        final class a implements Iterator<K> {

            /* JADX INFO: renamed from: b */
            @CheckForNull
            Map.Entry<K, Collection<V>> f156080b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Iterator f156081c;

            a(Iterator it) {
                this.f156081c = it;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.f156081c.hasNext();
            }

            @Override // java.util.Iterator
            public final K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f156081c.next();
                this.f156080b = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public final void remove() {
                Map.Entry<K, Collection<V>> entry = this.f156080b;
                if (!(entry != null)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                Collection<V> value = entry.getValue();
                this.f156081c.remove();
                AbstractC22155o.this.f156067f -= value.size();
                value.clear();
                this.f156080b = null;
            }
        }

        c(Map<K, Collection<V>> map) {
            super(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            Iterator<K> it = iterator();
            while (true) {
                a aVar = (a) it;
                if (!aVar.hasNext()) {
                    return;
                }
                aVar.next();
                aVar.remove();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(Collection<?> collection) {
            return this.f156820b.keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final boolean equals(@CheckForNull Object obj) {
            return this == obj || this.f156820b.keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public final int hashCode() {
            return this.f156820b.keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new a(this.f156820b.entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(@CheckForNull Object obj) {
            Collection collection = (Collection) this.f156820b.remove(obj);
            if (collection != null) {
                int size = collection.size();
                collection.clear();
                AbstractC22155o.this.f156067f -= size;
                if (size > 0) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$d */
    /* JADX INFO: loaded from: classes6.dex */
    class d extends AbstractC22155o<K, V>.g implements NavigableMap<K, Collection<V>> {
        d(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.g
        /* JADX INFO: renamed from: a */
        final SortedSet mo139310a() {
            return new e(mo139311b());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.g
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final NavigableMap<K, Collection<V>> mo139311b() {
            return (NavigableMap) ((SortedMap) this.f156068d);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, Collection<V>> ceilingEntry(K k3) {
            Map.Entry<K, Collection<V>> entryCeilingEntry = mo139311b().ceilingEntry(k3);
            if (entryCeilingEntry == null) {
                return null;
            }
            return m139309a(entryCeilingEntry);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final K ceilingKey(K k3) {
            return mo139311b().ceilingKey(k3);
        }

        @Override // java.util.NavigableMap
        public final NavigableSet<K> descendingKeySet() {
            return ((d) descendingMap()).navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> descendingMap() {
            return new d(mo139311b().descendingMap());
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> entryFirstEntry = mo139311b().firstEntry();
            if (entryFirstEntry == null) {
                return null;
            }
            return m139309a(entryFirstEntry);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, Collection<V>> floorEntry(K k3) {
            Map.Entry<K, Collection<V>> entryFloorEntry = mo139311b().floorEntry(k3);
            if (entryFloorEntry == null) {
                return null;
            }
            return m139309a(entryFloorEntry);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final K floorKey(K k3) {
            return mo139311b().floorKey(k3);
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> headMap(K k3, boolean z2) {
            return new d(mo139311b().headMap(k3, z2));
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.g, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, Collection<V>> higherEntry(K k3) {
            Map.Entry<K, Collection<V>> entryHigherEntry = mo139311b().higherEntry(k3);
            if (entryHigherEntry == null) {
                return null;
            }
            return m139309a(entryHigherEntry);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final K higherKey(K k3) {
            return mo139311b().higherKey(k3);
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.g, com.yandex.mobile.ads.impl.AbstractC22155o.a, java.util.AbstractMap, java.util.Map
        public final Set keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.g, com.yandex.mobile.ads.impl.AbstractC22155o.a, java.util.AbstractMap, java.util.Map
        public final SortedSet keySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> entryLastEntry = mo139311b().lastEntry();
            if (entryLastEntry == null) {
                return null;
            }
            return m139309a(entryLastEntry);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, Collection<V>> lowerEntry(K k3) {
            Map.Entry<K, Collection<V>> entryLowerEntry = mo139311b().lowerEntry(k3);
            if (entryLowerEntry == null) {
                return null;
            }
            return m139309a(entryLowerEntry);
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final K lowerKey(K k3) {
            return mo139311b().lowerKey(k3);
        }

        @Override // java.util.NavigableMap
        public final NavigableSet<K> navigableKeySet() {
            return (NavigableSet) super.keySet();
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, Collection<V>> pollFirstEntry() {
            Iterator<Map.Entry<K, Collection<V>>> it = entrySet().iterator();
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            List<V> list = ((wy0) AbstractC22155o.this).f160695g.get();
            list.addAll(next.getValue());
            it.remove();
            K key = next.getKey();
            ((AbstractC22031m) AbstractC22155o.this).getClass();
            return new xf0(key, Collections.unmodifiableList(list));
        }

        @Override // java.util.NavigableMap
        @CheckForNull
        public final Map.Entry<K, Collection<V>> pollLastEntry() {
            Iterator<Map.Entry<K, V>> it = ((rp0) descendingMap()).entrySet().iterator();
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, V> next = it.next();
            List<V> list = ((wy0) AbstractC22155o.this).f160695g.get();
            list.addAll((Collection) next.getValue());
            it.remove();
            K key = next.getKey();
            ((AbstractC22031m) AbstractC22155o.this).getClass();
            return new xf0(key, Collections.unmodifiableList(list));
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> subMap(K k3, boolean z2, K k4, boolean z3) {
            return new d(mo139311b().subMap(k3, z2, k4, z3));
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.g, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap
        public final NavigableMap<K, Collection<V>> tailMap(K k3, boolean z2) {
            return new d(mo139311b().tailMap(k3, z2));
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.g, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$e */
    /* JADX INFO: loaded from: classes12.dex */
    class e extends AbstractC22155o<K, V>.h implements NavigableSet<K> {
        e(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final NavigableMap<K, Collection<V>> mo139313b() {
            return (NavigableMap) ((SortedMap) this.f156820b);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public final K ceiling(K k3) {
            return mo139313b().ceilingKey(k3);
        }

        @Override // java.util.NavigableSet
        public final Iterator<K> descendingIterator() {
            return ((c) descendingSet()).iterator();
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> descendingSet() {
            return new e(mo139313b().descendingMap());
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public final K floor(K k3) {
            return mo139313b().floorKey(k3);
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> headSet(K k3, boolean z2) {
            return new e(mo139313b().headMap(k3, z2));
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.h, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public final K higher(K k3) {
            return mo139313b().higherKey(k3);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public final K lower(K k3) {
            return mo139313b().lowerKey(k3);
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public final K pollFirst() {
            c.a aVar = (c.a) iterator();
            if (!aVar.hasNext()) {
                return null;
            }
            K k3 = (K) aVar.next();
            aVar.remove();
            return k3;
        }

        @Override // java.util.NavigableSet
        @CheckForNull
        public final K pollLast() {
            c.a aVar = (c.a) ((c) descendingSet()).iterator();
            if (!aVar.hasNext()) {
                return null;
            }
            K k3 = (K) aVar.next();
            aVar.remove();
            return k3;
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> subSet(K k3, boolean z2, K k4, boolean z3) {
            return new e(mo139313b().subMap(k3, z2, k4, z3));
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.h, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // java.util.NavigableSet
        public final NavigableSet<K> tailSet(K k3, boolean z2) {
            return new e(mo139313b().tailMap(k3, z2));
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.h, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$f */
    /* JADX INFO: loaded from: classes3.dex */
    private class f extends AbstractC22155o<K, V>.j implements RandomAccess {
        f(AbstractC22155o abstractC22155o, K k3, List<V> list, @CheckForNull AbstractC22155o<K, V>.i iVar) {
            super(k3, list, iVar);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$g */
    /* JADX INFO: loaded from: classes14.dex */
    private class g extends AbstractC22155o<K, V>.a implements SortedMap<K, Collection<V>> {

        /* JADX INFO: renamed from: f */
        @CheckForNull
        SortedSet<K> f156085f;

        g(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        /* JADX INFO: renamed from: a */
        SortedSet<K> mo139310a() {
            return new h(mo139311b());
        }

        /* JADX INFO: renamed from: b */
        SortedMap<K, Collection<V>> mo139311b() {
            return (SortedMap) this.f156068d;
        }

        @Override // java.util.SortedMap
        @CheckForNull
        public final Comparator<? super K> comparator() {
            return mo139311b().comparator();
        }

        @Override // java.util.SortedMap
        public final K firstKey() {
            return mo139311b().firstKey();
        }

        public SortedMap<K, Collection<V>> headMap(K k3) {
            return new g(mo139311b().headMap(k3));
        }

        @Override // com.yandex.mobile.ads.impl.AbstractC22155o.a, java.util.AbstractMap, java.util.Map
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f156085f;
            if (sortedSet != null) {
                return sortedSet;
            }
            SortedSet<K> sortedSetMo139310a = mo139310a();
            this.f156085f = sortedSetMo139310a;
            return sortedSetMo139310a;
        }

        @Override // java.util.SortedMap
        public final K lastKey() {
            return mo139311b().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k3, K k4) {
            return new g(mo139311b().subMap(k3, k4));
        }

        public SortedMap<K, Collection<V>> tailMap(K k3) {
            return new g(mo139311b().tailMap(k3));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$h */
    /* JADX INFO: loaded from: classes11.dex */
    private class h extends AbstractC22155o<K, V>.c implements SortedSet<K> {
        h(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
        }

        /* JADX INFO: renamed from: b */
        SortedMap<K, Collection<V>> mo139313b() {
            return (SortedMap) this.f156820b;
        }

        @Override // java.util.SortedSet
        @CheckForNull
        public final Comparator<? super K> comparator() {
            return mo139313b().comparator();
        }

        @Override // java.util.SortedSet
        public final K first() {
            return mo139313b().firstKey();
        }

        public SortedSet<K> headSet(K k3) {
            return new h(mo139313b().headMap(k3));
        }

        @Override // java.util.SortedSet
        public final K last() {
            return mo139313b().lastKey();
        }

        public SortedSet<K> subSet(K k3, K k4) {
            return new h(mo139313b().subMap(k3, k4));
        }

        public SortedSet<K> tailSet(K k3) {
            return new h(mo139313b().tailMap(k3));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$i */
    /* JADX INFO: loaded from: classes8.dex */
    class i extends AbstractCollection<V> {

        /* JADX INFO: renamed from: b */
        final K f156088b;

        /* JADX INFO: renamed from: c */
        Collection<V> f156089c;

        /* JADX INFO: renamed from: d */
        @CheckForNull
        final AbstractC22155o<K, V>.i f156090d;

        /* JADX INFO: renamed from: e */
        @CheckForNull
        final Collection<V> f156091e;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$i$a */
        /* JADX INFO: loaded from: classes13.dex */
        class a implements Iterator<V> {

            /* JADX INFO: renamed from: b */
            final Iterator<V> f156093b;

            /* JADX INFO: renamed from: c */
            final Collection<V> f156094c;

            a() {
                Collection<V> collection = i.this.f156089c;
                this.f156094c = collection;
                this.f156093b = AbstractC22155o.m139298a(collection);
            }

            a(ListIterator listIterator) {
                this.f156094c = i.this.f156089c;
                this.f156093b = listIterator;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                i.this.m139317d();
                if (i.this.f156089c == this.f156094c) {
                    return this.f156093b.hasNext();
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public final V next() {
                i.this.m139317d();
                if (i.this.f156089c == this.f156094c) {
                    return this.f156093b.next();
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public final void remove() {
                this.f156093b.remove();
                i iVar = i.this;
                AbstractC22155o.this.f156067f--;
                iVar.m139318e();
            }
        }

        i(K k3, Collection<V> collection, @CheckForNull AbstractC22155o<K, V>.i iVar) {
            this.f156088b = k3;
            this.f156089c = collection;
            this.f156090d = iVar;
            this.f156091e = iVar == null ? null : iVar.m139316c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean add(V v2) {
            m139317d();
            boolean zIsEmpty = this.f156089c.isEmpty();
            boolean zAdd = this.f156089c.add(v2);
            if (zAdd) {
                AbstractC22155o.this.f156067f++;
                if (zIsEmpty) {
                    m139315b();
                }
            }
            return zAdd;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            m139317d();
            int size = this.f156089c.size();
            boolean zAddAll = this.f156089c.addAll(collection);
            if (zAddAll) {
                int size2 = this.f156089c.size();
                AbstractC22155o abstractC22155o = AbstractC22155o.this;
                abstractC22155o.f156067f = (size2 - size) + abstractC22155o.f156067f;
                if (size == 0) {
                    m139315b();
                }
            }
            return zAddAll;
        }

        /* JADX INFO: renamed from: b */
        final void m139315b() {
            AbstractC22155o<K, V>.i iVar = this.f156090d;
            if (iVar != null) {
                iVar.m139315b();
            } else {
                AbstractC22155o.this.f156066e.put(this.f156088b, this.f156089c);
            }
        }

        /* JADX INFO: renamed from: c */
        final Collection<V> m139316c() {
            return this.f156089c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final void clear() {
            m139317d();
            int size = this.f156089c.size();
            if (size == 0) {
                return;
            }
            this.f156089c.clear();
            AbstractC22155o.this.f156067f -= size;
            m139318e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean contains(@CheckForNull Object obj) {
            m139317d();
            return this.f156089c.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            m139317d();
            return this.f156089c.containsAll(collection);
        }

        /* JADX INFO: renamed from: d */
        final void m139317d() {
            Collection<V> collection;
            AbstractC22155o<K, V>.i iVar = this.f156090d;
            if (iVar != null) {
                iVar.m139317d();
                if (this.f156090d.f156089c != this.f156091e) {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (!this.f156089c.isEmpty() || (collection = (Collection) AbstractC22155o.this.f156066e.get(this.f156088b)) == null) {
                    return;
                }
                this.f156089c = collection;
            }
        }

        /* JADX INFO: renamed from: e */
        final void m139318e() {
            AbstractC22155o<K, V>.i iVar = this.f156090d;
            if (iVar != null) {
                iVar.m139318e();
            } else if (this.f156089c.isEmpty()) {
                AbstractC22155o.this.f156066e.remove(this.f156088b);
            }
        }

        @Override // java.util.Collection
        public final boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            m139317d();
            return this.f156089c.equals(obj);
        }

        @Override // java.util.Collection
        public final int hashCode() {
            m139317d();
            return this.f156089c.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            m139317d();
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean remove(@CheckForNull Object obj) {
            m139317d();
            boolean zRemove = this.f156089c.remove(obj);
            if (zRemove) {
                AbstractC22155o.this.f156067f--;
                m139318e();
            }
            return zRemove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            m139317d();
            int size = this.f156089c.size();
            boolean zRemoveAll = this.f156089c.removeAll(collection);
            if (zRemoveAll) {
                int size2 = this.f156089c.size();
                AbstractC22155o abstractC22155o = AbstractC22155o.this;
                abstractC22155o.f156067f = (size2 - size) + abstractC22155o.f156067f;
                m139318e();
            }
            return zRemoveAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            collection.getClass();
            m139317d();
            int size = this.f156089c.size();
            boolean zRetainAll = this.f156089c.retainAll(collection);
            if (zRetainAll) {
                int size2 = this.f156089c.size();
                AbstractC22155o abstractC22155o = AbstractC22155o.this;
                abstractC22155o.f156067f = (size2 - size) + abstractC22155o.f156067f;
                m139318e();
            }
            return zRetainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            m139317d();
            return this.f156089c.size();
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            m139317d();
            return this.f156089c.toString();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$j */
    /* JADX INFO: loaded from: classes2.dex */
    class j extends AbstractC22155o<K, V>.i implements List<V> {

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o$j$a */
        /* JADX INFO: loaded from: classes3.dex */
        private class a extends AbstractC22155o<K, V>.i.a implements ListIterator<V> {
            a() {
                super();
            }

            public a(int i3) {
                super(j.this.m139319f().listIterator(i3));
            }

            /* JADX INFO: renamed from: a */
            private ListIterator<V> m139320a() {
                i.this.m139317d();
                if (i.this.f156089c == this.f156094c) {
                    return (ListIterator) this.f156093b;
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.ListIterator
            public final void add(V v2) {
                boolean zIsEmpty = j.this.isEmpty();
                m139320a().add(v2);
                j jVar = j.this;
                AbstractC22155o.this.f156067f++;
                if (zIsEmpty) {
                    jVar.m139315b();
                }
            }

            @Override // java.util.ListIterator
            public final boolean hasPrevious() {
                return m139320a().hasPrevious();
            }

            @Override // java.util.ListIterator
            public final int nextIndex() {
                return m139320a().nextIndex();
            }

            @Override // java.util.ListIterator
            public final V previous() {
                return m139320a().previous();
            }

            @Override // java.util.ListIterator
            public final int previousIndex() {
                return m139320a().previousIndex();
            }

            @Override // java.util.ListIterator
            public final void set(V v2) {
                m139320a().set(v2);
            }
        }

        j(K k3, List<V> list, @CheckForNull AbstractC22155o<K, V>.i iVar) {
            super(k3, list, iVar);
        }

        @Override // java.util.List
        public final void add(int i3, V v2) {
            m139317d();
            boolean zIsEmpty = this.f156089c.isEmpty();
            ((List) this.f156089c).add(i3, v2);
            AbstractC22155o.this.f156067f++;
            if (zIsEmpty) {
                m139315b();
            }
        }

        @Override // java.util.List
        public final boolean addAll(int i3, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            m139317d();
            int size = this.f156089c.size();
            boolean zAddAll = ((List) this.f156089c).addAll(i3, collection);
            if (zAddAll) {
                int size2 = this.f156089c.size();
                AbstractC22155o abstractC22155o = AbstractC22155o.this;
                abstractC22155o.f156067f = (size2 - size) + abstractC22155o.f156067f;
                if (size == 0) {
                    m139315b();
                }
            }
            return zAddAll;
        }

        /* JADX INFO: renamed from: f */
        final List<V> m139319f() {
            return (List) this.f156089c;
        }

        @Override // java.util.List
        public final V get(int i3) {
            m139317d();
            return (V) ((List) this.f156089c).get(i3);
        }

        @Override // java.util.List
        public final int indexOf(@CheckForNull Object obj) {
            m139317d();
            return ((List) this.f156089c).indexOf(obj);
        }

        @Override // java.util.List
        public final int lastIndexOf(@CheckForNull Object obj) {
            m139317d();
            return ((List) this.f156089c).lastIndexOf(obj);
        }

        @Override // java.util.List
        public final ListIterator<V> listIterator() {
            m139317d();
            return new a();
        }

        @Override // java.util.List
        public final ListIterator<V> listIterator(int i3) {
            m139317d();
            return new a(i3);
        }

        @Override // java.util.List
        public final V remove(int i3) {
            m139317d();
            V v2 = (V) ((List) this.f156089c).remove(i3);
            AbstractC22155o.this.f156067f--;
            m139318e();
            return v2;
        }

        @Override // java.util.List
        public final V set(int i3, V v2) {
            m139317d();
            return (V) ((List) this.f156089c).set(i3, v2);
        }

        @Override // java.util.List
        public final List<V> subList(int i3, int i4) {
            m139317d();
            AbstractC22155o abstractC22155o = AbstractC22155o.this;
            K k3 = this.f156088b;
            List listSubList = ((List) this.f156089c).subList(i3, i4);
            AbstractC22155o<K, V>.i iVar = this.f156090d;
            if (iVar == null) {
                iVar = this;
            }
            abstractC22155o.getClass();
            return listSubList instanceof RandomAccess ? new f(abstractC22155o, k3, listSubList, iVar) : new j(k3, listSubList, iVar);
        }
    }

    protected AbstractC22155o(Map<K, Collection<V>> map) {
        ud1.m141398a(map.isEmpty());
        this.f156066e = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static <E> Iterator<E> m139298a(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* JADX INFO: renamed from: a */
    final void m139303a(Map<K, Collection<V>> map) {
        this.f156066e = map;
        this.f156067f = 0;
        for (Collection<V> collection : map.values()) {
            if (collection.isEmpty()) {
                throw new IllegalArgumentException();
            }
            this.f156067f = collection.size() + this.f156067f;
        }
    }

    /* JADX INFO: renamed from: c */
    final Map<K, Collection<V>> m139304c() {
        return this.f156066e;
    }

    /* JADX INFO: renamed from: d */
    public final void m139305d() {
        Iterator<Collection<V>> it = this.f156066e.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f156066e.clear();
        this.f156067f = 0;
    }

    /* JADX INFO: renamed from: e */
    final Map<K, Collection<V>> m139306e() {
        Map<K, Collection<V>> map = this.f156066e;
        if (map instanceof NavigableMap) {
            return new d((NavigableMap) this.f156066e);
        }
        return map instanceof SortedMap ? new g((SortedMap) this.f156066e) : new a(this.f156066e);
    }

    /* JADX INFO: renamed from: f */
    final Set<K> m139307f() {
        Map<K, Collection<V>> map = this.f156066e;
        if (map instanceof NavigableMap) {
            return new e((NavigableMap) this.f156066e);
        }
        return map instanceof SortedMap ? new h((SortedMap) this.f156066e) : new c(this.f156066e);
    }

    /* JADX INFO: renamed from: g */
    public final int m139308g() {
        return this.f156067f;
    }

    @Override // com.yandex.mobile.ads.impl.sy0
    public boolean put(K k3, V v2) {
        Collection<V> collection = this.f156066e.get(k3);
        if (collection != null) {
            if (!collection.add(v2)) {
                return false;
            }
            this.f156067f++;
            return true;
        }
        List<V> list = ((wy0) this).f160695g.get();
        if (!list.add(v2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f156067f++;
        this.f156066e.put(k3, list);
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22282q, com.yandex.mobile.ads.impl.sy0
    public final Collection<V> values() {
        return super.values();
    }
}
