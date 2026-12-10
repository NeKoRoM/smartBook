package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Converter;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.json.C13832nb;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Maps {

    /* JADX INFO: loaded from: classes13.dex */
    private static abstract class AbstractFilteredMap<K, V> extends ViewCachingAbstractMap<K, V> {

        /* JADX INFO: renamed from: f */
        final Map f87004f;

        /* JADX INFO: renamed from: g */
        final Predicate f87005g;

        AbstractFilteredMap(Map map, Predicate predicate) {
            this.f87004f = map;
            this.f87005g = predicate;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: c */
        Collection mo80043c() {
            return new FilteredMapValues(this, this.f87004f, this.f87005g);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f87004f.containsKey(obj) && m80720d(obj, this.f87004f.get(obj));
        }

        /* JADX INFO: renamed from: d */
        boolean m80720d(Object obj, Object obj2) {
            return this.f87005g.apply(Maps.m80707u(obj, obj2));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Object obj2 = this.f87004f.get(obj);
            if (obj2 == null || !m80720d(obj, obj2)) {
                return null;
            }
            return obj2;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return entrySet().isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Preconditions.m79290d(m80720d(obj, obj2));
            return this.f87004f.put(obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map map) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                Preconditions.m79290d(m80720d(entry.getKey(), entry.getValue()));
            }
            this.f87004f.putAll(map);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            if (containsKey(obj)) {
                return this.f87004f.remove(obj);
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class AsMapView<K, V> extends ViewCachingAbstractMap<K, V> {

        /* JADX INFO: renamed from: f */
        private final Set f87006f;

        /* JADX INFO: renamed from: g */
        final Function f87007g;

        AsMapView(Set set, Function function) {
            this.f87006f = (Set) Preconditions.m79303q(set);
            this.f87007g = (Function) Preconditions.m79303q(function);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: a */
        protected Set mo79644a() {
            return new EntrySet<K, V>() { // from class: com.google.common.collect.Maps.AsMapView.1EntrySetImpl
                @Override // com.google.common.collect.Maps.EntrySet
                /* JADX INFO: renamed from: g */
                Map mo79648g() {
                    return AsMapView.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator iterator() {
                    return Maps.m80697k(AsMapView.this.mo80721d(), AsMapView.this.f87007g);
                }
            };
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: b */
        public Set mo79651h() {
            return Maps.m80666H(mo80721d());
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: c */
        Collection mo80043c() {
            return Collections2.m79781j(this.f87006f, this.f87007g);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            mo80721d().clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return mo80721d().contains(obj);
        }

        /* JADX INFO: renamed from: d */
        Set mo80721d() {
            return this.f87006f;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            if (Collections2.m79778g(mo80721d(), obj)) {
                return this.f87007g.apply(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            if (mo80721d().remove(obj)) {
                return this.f87007g.apply(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return mo80721d().size();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class BiMapConverter<A, B> extends Converter<A, B> implements Serializable {

        /* JADX INFO: renamed from: c */
        private final BiMap f87009c;

        /* JADX INFO: renamed from: i */
        private static Object m80722i(BiMap biMap, Object obj) {
            V v2 = biMap.get(obj);
            Preconditions.m79296j(v2 != 0, "No non-null mapping present for input: %s", obj);
            return v2;
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: d */
        protected Object mo79180d(Object obj) {
            return m80722i(this.f87009c.mo79604n(), obj);
        }

        @Override // com.google.common.base.Converter
        /* JADX INFO: renamed from: e */
        protected Object mo79181e(Object obj) {
            return m80722i(this.f87009c, obj);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof BiMapConverter) {
                return this.f87009c.equals(((BiMapConverter) obj).f87009c);
            }
            return false;
        }

        public int hashCode() {
            return this.f87009c.hashCode();
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f87009c);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
            sb.append("Maps.asConverter(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @GwtIncompatible
    static abstract class DescendingMap<K, V> extends ForwardingMap<K, V> implements NavigableMap<K, V> {

        /* JADX INFO: renamed from: b */
        private transient Comparator f87010b;

        /* JADX INFO: renamed from: c */
        private transient Set f87011c;

        /* JADX INFO: renamed from: d */
        private transient NavigableSet f87012d;

        DescendingMap() {
        }

        /* JADX INFO: renamed from: L */
        private static Ordering m80723L(Comparator comparator) {
            return Ordering.m80902b(comparator).mo79730m();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Map mo80088M() {
            return mo79702I();
        }

        /* JADX INFO: renamed from: G */
        Set m80724G() {
            return new EntrySet<K, V>() { // from class: com.google.common.collect.Maps.DescendingMap.1EntrySetImpl
                @Override // com.google.common.collect.Maps.EntrySet
                /* JADX INFO: renamed from: g */
                Map mo79648g() {
                    return DescendingMap.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator iterator() {
                    return DescendingMap.this.mo79701H();
                }
            };
        }

        /* JADX INFO: renamed from: H */
        abstract Iterator mo79701H();

        /* JADX INFO: renamed from: I */
        abstract NavigableMap mo79702I();

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            return mo79702I().floorEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo79702I().floorKey(obj);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            Comparator comparator = this.f87010b;
            if (comparator != null) {
                return comparator;
            }
            Comparator<? super K> comparator2 = mo79702I().comparator();
            if (comparator2 == null) {
                comparator2 = Ordering.m80903f();
            }
            Ordering orderingM80723L = m80723L(comparator2);
            this.f87010b = orderingM80723L;
            return orderingM80723L;
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return mo79702I().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return mo79702I();
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set entrySet() {
            Set set = this.f87011c;
            if (set != null) {
                return set;
            }
            Set setM80724G = m80724G();
            this.f87011c = setM80724G;
            return setM80724G;
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            return mo79702I().lastEntry();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo79702I().lastKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            return mo79702I().ceilingEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo79702I().ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z2) {
            return mo79702I().tailMap(obj, z2).descendingMap();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            return mo79702I().lowerEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo79702I().lowerKey(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            return mo79702I().firstEntry();
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo79702I().firstKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            return mo79702I().higherEntry(obj);
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo79702I().higherKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            NavigableSet navigableSet = this.f87012d;
            if (navigableSet != null) {
                return navigableSet;
            }
            NavigableKeySet navigableKeySet = new NavigableKeySet(this);
            this.f87012d = navigableKeySet;
            return navigableKeySet;
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return mo79702I().pollLastEntry();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return mo79702I().pollFirstEntry();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
            return mo79702I().subMap(obj2, z3, obj, z2).descendingMap();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z2) {
            return mo79702I().headMap(obj, z2).descendingMap();
        }

        @Override // java.util.NavigableMap, java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // com.google.common.collect.ForwardingObject
        public String toString() {
            return m80083F();
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Collection values() {
            return new Values(this);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private enum EntryFunction implements Function<Map.Entry<?, ?>, Object> {
        KEY { // from class: com.google.common.collect.Maps.EntryFunction.1
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getKey();
            }
        },
        VALUE { // from class: com.google.common.collect.Maps.EntryFunction.2
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getValue();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class EntrySet<K, V> extends Sets.ImprovedAbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo79648g().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object objM80669K = Maps.m80669K(mo79648g(), key);
            if (Objects.m79272a(objM80669K, entry.getValue())) {
                return objM80669K != null || mo79648g().containsKey(key);
            }
            return false;
        }

        /* JADX INFO: renamed from: g */
        abstract Map mo79648g();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo79648g().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (contains(obj) && (obj instanceof Map.Entry)) {
                return mo79648g().keySet().remove(((Map.Entry) obj).getKey());
            }
            return false;
        }

        @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) Preconditions.m79303q(collection));
            } catch (UnsupportedOperationException unused) {
                return Sets.m80996n(this, collection.iterator());
            }
        }

        @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) Preconditions.m79303q(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM80991i = Sets.m80991i(collection.size());
                for (Object obj : collection) {
                    if (contains(obj) && (obj instanceof Map.Entry)) {
                        hashSetM80991i.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo79648g().keySet().retainAll(hashSetM80991i);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo79648g().size();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface EntryTransformer<K, V1, V2> {
        /* JADX INFO: renamed from: a */
        Object mo80719a(Object obj, Object obj2);
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class FilteredEntryBiMap<K, V> extends FilteredEntryMap<K, V> implements BiMap<K, V> {

        /* JADX INFO: renamed from: i */
        private final BiMap f87017i;

        /* JADX INFO: renamed from: com.google.common.collect.Maps$FilteredEntryBiMap$1 */
        /* JADX INFO: loaded from: classes7.dex */
        class C111731 implements Predicate<Map.Entry<Object, Object>> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Predicate f87018b;

            @Override // com.google.common.base.Predicate
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean apply(Map.Entry entry) {
                return this.f87018b.apply(Maps.m80707u(entry.getValue(), entry.getKey()));
            }
        }

        @Override // com.google.common.collect.BiMap
        /* JADX INFO: renamed from: n */
        public BiMap mo79604n() {
            return this.f87017i;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set values() {
            return this.f87017i.keySet();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class FilteredEntryMap<K, V> extends AbstractFilteredMap<K, V> {

        /* JADX INFO: renamed from: h */
        final Set f87019h;

        /* JADX INFO: loaded from: classes7.dex */
        private class EntrySet extends ForwardingSet<Map.Entry<K, V>> {
            private EntrySet() {
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
            /* JADX INFO: renamed from: I */
            public Set mo80088M() {
                return FilteredEntryMap.this.f87019h;
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return new TransformedIterator<Map.Entry<K, V>, Map.Entry<K, V>>(FilteredEntryMap.this.f87019h.iterator()) { // from class: com.google.common.collect.Maps.FilteredEntryMap.EntrySet.1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    @Override // com.google.common.collect.TransformedIterator
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Map.Entry mo79727a(final Map.Entry entry) {
                        return new ForwardingMapEntry<K, V>() { // from class: com.google.common.collect.Maps.FilteredEntryMap.EntrySet.1.1
                            /* JADX INFO: Access modifiers changed from: protected */
                            @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
                            /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
                            public Map.Entry mo80088M() {
                                return entry;
                            }

                            @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                            public Object setValue(Object obj) {
                                Preconditions.m79290d(FilteredEntryMap.this.m80720d(getKey(), obj));
                                return super.setValue(obj);
                            }
                        };
                    }
                };
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        class KeySet extends KeySet<K, V> {
            KeySet() {
                super(FilteredEntryMap.this);
            }

            @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!FilteredEntryMap.this.containsKey(obj)) {
                    return false;
                }
                FilteredEntryMap.this.f87004f.remove(obj);
                return true;
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection collection) {
                FilteredEntryMap filteredEntryMap = FilteredEntryMap.this;
                return FilteredEntryMap.m80729f(filteredEntryMap.f87004f, filteredEntryMap.f87005g, collection);
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                FilteredEntryMap filteredEntryMap = FilteredEntryMap.this;
                return FilteredEntryMap.m80730g(filteredEntryMap.f87004f, filteredEntryMap.f87005g, collection);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return Lists.m80514k(iterator()).toArray();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public Object[] toArray(Object[] objArr) {
                return Lists.m80514k(iterator()).toArray(objArr);
            }
        }

        FilteredEntryMap(Map map, Predicate predicate) {
            super(map, predicate);
            this.f87019h = Sets.m80986d(map.entrySet(), this.f87005g);
        }

        /* JADX INFO: renamed from: f */
        static boolean m80729f(Map map, Predicate predicate, Collection collection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (predicate.apply(next) && collection.contains(next.getKey())) {
                    it.remove();
                    z2 = true;
                }
            }
            return z2;
        }

        /* JADX INFO: renamed from: g */
        static boolean m80730g(Map map, Predicate predicate, Collection collection) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (predicate.apply(next) && !collection.contains(next.getKey())) {
                    it.remove();
                    z2 = true;
                }
            }
            return z2;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: a */
        protected Set mo79644a() {
            return new EntrySet();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: b */
        Set mo79651h() {
            return new KeySet();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @GwtIncompatible
    private static class FilteredEntryNavigableMap<K, V> extends AbstractNavigableMap<K, V> {

        /* JADX INFO: renamed from: b */
        private final NavigableMap f87025b;

        /* JADX INFO: renamed from: c */
        private final Predicate f87026c;

        /* JADX INFO: renamed from: d */
        private final Map f87027d;

        FilteredEntryNavigableMap(NavigableMap navigableMap, Predicate predicate) {
            this.f87025b = (NavigableMap) Preconditions.m79303q(navigableMap);
            this.f87026c = predicate;
            this.f87027d = new FilteredEntryMap(navigableMap, predicate);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* JADX INFO: renamed from: a */
        Iterator mo79747a() {
            return Iterators.m80438p(this.f87025b.entrySet().iterator(), this.f87026c);
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        /* JADX INFO: renamed from: b */
        Iterator mo79700b() {
            return Iterators.m80438p(this.f87025b.descendingMap().entrySet().iterator(), this.f87026c);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f87027d.clear();
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return this.f87025b.comparator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f87027d.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public NavigableMap descendingMap() {
            return Maps.m80703q(this.f87025b.descendingMap(), this.f87026c);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set entrySet() {
            return this.f87027d.entrySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            return this.f87027d.get(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z2) {
            return Maps.m80703q(this.f87025b.headMap(obj, z2), this.f87026c);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return !Iterables.m80386b(this.f87025b.entrySet(), this.f87026c);
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return new NavigableKeySet<K, V>(this) { // from class: com.google.common.collect.Maps.FilteredEntryNavigableMap.1
                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(Collection collection) {
                    return FilteredEntryMap.m80729f(FilteredEntryNavigableMap.this.f87025b, FilteredEntryNavigableMap.this.f87026c, collection);
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection collection) {
                    return FilteredEntryMap.m80730g(FilteredEntryNavigableMap.this.f87025b, FilteredEntryNavigableMap.this.f87026c, collection);
                }
            };
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return (Map.Entry) Iterables.m80397m(this.f87025b.entrySet(), this.f87026c);
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return (Map.Entry) Iterables.m80397m(this.f87025b.descendingMap().entrySet(), this.f87026c);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            return this.f87027d.put(obj, obj2);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map map) {
            this.f87027d.putAll(map);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            return this.f87027d.remove(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f87027d.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
            return Maps.m80703q(this.f87025b.subMap(obj, z2, obj2, z3), this.f87026c);
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z2) {
            return Maps.m80703q(this.f87025b.tailMap(obj, z2), this.f87026c);
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Collection values() {
            return new FilteredMapValues(this, this.f87025b, this.f87026c);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class FilteredEntrySortedMap<K, V> extends FilteredEntryMap<K, V> implements SortedMap<K, V> {

        /* JADX INFO: loaded from: classes11.dex */
        class SortedKeySet extends FilteredEntryMap<K, V>.KeySet implements SortedSet<K> {
            SortedKeySet() {
                super();
            }

            @Override // java.util.SortedSet
            public Comparator comparator() {
                return FilteredEntrySortedMap.this.m80736j().comparator();
            }

            @Override // java.util.SortedSet
            public Object first() {
                return FilteredEntrySortedMap.this.firstKey();
            }

            @Override // java.util.SortedSet
            public SortedSet headSet(Object obj) {
                return (SortedSet) FilteredEntrySortedMap.this.headMap(obj).keySet();
            }

            @Override // java.util.SortedSet
            public Object last() {
                return FilteredEntrySortedMap.this.lastKey();
            }

            @Override // java.util.SortedSet
            public SortedSet subSet(Object obj, Object obj2) {
                return (SortedSet) FilteredEntrySortedMap.this.subMap(obj, obj2).keySet();
            }

            @Override // java.util.SortedSet
            public SortedSet tailSet(Object obj) {
                return (SortedSet) FilteredEntrySortedMap.this.tailMap(obj).keySet();
            }
        }

        FilteredEntrySortedMap(SortedMap sortedMap, Predicate predicate) {
            super(sortedMap, predicate);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return m80736j().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return keySet().iterator().next();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.FilteredEntryMap, com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedSet mo79651h() {
            return new SortedKeySet();
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return new FilteredEntrySortedMap(m80736j().headMap(obj), this.f87005g);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SortedSet keySet() {
            return (SortedSet) super.keySet();
        }

        /* JADX INFO: renamed from: j */
        SortedMap m80736j() {
            return (SortedMap) this.f87004f;
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            SortedMap<K, V> sortedMapM80736j = m80736j();
            while (true) {
                K kLastKey = sortedMapM80736j.lastKey();
                if (m80720d(kLastKey, NullnessCasts.m80854a(this.f87004f.get(kLastKey)))) {
                    return kLastKey;
                }
                sortedMapM80736j = m80736j().headMap(kLastKey);
            }
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return new FilteredEntrySortedMap(m80736j().subMap(obj, obj2), this.f87005g);
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return new FilteredEntrySortedMap(m80736j().tailMap(obj), this.f87005g);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static class FilteredKeyMap<K, V> extends AbstractFilteredMap<K, V> {

        /* JADX INFO: renamed from: h */
        final Predicate f87030h;

        FilteredKeyMap(Map map, Predicate predicate, Predicate predicate2) {
            super(map, predicate2);
            this.f87030h = predicate;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: a */
        protected Set mo79644a() {
            return Sets.m80986d(this.f87004f.entrySet(), this.f87005g);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: b */
        Set mo79651h() {
            return Sets.m80986d(this.f87004f.keySet(), this.f87030h);
        }

        @Override // com.google.common.collect.Maps.AbstractFilteredMap, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f87004f.containsKey(obj) && this.f87030h.apply(obj);
        }
    }

    private static final class FilteredMapValues<K, V> extends Values<K, V> {

        /* JADX INFO: renamed from: c */
        final Map f87031c;

        /* JADX INFO: renamed from: d */
        final Predicate f87032d;

        FilteredMapValues(Map map, Map map2, Predicate predicate) {
            super(map);
            this.f87031c = map2;
            this.f87032d = predicate;
        }

        @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            Iterator<Map.Entry<K, V>> it = this.f87031c.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.f87032d.apply(next) && Objects.m79272a(next.getValue(), obj)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            Iterator<Map.Entry<K, V>> it = this.f87031c.entrySet().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.f87032d.apply(next) && collection.contains(next.getValue())) {
                    it.remove();
                    z2 = true;
                }
            }
            return z2;
        }

        @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            Iterator<Map.Entry<K, V>> it = this.f87031c.entrySet().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                Map.Entry<K, V> next = it.next();
                if (this.f87032d.apply(next) && !collection.contains(next.getValue())) {
                    it.remove();
                    z2 = true;
                }
            }
            return z2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return Lists.m80514k(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return Lists.m80514k(iterator()).toArray(objArr);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static abstract class IteratorBasedAbstractMap<K, V> extends AbstractMap<K, V> {
        IteratorBasedAbstractMap() {
        }

        /* JADX INFO: renamed from: a */
        abstract Iterator mo79747a();

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            Iterators.m80427e(mo79747a());
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set entrySet() {
            return new EntrySet<K, V>() { // from class: com.google.common.collect.Maps.IteratorBasedAbstractMap.1
                @Override // com.google.common.collect.Maps.EntrySet
                /* JADX INFO: renamed from: g */
                Map mo79648g() {
                    return IteratorBasedAbstractMap.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator iterator() {
                    return IteratorBasedAbstractMap.this.mo79747a();
                }
            };
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class KeySet<K, V> extends Sets.ImprovedAbstractSet<K> {

        /* JADX INFO: renamed from: b */
        final Map f87034b;

        KeySet(Map map) {
            this.f87034b = (Map) Preconditions.m79303q(map);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo80739h().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return mo80739h().containsKey(obj);
        }

        /* JADX INFO: renamed from: g */
        Map mo80739h() {
            return this.f87034b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo80739h().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.m80710x(mo80739h().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            mo80739h().remove(obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo80739h().size();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class MapDifferenceImpl<K, V> implements MapDifference<K, V> {

        /* JADX INFO: renamed from: a */
        final Map f87035a;

        /* JADX INFO: renamed from: b */
        final Map f87036b;

        /* JADX INFO: renamed from: c */
        final Map f87037c;

        /* JADX INFO: renamed from: d */
        final Map f87038d;

        @Override // com.google.common.collect.MapDifference
        /* JADX INFO: renamed from: a */
        public Map mo80527a() {
            return this.f87038d;
        }

        @Override // com.google.common.collect.MapDifference
        /* JADX INFO: renamed from: b */
        public Map mo80528b() {
            return this.f87036b;
        }

        @Override // com.google.common.collect.MapDifference
        /* JADX INFO: renamed from: c */
        public Map mo80529c() {
            return this.f87035a;
        }

        @Override // com.google.common.collect.MapDifference
        /* JADX INFO: renamed from: d */
        public Map mo80530d() {
            return this.f87037c;
        }

        /* JADX INFO: renamed from: e */
        public boolean m80738e() {
            return this.f87035a.isEmpty() && this.f87036b.isEmpty() && this.f87038d.isEmpty();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MapDifference)) {
                return false;
            }
            MapDifference mapDifference = (MapDifference) obj;
            return mo80529c().equals(mapDifference.mo80529c()) && mo80528b().equals(mapDifference.mo80528b()) && mo80530d().equals(mapDifference.mo80530d()) && mo80527a().equals(mapDifference.mo80527a());
        }

        public int hashCode() {
            return Objects.m79273b(mo80529c(), mo80528b(), mo80530d(), mo80527a());
        }

        public String toString() {
            if (m80738e()) {
                return "equal";
            }
            StringBuilder sb = new StringBuilder("not equal");
            if (!this.f87035a.isEmpty()) {
                sb.append(": only on left=");
                sb.append(this.f87035a);
            }
            if (!this.f87036b.isEmpty()) {
                sb.append(": only on right=");
                sb.append(this.f87036b);
            }
            if (!this.f87038d.isEmpty()) {
                sb.append(": value differences=");
                sb.append(this.f87038d);
            }
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @GwtIncompatible
    private static final class NavigableAsMapView<K, V> extends AbstractNavigableMap<K, V> {

        /* JADX INFO: renamed from: b */
        private final NavigableSet f87039b;

        /* JADX INFO: renamed from: c */
        private final Function f87040c;

        NavigableAsMapView(NavigableSet navigableSet, Function function) {
            this.f87039b = (NavigableSet) Preconditions.m79303q(navigableSet);
            this.f87040c = (Function) Preconditions.m79303q(function);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* JADX INFO: renamed from: a */
        Iterator mo79747a() {
            return Maps.m80697k(this.f87039b, this.f87040c);
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        /* JADX INFO: renamed from: b */
        Iterator mo79700b() {
            return descendingMap().entrySet().iterator();
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f87039b.clear();
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return this.f87039b.comparator();
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public NavigableMap descendingMap() {
            return Maps.m80695i(this.f87039b.descendingSet(), this.f87040c);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            if (Collections2.m79778g(this.f87039b, obj)) {
                return this.f87040c.apply(obj);
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z2) {
            return Maps.m80695i(this.f87039b.headSet(obj, z2), this.f87040c);
        }

        @Override // com.google.common.collect.AbstractNavigableMap, java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return Maps.m80665G(this.f87039b);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f87039b.size();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
            return Maps.m80695i(this.f87039b.subSet(obj, z2, obj2, z3), this.f87040c);
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z2) {
            return Maps.m80695i(this.f87039b.tailSet(obj, z2), this.f87040c);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @GwtIncompatible
    static class NavigableKeySet<K, V> extends SortedKeySet<K, V> implements NavigableSet<K> {
        NavigableKeySet(NavigableMap navigableMap) {
            super(navigableMap);
        }

        @Override // java.util.NavigableSet
        public Object ceiling(Object obj) {
            return mo80737g().ceilingKey(obj);
        }

        @Override // java.util.NavigableSet
        public Iterator descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet descendingSet() {
            return mo80737g().descendingKeySet();
        }

        @Override // java.util.NavigableSet
        public Object floor(Object obj) {
            return mo80737g().floorKey(obj);
        }

        @Override // java.util.NavigableSet
        public NavigableSet headSet(Object obj, boolean z2) {
            return mo80737g().headMap(obj, z2).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // java.util.NavigableSet
        public Object higher(Object obj) {
            return mo80737g().higherKey(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.SortedKeySet
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap mo80739h() {
            return (NavigableMap) this.f87034b;
        }

        @Override // java.util.NavigableSet
        public Object lower(Object obj) {
            return mo80737g().lowerKey(obj);
        }

        @Override // java.util.NavigableSet
        public Object pollFirst() {
            return Maps.m80711y(mo80737g().pollFirstEntry());
        }

        @Override // java.util.NavigableSet
        public Object pollLast() {
            return Maps.m80711y(mo80737g().pollLastEntry());
        }

        @Override // java.util.NavigableSet
        public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
            return mo80737g().subMap(obj, z2, obj2, z3).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet tailSet(Object obj, boolean z2) {
            return mo80737g().tailMap(obj, z2).navigableKeySet();
        }

        @Override // com.google.common.collect.Maps.SortedKeySet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class SortedAsMapView<K, V> extends AsMapView<K, V> implements SortedMap<K, V> {
        SortedAsMapView(SortedSet sortedSet, Function function) {
            super(sortedSet, function);
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return mo80721d().comparator();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.AsMapView
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public SortedSet mo80721d() {
            return (SortedSet) super.mo80721d();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo80721d().first();
        }

        @Override // java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return Maps.m80696j(mo80721d().headSet(obj), this.f87007g);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return Maps.m80667I(mo80721d());
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo80721d().last();
        }

        @Override // java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return Maps.m80696j(mo80721d().subSet(obj, obj2), this.f87007g);
        }

        @Override // java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return Maps.m80696j(mo80721d().tailSet(obj), this.f87007g);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class SortedKeySet<K, V> extends KeySet<K, V> implements SortedSet<K> {
        SortedKeySet(SortedMap sortedMap) {
            super(sortedMap);
        }

        @Override // java.util.SortedSet
        public Comparator comparator() {
            return mo80739h().comparator();
        }

        @Override // java.util.SortedSet
        public Object first() {
            return mo80739h().firstKey();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Maps.KeySet
        /* JADX INFO: renamed from: h */
        public SortedMap mo80739h() {
            return (SortedMap) super.mo80739h();
        }

        public SortedSet headSet(Object obj) {
            return new SortedKeySet(mo80739h().headMap(obj));
        }

        @Override // java.util.SortedSet
        public Object last() {
            return mo80739h().lastKey();
        }

        public SortedSet subSet(Object obj, Object obj2) {
            return new SortedKeySet(mo80739h().subMap(obj, obj2));
        }

        public SortedSet tailSet(Object obj) {
            return new SortedKeySet(mo80739h().tailMap(obj));
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class SortedMapDifferenceImpl<K, V> extends MapDifferenceImpl<K, V> implements SortedMapDifference<K, V> {
        @Override // com.google.common.collect.Maps.MapDifferenceImpl, com.google.common.collect.MapDifference
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public SortedMap mo80527a() {
            return (SortedMap) super.mo80527a();
        }

        @Override // com.google.common.collect.Maps.MapDifferenceImpl, com.google.common.collect.MapDifference
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SortedMap mo80530d() {
            return (SortedMap) super.mo80530d();
        }

        @Override // com.google.common.collect.Maps.MapDifferenceImpl, com.google.common.collect.MapDifference
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedMap mo80529c() {
            return (SortedMap) super.mo80529c();
        }

        @Override // com.google.common.collect.Maps.MapDifferenceImpl, com.google.common.collect.MapDifference
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SortedMap mo80528b() {
            return (SortedMap) super.mo80528b();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class TransformedEntriesMap<K, V1, V2> extends IteratorBasedAbstractMap<K, V2> {

        /* JADX INFO: renamed from: b */
        final Map f87041b;

        /* JADX INFO: renamed from: c */
        final EntryTransformer f87042c;

        TransformedEntriesMap(Map map, EntryTransformer entryTransformer) {
            this.f87041b = (Map) Preconditions.m79303q(map);
            this.f87042c = (EntryTransformer) Preconditions.m79303q(entryTransformer);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* JADX INFO: renamed from: a */
        Iterator mo79747a() {
            return Iterators.m80421M(this.f87041b.entrySet().iterator(), Maps.m80691e(this.f87042c));
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f87041b.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f87041b.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Object obj2 = this.f87041b.get(obj);
            if (obj2 != null || this.f87041b.containsKey(obj)) {
                return this.f87042c.mo80719a(obj, NullnessCasts.m80854a(obj2));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f87041b.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            if (this.f87041b.containsKey(obj)) {
                return this.f87042c.mo80719a(obj, NullnessCasts.m80854a(this.f87041b.remove(obj)));
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f87041b.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            return new Values(this);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @GwtIncompatible
    private static class TransformedEntriesNavigableMap<K, V1, V2> extends TransformedEntriesSortedMap<K, V1, V2> implements NavigableMap<K, V2> {
        TransformedEntriesNavigableMap(NavigableMap navigableMap, EntryTransformer entryTransformer) {
            super(navigableMap, entryTransformer);
        }

        /* JADX INFO: renamed from: h */
        private Map.Entry m80746h(Map.Entry entry) {
            if (entry == null) {
                return null;
            }
            return Maps.m80675Q(this.f87042c, entry);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.Maps.TransformedEntriesSortedMap
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public NavigableMap mo80747b() {
            return (NavigableMap) super.mo80747b();
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            return m80746h(mo80747b().ceilingEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return mo80747b().ceilingKey(obj);
        }

        @Override // com.google.common.collect.Maps.TransformedEntriesSortedMap, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return mo80747b().descendingKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            return Maps.m80673O(mo80747b().descendingMap(), this.f87042c);
        }

        @Override // com.google.common.collect.Maps.TransformedEntriesSortedMap, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            return m80746h(mo80747b().firstEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            return m80746h(mo80747b().floorEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return mo80747b().floorKey(obj);
        }

        @Override // com.google.common.collect.Maps.TransformedEntriesSortedMap, java.util.SortedMap, java.util.NavigableMap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Object obj) {
            return tailMap(obj, true);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z2) {
            return Maps.m80673O(mo80747b().headMap(obj, z2), this.f87042c);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            return m80746h(mo80747b().higherEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return mo80747b().higherKey(obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            return m80746h(mo80747b().lastEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            return m80746h(mo80747b().lowerEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return mo80747b().lowerKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return mo80747b().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollFirstEntry() {
            return m80746h(mo80747b().pollFirstEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry pollLastEntry() {
            return m80746h(mo80747b().pollLastEntry());
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
            return Maps.m80673O(mo80747b().subMap(obj, z2, obj2, z3), this.f87042c);
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z2) {
            return Maps.m80673O(mo80747b().tailMap(obj, z2), this.f87042c);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class TransformedEntriesSortedMap<K, V1, V2> extends TransformedEntriesMap<K, V1, V2> implements SortedMap<K, V2> {
        TransformedEntriesSortedMap(SortedMap sortedMap, EntryTransformer entryTransformer) {
            super(sortedMap, entryTransformer);
        }

        /* JADX INFO: renamed from: b */
        protected SortedMap mo80747b() {
            return (SortedMap) this.f87041b;
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return mo80747b().comparator();
        }

        @Override // java.util.SortedMap
        public Object firstKey() {
            return mo80747b().firstKey();
        }

        public SortedMap headMap(Object obj) {
            return Maps.m80674P(mo80747b().headMap(obj), this.f87042c);
        }

        @Override // java.util.SortedMap
        public Object lastKey() {
            return mo80747b().lastKey();
        }

        public SortedMap subMap(Object obj, Object obj2) {
            return Maps.m80674P(mo80747b().subMap(obj, obj2), this.f87042c);
        }

        public SortedMap tailMap(Object obj) {
            return Maps.m80674P(mo80747b().tailMap(obj), this.f87042c);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class UnmodifiableBiMap<K, V> extends ForwardingMap<K, V> implements BiMap<K, V>, Serializable {

        /* JADX INFO: renamed from: b */
        final Map f87043b;

        /* JADX INFO: renamed from: c */
        final BiMap f87044c;

        /* JADX INFO: renamed from: d */
        BiMap f87045d;

        /* JADX INFO: renamed from: f */
        transient Set f87046f;

        UnmodifiableBiMap(BiMap biMap, BiMap biMap2) {
            this.f87043b = Collections.unmodifiableMap(biMap);
            this.f87044c = biMap;
            this.f87045d = biMap2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Map mo80088M() {
            return this.f87043b;
        }

        @Override // com.google.common.collect.BiMap
        /* JADX INFO: renamed from: n */
        public BiMap mo79604n() {
            BiMap biMap = this.f87045d;
            if (biMap != null) {
                return biMap;
            }
            UnmodifiableBiMap unmodifiableBiMap = new UnmodifiableBiMap(this.f87044c.mo79604n(), this);
            this.f87045d = unmodifiableBiMap;
            return unmodifiableBiMap;
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set values() {
            Set set = this.f87046f;
            if (set != null) {
                return set;
            }
            Set setUnmodifiableSet = Collections.unmodifiableSet(this.f87044c.values());
            this.f87046f = setUnmodifiableSet;
            return setUnmodifiableSet;
        }
    }

    static class UnmodifiableEntries<K, V> extends ForwardingCollection<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b */
        private final Collection f87047b;

        UnmodifiableEntries(Collection collection) {
            this.f87047b = collection;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Collection mo80088M() {
            return this.f87047b;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.m80679U(this.f87047b.iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m80073F();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return m80074G(objArr);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class UnmodifiableEntrySet<K, V> extends UnmodifiableEntries<K, V> implements Set<Map.Entry<K, V>> {
        UnmodifiableEntrySet(Set set) {
            super(set);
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

    /* JADX INFO: loaded from: classes13.dex */
    @GwtIncompatible
    static class UnmodifiableNavigableMap<K, V> extends ForwardingSortedMap<K, V> implements NavigableMap<K, V>, Serializable {

        /* JADX INFO: renamed from: b */
        private final NavigableMap f87048b;

        /* JADX INFO: renamed from: c */
        private transient UnmodifiableNavigableMap f87049c;

        UnmodifiableNavigableMap(NavigableMap navigableMap) {
            this.f87048b = navigableMap;
        }

        UnmodifiableNavigableMap(NavigableMap navigableMap, UnmodifiableNavigableMap unmodifiableNavigableMap) {
            this.f87048b = navigableMap;
            this.f87049c = unmodifiableNavigableMap;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingSortedMap, com.google.common.collect.ForwardingMap
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public SortedMap mo80088M() {
            return Collections.unmodifiableSortedMap(this.f87048b);
        }

        @Override // java.util.NavigableMap
        public Map.Entry ceilingEntry(Object obj) {
            return Maps.m80682X(this.f87048b.ceilingEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object ceilingKey(Object obj) {
            return this.f87048b.ceilingKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet descendingKeySet() {
            return Sets.m80998p(this.f87048b.descendingKeySet());
        }

        @Override // java.util.NavigableMap
        public NavigableMap descendingMap() {
            UnmodifiableNavigableMap unmodifiableNavigableMap = this.f87049c;
            if (unmodifiableNavigableMap != null) {
                return unmodifiableNavigableMap;
            }
            UnmodifiableNavigableMap unmodifiableNavigableMap2 = new UnmodifiableNavigableMap(this.f87048b.descendingMap(), this);
            this.f87049c = unmodifiableNavigableMap2;
            return unmodifiableNavigableMap2;
        }

        @Override // java.util.NavigableMap
        public Map.Entry firstEntry() {
            return Maps.m80682X(this.f87048b.firstEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry floorEntry(Object obj) {
            return Maps.m80682X(this.f87048b.floorEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object floorKey(Object obj) {
            return this.f87048b.floorKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableMap headMap(Object obj, boolean z2) {
            return Maps.m80681W(this.f87048b.headMap(obj, z2));
        }

        @Override // com.google.common.collect.ForwardingSortedMap, java.util.SortedMap
        public SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // java.util.NavigableMap
        public Map.Entry higherEntry(Object obj) {
            return Maps.m80682X(this.f87048b.higherEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object higherKey(Object obj) {
            return this.f87048b.higherKey(obj);
        }

        @Override // com.google.common.collect.ForwardingMap, java.util.Map
        public Set keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry lastEntry() {
            return Maps.m80682X(this.f87048b.lastEntry());
        }

        @Override // java.util.NavigableMap
        public Map.Entry lowerEntry(Object obj) {
            return Maps.m80682X(this.f87048b.lowerEntry(obj));
        }

        @Override // java.util.NavigableMap
        public Object lowerKey(Object obj) {
            return this.f87048b.lowerKey(obj);
        }

        @Override // java.util.NavigableMap
        public NavigableSet navigableKeySet() {
            return Sets.m80998p(this.f87048b.navigableKeySet());
        }

        @Override // java.util.NavigableMap
        public final Map.Entry pollFirstEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry pollLastEntry() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableMap
        public NavigableMap subMap(Object obj, boolean z2, Object obj2, boolean z3) {
            return Maps.m80681W(this.f87048b.subMap(obj, z2, obj2, z3));
        }

        @Override // com.google.common.collect.ForwardingSortedMap, java.util.SortedMap
        public SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableMap tailMap(Object obj, boolean z2) {
            return Maps.m80681W(this.f87048b.tailMap(obj, z2));
        }

        @Override // com.google.common.collect.ForwardingSortedMap, java.util.SortedMap
        public SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static class ValueDifferenceImpl<V> implements MapDifference.ValueDifference<V> {

        /* JADX INFO: renamed from: a */
        private final Object f87050a;

        /* JADX INFO: renamed from: b */
        private final Object f87051b;

        @Override // com.google.common.collect.MapDifference.ValueDifference
        /* JADX INFO: renamed from: a */
        public Object mo80531a() {
            return this.f87050a;
        }

        @Override // com.google.common.collect.MapDifference.ValueDifference
        /* JADX INFO: renamed from: b */
        public Object mo80532b() {
            return this.f87051b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MapDifference.ValueDifference)) {
                return false;
            }
            MapDifference.ValueDifference valueDifference = (MapDifference.ValueDifference) obj;
            return Objects.m79272a(this.f87050a, valueDifference.mo80531a()) && Objects.m79272a(this.f87051b, valueDifference.mo80532b());
        }

        public int hashCode() {
            return Objects.m79273b(this.f87050a, this.f87051b);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f87050a);
            String strValueOf2 = String.valueOf(this.f87051b);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 4 + strValueOf2.length());
            sb.append("(");
            sb.append(strValueOf);
            sb.append(", ");
            sb.append(strValueOf2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class Values<K, V> extends AbstractCollection<V> {

        /* JADX INFO: renamed from: b */
        final Map f87052b;

        Values(Map map) {
            this.f87052b = (Map) Preconditions.m79303q(map);
        }

        /* JADX INFO: renamed from: b */
        final Map m80752b() {
            return this.f87052b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m80752b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return m80752b().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m80752b().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return Maps.m80684Z(m80752b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry<K, V> entry : m80752b().entrySet()) {
                    if (Objects.m79272a(obj, entry.getValue())) {
                        m80752b().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) Preconditions.m79303q(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM80990h = Sets.m80990h();
                for (Map.Entry<K, V> entry : m80752b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM80990h.add(entry.getKey());
                    }
                }
                return m80752b().keySet().removeAll(hashSetM80990h);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) Preconditions.m79303q(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM80990h = Sets.m80990h();
                for (Map.Entry<K, V> entry : m80752b().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM80990h.add(entry.getKey());
                    }
                }
                return m80752b().keySet().retainAll(hashSetM80990h);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m80752b().size();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @GwtCompatible
    static abstract class ViewCachingAbstractMap<K, V> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: b */
        private transient Set f87053b;

        /* JADX INFO: renamed from: c */
        private transient Set f87054c;

        /* JADX INFO: renamed from: d */
        private transient Collection f87055d;

        ViewCachingAbstractMap() {
        }

        /* JADX INFO: renamed from: a */
        abstract Set mo79644a();

        /* JADX INFO: renamed from: b */
        Set mo79651h() {
            return new KeySet(this);
        }

        /* JADX INFO: renamed from: c */
        Collection mo80043c() {
            return new Values(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.f87053b;
            if (set != null) {
                return set;
            }
            Set setMo79644a = mo79644a();
            this.f87053b = setMo79644a;
            return setMo79644a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            Set set = this.f87054c;
            if (set != null) {
                return set;
            }
            Set setMo79651h = mo79651h();
            this.f87054c = setMo79651h;
            return setMo79651h;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            Collection collection = this.f87055d;
            if (collection != null) {
                return collection;
            }
            Collection collectionMo80043c = mo80043c();
            this.f87055d = collectionMo80043c;
            return collectionMo80043c;
        }
    }

    /* JADX INFO: renamed from: A */
    public static HashMap m80659A() {
        return new HashMap();
    }

    /* JADX INFO: renamed from: B */
    public static HashMap m80660B(int i3) {
        return new HashMap(m80699m(i3));
    }

    /* JADX INFO: renamed from: C */
    public static IdentityHashMap m80661C() {
        return new IdentityHashMap();
    }

    /* JADX INFO: renamed from: D */
    public static LinkedHashMap m80662D() {
        return new LinkedHashMap();
    }

    /* JADX INFO: renamed from: E */
    public static LinkedHashMap m80663E(int i3) {
        return new LinkedHashMap(m80699m(i3));
    }

    /* JADX INFO: renamed from: F */
    static boolean m80664F(Collection collection, Object obj) {
        if (obj instanceof Map.Entry) {
            return collection.remove(m80678T((Map.Entry) obj));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static NavigableSet m80665G(final NavigableSet navigableSet) {
        return new ForwardingNavigableSet<Object>() { // from class: com.google.common.collect.Maps.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.ForwardingNavigableSet, com.google.common.collect.ForwardingSortedSet
            /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
            public NavigableSet mo80088M() {
                return navigableSet;
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
            public boolean add(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
            public boolean addAll(Collection collection) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
            public NavigableSet descendingSet() {
                return Maps.m80665G(super.descendingSet());
            }

            @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
            public NavigableSet headSet(Object obj, boolean z2) {
                return Maps.m80665G(super.headSet(obj, z2));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet headSet(Object obj) {
                return Maps.m80667I(super.headSet(obj));
            }

            @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
            public NavigableSet subSet(Object obj, boolean z2, Object obj2, boolean z3) {
                return Maps.m80665G(super.subSet(obj, z2, obj2, z3));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet subSet(Object obj, Object obj2) {
                return Maps.m80667I(super.subSet(obj, obj2));
            }

            @Override // com.google.common.collect.ForwardingNavigableSet, java.util.NavigableSet
            public NavigableSet tailSet(Object obj, boolean z2) {
                return Maps.m80665G(super.tailSet(obj, z2));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet tailSet(Object obj) {
                return Maps.m80667I(super.tailSet(obj));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static Set m80666H(final Set set) {
        return new ForwardingSet<Object>() { // from class: com.google.common.collect.Maps.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection
            /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
            public Set mo80088M() {
                return set;
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
            public boolean add(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
            public boolean addAll(Collection collection) {
                throw new UnsupportedOperationException();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static SortedSet m80667I(final SortedSet sortedSet) {
        return new ForwardingSortedSet<Object>() { // from class: com.google.common.collect.Maps.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.ForwardingSortedSet, com.google.common.collect.ForwardingSet
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public SortedSet mo80088M() {
                return sortedSet;
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Queue
            public boolean add(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection
            public boolean addAll(Collection collection) {
                throw new UnsupportedOperationException();
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet headSet(Object obj) {
                return Maps.m80667I(super.headSet(obj));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet subSet(Object obj, Object obj2) {
                return Maps.m80667I(super.subSet(obj, obj2));
            }

            @Override // com.google.common.collect.ForwardingSortedSet, java.util.SortedSet
            public SortedSet tailSet(Object obj) {
                return Maps.m80667I(super.tailSet(obj));
            }
        };
    }

    /* JADX INFO: renamed from: J */
    static boolean m80668J(Map map, Object obj) {
        Preconditions.m79303q(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: K */
    static Object m80669K(Map map, Object obj) {
        Preconditions.m79303q(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: L */
    static Object m80670L(Map map, Object obj) {
        Preconditions.m79303q(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: M */
    static String m80671M(Map map) {
        StringBuilder sbM79777f = Collections2.m79777f(map.size());
        sbM79777f.append('{');
        boolean z2 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z2) {
                sbM79777f.append(", ");
            }
            sbM79777f.append(entry.getKey());
            sbM79777f.append(C13832nb.f102278T);
            sbM79777f.append(entry.getValue());
            z2 = false;
        }
        sbM79777f.append('}');
        return sbM79777f.toString();
    }

    /* JADX INFO: renamed from: N */
    public static Map m80672N(Map map, EntryTransformer entryTransformer) {
        return new TransformedEntriesMap(map, entryTransformer);
    }

    /* JADX INFO: renamed from: O */
    public static NavigableMap m80673O(NavigableMap navigableMap, EntryTransformer entryTransformer) {
        return new TransformedEntriesNavigableMap(navigableMap, entryTransformer);
    }

    /* JADX INFO: renamed from: P */
    public static SortedMap m80674P(SortedMap sortedMap, EntryTransformer entryTransformer) {
        return new TransformedEntriesSortedMap(sortedMap, entryTransformer);
    }

    /* JADX INFO: renamed from: Q */
    static Map.Entry m80675Q(final EntryTransformer entryTransformer, final Map.Entry entry) {
        Preconditions.m79303q(entryTransformer);
        Preconditions.m79303q(entry);
        return new AbstractMapEntry<Object, Object>() { // from class: com.google.common.collect.Maps.12
            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
            public Object getKey() {
                return entry.getKey();
            }

            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
            public Object getValue() {
                return entryTransformer.mo80719a(entry.getKey(), entry.getValue());
            }
        };
    }

    /* JADX INFO: renamed from: R */
    public static Map m80676R(Map map, Function function) {
        return m80672N(map, m80693g(function));
    }

    /* JADX INFO: renamed from: S */
    public static SortedMap m80677S(SortedMap sortedMap, Function function) {
        return m80674P(sortedMap, m80693g(function));
    }

    /* JADX INFO: renamed from: T */
    static Map.Entry m80678T(final Map.Entry entry) {
        Preconditions.m79303q(entry);
        return new AbstractMapEntry<Object, Object>() { // from class: com.google.common.collect.Maps.7
            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
            public Object getKey() {
                return entry.getKey();
            }

            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
            public Object getValue() {
                return entry.getValue();
            }
        };
    }

    /* JADX INFO: renamed from: U */
    static UnmodifiableIterator m80679U(final Iterator it) {
        return new UnmodifiableIterator<Map.Entry<Object, Object>>() { // from class: com.google.common.collect.Maps.8
            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                return Maps.m80678T((Map.Entry) it.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }
        };
    }

    /* JADX INFO: renamed from: V */
    static Set m80680V(Set set) {
        return new UnmodifiableEntrySet(Collections.unmodifiableSet(set));
    }

    /* JADX INFO: renamed from: W */
    public static NavigableMap m80681W(NavigableMap navigableMap) {
        Preconditions.m79303q(navigableMap);
        return navigableMap instanceof UnmodifiableNavigableMap ? navigableMap : new UnmodifiableNavigableMap(navigableMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static Map.Entry m80682X(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return m80678T(entry);
    }

    /* JADX INFO: renamed from: Y */
    static Function m80683Y() {
        return EntryFunction.VALUE;
    }

    /* JADX INFO: renamed from: Z */
    static Iterator m80684Z(Iterator it) {
        return new TransformedIterator<Map.Entry<Object, Object>, Object>(it) { // from class: com.google.common.collect.Maps.2
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.TransformedIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object mo79727a(Map.Entry entry) {
                return entry.getValue();
            }
        };
    }

    /* JADX INFO: renamed from: a0 */
    static Object m80686a0(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getValue();
    }

    /* JADX INFO: renamed from: b0 */
    static Predicate m80688b0(Predicate predicate) {
        return Predicates.m79317e(predicate, m80683Y());
    }

    /* JADX INFO: renamed from: e */
    static Function m80691e(final EntryTransformer entryTransformer) {
        Preconditions.m79303q(entryTransformer);
        return new Function<Map.Entry<Object, Object>, Map.Entry<Object, Object>>() { // from class: com.google.common.collect.Maps.13
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry apply(Map.Entry entry) {
                return Maps.m80675Q(entryTransformer, entry);
            }
        };
    }

    /* JADX INFO: renamed from: f */
    static Function m80692f(final EntryTransformer entryTransformer) {
        Preconditions.m79303q(entryTransformer);
        return new Function<Map.Entry<Object, Object>, Object>() { // from class: com.google.common.collect.Maps.11
            @Override // com.google.common.base.Function
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entryTransformer.mo80719a(entry.getKey(), entry.getValue());
            }
        };
    }

    /* JADX INFO: renamed from: g */
    static EntryTransformer m80693g(final Function function) {
        Preconditions.m79303q(function);
        return new EntryTransformer<Object, Object, Object>() { // from class: com.google.common.collect.Maps.9
            @Override // com.google.common.collect.Maps.EntryTransformer
            /* JADX INFO: renamed from: a */
            public Object mo80719a(Object obj, Object obj2) {
                return function.apply(obj2);
            }
        };
    }

    /* JADX INFO: renamed from: h */
    public static Map m80694h(Set set, Function function) {
        return new AsMapView(set, function);
    }

    /* JADX INFO: renamed from: i */
    public static NavigableMap m80695i(NavigableSet navigableSet, Function function) {
        return new NavigableAsMapView(navigableSet, function);
    }

    /* JADX INFO: renamed from: j */
    public static SortedMap m80696j(SortedSet sortedSet, Function function) {
        return new SortedAsMapView(sortedSet, function);
    }

    /* JADX INFO: renamed from: k */
    static Iterator m80697k(Set set, final Function function) {
        return new TransformedIterator<Object, Map.Entry<Object, Object>>(set.iterator()) { // from class: com.google.common.collect.Maps.3
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.TransformedIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo79727a(Object obj) {
                return Maps.m80707u(obj, function.apply(obj));
            }
        };
    }

    /* JADX INFO: renamed from: l */
    static Function m80698l(final EntryTransformer entryTransformer, final Object obj) {
        Preconditions.m79303q(entryTransformer);
        return new Function<Object, Object>() { // from class: com.google.common.collect.Maps.10
            @Override // com.google.common.base.Function
            public Object apply(Object obj2) {
                return entryTransformer.mo80719a(obj, obj2);
            }
        };
    }

    /* JADX INFO: renamed from: m */
    static int m80699m(int i3) {
        if (i3 < 3) {
            CollectPreconditions.m79768b(i3, "expectedSize");
            return i3 + 1;
        }
        if (i3 < 1073741824) {
            return (int) ((i3 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: n */
    static boolean m80700n(Collection collection, Object obj) {
        if (obj instanceof Map.Entry) {
            return collection.contains(m80678T((Map.Entry) obj));
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    static boolean m80701o(Map map, Object obj) {
        return Iterators.m80432j(m80684Z(map.entrySet().iterator()), obj);
    }

    /* JADX INFO: renamed from: p */
    static boolean m80702p(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static NavigableMap m80703q(NavigableMap navigableMap, Predicate predicate) {
        Preconditions.m79303q(predicate);
        return navigableMap instanceof FilteredEntryNavigableMap ? m80705s((FilteredEntryNavigableMap) navigableMap, predicate) : new FilteredEntryNavigableMap((NavigableMap) Preconditions.m79303q(navigableMap), predicate);
    }

    /* JADX INFO: renamed from: r */
    private static Map m80704r(AbstractFilteredMap abstractFilteredMap, Predicate predicate) {
        return new FilteredEntryMap(abstractFilteredMap.f87004f, Predicates.m79315c(abstractFilteredMap.f87005g, predicate));
    }

    /* JADX INFO: renamed from: s */
    private static NavigableMap m80705s(FilteredEntryNavigableMap filteredEntryNavigableMap, Predicate predicate) {
        return new FilteredEntryNavigableMap(filteredEntryNavigableMap.f87025b, Predicates.m79315c(filteredEntryNavigableMap.f87026c, predicate));
    }

    /* JADX INFO: renamed from: t */
    public static Map m80706t(Map map, Predicate predicate) {
        Preconditions.m79303q(predicate);
        Predicate predicateM80712z = m80712z(predicate);
        return map instanceof AbstractFilteredMap ? m80704r((AbstractFilteredMap) map, predicateM80712z) : new FilteredKeyMap((Map) Preconditions.m79303q(map), predicate, predicateM80712z);
    }

    /* JADX INFO: renamed from: u */
    public static Map.Entry m80707u(Object obj, Object obj2) {
        return new ImmutableEntry(obj, obj2);
    }

    /* JADX INFO: renamed from: v */
    static ImmutableMap m80708v(Collection collection) {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(collection.size());
        Iterator it = collection.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            builder.mo80170g(it.next(), Integer.valueOf(i3));
            i3++;
        }
        return builder.mo80169d();
    }

    /* JADX INFO: renamed from: w */
    static Function m80709w() {
        return EntryFunction.KEY;
    }

    /* JADX INFO: renamed from: x */
    static Iterator m80710x(Iterator it) {
        return new TransformedIterator<Map.Entry<Object, Object>, Object>(it) { // from class: com.google.common.collect.Maps.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.TransformedIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Object mo79727a(Map.Entry entry) {
                return entry.getKey();
            }
        };
    }

    /* JADX INFO: renamed from: y */
    static Object m80711y(Map.Entry entry) {
        if (entry == null) {
            return null;
        }
        return entry.getKey();
    }

    /* JADX INFO: renamed from: z */
    static Predicate m80712z(Predicate predicate) {
        return Predicates.m79317e(predicate, m80709w());
    }
}
