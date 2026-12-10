package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Multimaps {

    /* JADX INFO: loaded from: classes2.dex */
    static final class AsMap<K, V> extends Maps.ViewCachingAbstractMap<K, Collection<V>> {

        /* JADX INFO: renamed from: f */
        private final Multimap f87089f;

        /* JADX INFO: loaded from: classes4.dex */
        class EntrySet extends Maps.EntrySet<K, Collection<V>> {
            EntrySet() {
            }

            @Override // com.google.common.collect.Maps.EntrySet
            /* JADX INFO: renamed from: g */
            Map mo79648g() {
                return AsMap.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return Maps.m80697k(AsMap.this.f87089f.keySet(), new Function<K, Collection<V>>() { // from class: com.google.common.collect.Multimaps.AsMap.EntrySet.1
                    @Override // com.google.common.base.Function
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Collection apply(Object obj) {
                        return AsMap.this.f87089f.mo80227s(obj);
                    }
                });
            }

            @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                AsMap.this.m80812h(entry.getKey());
                return true;
            }
        }

        AsMap(Multimap multimap) {
            this.f87089f = (Multimap) Preconditions.m79303q(multimap);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: a */
        protected Set mo79644a() {
            return new EntrySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.f87089f.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f87089f.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            if (containsKey(obj)) {
                return this.f87089f.mo80227s(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            if (containsKey(obj)) {
                return this.f87089f.mo80228v(obj);
            }
            return null;
        }

        /* JADX INFO: renamed from: h */
        void m80812h(Object obj) {
            this.f87089f.keySet().remove(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f87089f.isEmpty();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f87089f.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f87089f.keySet().size();
        }
    }

    private static class CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {

        /* JADX INFO: renamed from: i */
        transient Supplier f87092i;

        CustomListMultimap(Map map, Supplier supplier) {
            super(map);
            this.f87092i = (Supplier) Preconditions.m79303q(supplier);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: G */
        public List mo79620u() {
            return (List) this.f87092i.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: c */
        Map mo79633c() {
            return m79640w();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: e */
        Set mo79635e() {
            return m79641z();
        }
    }

    private static class CustomMultimap<K, V> extends AbstractMapBasedMultimap<K, V> {

        /* JADX INFO: renamed from: i */
        transient Supplier f87093i;

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: D */
        Collection mo79615D(Collection collection) {
            if (collection instanceof NavigableSet) {
                return Sets.m80998p((NavigableSet) collection);
            }
            if (collection instanceof SortedSet) {
                return Collections.unmodifiableSortedSet((SortedSet) collection);
            }
            if (collection instanceof Set) {
                return Collections.unmodifiableSet((Set) collection);
            }
            return collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: E */
        Collection mo79616E(Object obj, Collection collection) {
            if (collection instanceof List) {
                return m79631F(obj, (List) collection, null);
            }
            if (collection instanceof NavigableSet) {
                return new AbstractMapBasedMultimap.WrappedNavigableSet(obj, (NavigableSet) collection, null);
            }
            if (collection instanceof SortedSet) {
                return new AbstractMapBasedMultimap.WrappedSortedSet(obj, (SortedSet) collection, null);
            }
            return collection instanceof Set ? new AbstractMapBasedMultimap.WrappedSet(obj, (Set) collection) : new AbstractMapBasedMultimap.WrappedCollection(obj, collection, null);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: c */
        Map mo79633c() {
            return m79640w();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: e */
        Set mo79635e() {
            return m79641z();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: u */
        protected Collection mo79620u() {
            return (Collection) this.f87093i.get();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class CustomSetMultimap<K, V> extends AbstractSetMultimap<K, V> {

        /* JADX INFO: renamed from: i */
        transient Supplier f87094i;

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: D */
        Collection mo79615D(Collection collection) {
            if (collection instanceof NavigableSet) {
                return Sets.m80998p((NavigableSet) collection);
            }
            return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: E */
        Collection mo79616E(Object obj, Collection collection) {
            if (collection instanceof NavigableSet) {
                return new AbstractMapBasedMultimap.WrappedNavigableSet(obj, (NavigableSet) collection, null);
            }
            return collection instanceof SortedSet ? new AbstractMapBasedMultimap.WrappedSortedSet(obj, (SortedSet) collection, null) : new AbstractMapBasedMultimap.WrappedSet(obj, (Set) collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: G */
        public Set mo79620u() {
            return (Set) this.f87094i.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: c */
        Map mo79633c() {
            return m79640w();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: e */
        Set mo79635e() {
            return m79641z();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class CustomSortedSetMultimap<K, V> extends AbstractSortedSetMultimap<K, V> {

        /* JADX INFO: renamed from: i */
        transient Supplier f87095i;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public SortedSet mo79620u() {
            return (SortedSet) this.f87095i.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: c */
        Map mo79633c() {
            return m79640w();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: e */
        Set mo79635e() {
            return m79641z();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static abstract class Entries<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        Entries() {
        }

        /* JADX INFO: renamed from: b */
        abstract Multimap mo79694b();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            mo79694b().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo79694b().mo79693y(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return mo79694b().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return mo79694b().size();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class Keys<K, V> extends AbstractMultiset<K> {

        /* JADX INFO: renamed from: d */
        final Multimap f87096d;

        @Override // com.google.common.collect.Multiset
        /* JADX INFO: renamed from: R1 */
        public int mo79679R1(Object obj) {
            Collection collection = (Collection) Maps.m80669K(this.f87096d.mo79621x(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f87096d.clear();
        }

        @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public boolean contains(Object obj) {
            return this.f87096d.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: e */
        int mo79681e() {
            return this.f87096d.mo79621x().size();
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: f */
        Iterator mo79682f() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.AbstractMultiset
        /* JADX INFO: renamed from: g */
        Iterator mo79683g() {
            return new TransformedIterator<Map.Entry<K, Collection<V>>, Multiset.Entry<K>>(this, this.f87096d.mo79621x().entrySet().iterator()) { // from class: com.google.common.collect.Multimaps.Keys.1
                /* JADX INFO: Access modifiers changed from: package-private */
                @Override // com.google.common.collect.TransformedIterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Multiset.Entry mo79727a(final Map.Entry entry) {
                    return new Multisets.AbstractEntry<K>(this) { // from class: com.google.common.collect.Multimaps.Keys.1.1
                        @Override // com.google.common.collect.Multiset.Entry
                        /* JADX INFO: renamed from: a */
                        public Object mo80032a() {
                            return entry.getKey();
                        }

                        @Override // com.google.common.collect.Multiset.Entry
                        public int getCount() {
                            return ((Collection) entry.getValue()).size();
                        }
                    };
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: i */
        public Set mo79697i() {
            return this.f87096d.keySet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.Multiset
        public Iterator iterator() {
            return Maps.m80710x(this.f87096d.mo79632b().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return this.f87096d.size();
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: w1 */
        public int mo79688w1(Object obj, int i3) {
            CollectPreconditions.m79768b(i3, "occurrences");
            if (i3 == 0) {
                return mo79679R1(obj);
            }
            Collection collection = (Collection) Maps.m80669K(this.f87096d.mo79621x(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i3 >= size) {
                collection.clear();
            } else {
                Iterator it = collection.iterator();
                for (int i4 = 0; i4 < i3; i4++) {
                    it.next();
                    it.remove();
                }
            }
            return size;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class MapMultimap<K, V> extends AbstractMultimap<K, V> implements SetMultimap<K, V>, Serializable {

        /* JADX INFO: renamed from: g */
        final Map f87098g;

        @Override // com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public Set mo80228v(Object obj) {
            HashSet hashSet = new HashSet(2);
            if (!this.f87098g.containsKey(obj)) {
                return hashSet;
            }
            hashSet.add(this.f87098g.remove(obj));
            return hashSet;
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: b */
        public Set mo79632b() {
            return this.f87098g.entrySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: c */
        Map mo79633c() {
            return new AsMap(this);
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            this.f87098g.clear();
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(Object obj) {
            return this.f87098g.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean containsValue(Object obj) {
            return this.f87098g.containsValue(obj);
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: d */
        Collection mo79634d() {
            throw new AssertionError("unreachable");
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: e */
        Set mo79635e() {
            return this.f87098g.keySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: f */
        Collection mo79636f() {
            return this.f87098g.values();
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: g */
        Iterator mo79637g() {
            return this.f87098g.entrySet().iterator();
        }

        @Override // com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public Set mo80227s(final Object obj) {
            return new Sets.ImprovedAbstractSet<V>() { // from class: com.google.common.collect.Multimaps.MapMultimap.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator iterator() {
                    return new Iterator<V>() { // from class: com.google.common.collect.Multimaps.MapMultimap.1.1

                        /* JADX INFO: renamed from: b */
                        int f87101b;

                        @Override // java.util.Iterator
                        public boolean hasNext() {
                            if (this.f87101b == 0) {
                                C111901 c111901 = C111901.this;
                                if (MapMultimap.this.f87098g.containsKey(obj)) {
                                    return true;
                                }
                            }
                            return false;
                        }

                        @Override // java.util.Iterator
                        public Object next() {
                            if (!hasNext()) {
                                throw new NoSuchElementException();
                            }
                            this.f87101b++;
                            C111901 c111901 = C111901.this;
                            return NullnessCasts.m80854a(MapMultimap.this.f87098g.get(obj));
                        }

                        @Override // java.util.Iterator
                        public void remove() {
                            CollectPreconditions.m79771e(this.f87101b == 1);
                            this.f87101b = -1;
                            C111901 c111901 = C111901.this;
                            MapMultimap.this.f87098g.remove(obj);
                        }
                    };
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return MapMultimap.this.f87098g.containsKey(obj) ? 1 : 0;
                }
            };
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public int hashCode() {
            return this.f87098g.hashCode();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean put(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean remove(Object obj, Object obj2) {
            return this.f87098g.entrySet().remove(Maps.m80707u(obj, obj2));
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            return this.f87098g.size();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: y */
        public boolean mo79693y(Object obj, Object obj2) {
            return this.f87098g.entrySet().contains(Maps.m80707u(obj, obj2));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class TransformedEntriesListMultimap<K, V1, V2> extends TransformedEntriesMultimap<K, V1, V2> implements ListMultimap<K, V2> {
        TransformedEntriesListMultimap(ListMultimap listMultimap, Maps.EntryTransformer entryTransformer) {
            super(listMultimap, entryTransformer);
        }

        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public List mo80228v(Object obj) {
            return mo80815n(obj, this.f87103g.mo80228v(obj));
        }

        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public List mo80227s(Object obj) {
            return mo80815n(obj, this.f87103g.mo80227s(obj));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Multimaps.TransformedEntriesMultimap
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List mo80815n(Object obj, Collection collection) {
            return Lists.m80519p((List) collection, Maps.m80698l(this.f87104h, obj));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class TransformedEntriesMultimap<K, V1, V2> extends AbstractMultimap<K, V2> {

        /* JADX INFO: renamed from: g */
        final Multimap f87103g;

        /* JADX INFO: renamed from: h */
        final Maps.EntryTransformer f87104h;

        TransformedEntriesMultimap(Multimap multimap, Maps.EntryTransformer entryTransformer) {
            this.f87103g = (Multimap) Preconditions.m79303q(multimap);
            this.f87104h = (Maps.EntryTransformer) Preconditions.m79303q(entryTransformer);
        }

        @Override // com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public Collection mo80228v(Object obj) {
            return mo80815n(obj, this.f87103g.mo80228v(obj));
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: c */
        Map mo79633c() {
            return Maps.m80672N(this.f87103g.mo79621x(), new Maps.EntryTransformer<K, Collection<V1>, Collection<V2>>() { // from class: com.google.common.collect.Multimaps.TransformedEntriesMultimap.1
                @Override // com.google.common.collect.Maps.EntryTransformer
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Collection mo80719a(Object obj, Collection collection) {
                    return TransformedEntriesMultimap.this.mo80815n(obj, collection);
                }
            });
        }

        @Override // com.google.common.collect.Multimap
        public void clear() {
            this.f87103g.clear();
        }

        @Override // com.google.common.collect.Multimap
        public boolean containsKey(Object obj) {
            return this.f87103g.containsKey(obj);
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: d */
        Collection mo79634d() {
            return new AbstractMultimap.Entries();
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: e */
        Set mo79635e() {
            return this.f87103g.keySet();
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: f */
        Collection mo79636f() {
            return Collections2.m79781j(this.f87103g.mo79632b(), Maps.m80692f(this.f87104h));
        }

        @Override // com.google.common.collect.AbstractMultimap
        /* JADX INFO: renamed from: g */
        Iterator mo79637g() {
            return Iterators.m80421M(this.f87103g.mo79632b().iterator(), Maps.m80691e(this.f87104h));
        }

        @Override // com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public Collection mo80227s(Object obj) {
            return mo80815n(obj, this.f87103g.mo80227s(obj));
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean isEmpty() {
            return this.f87103g.isEmpty();
        }

        /* JADX INFO: renamed from: n */
        Collection mo80815n(Object obj, Collection collection) {
            Function functionM80698l = Maps.m80698l(this.f87104h, obj);
            return collection instanceof List ? Lists.m80519p((List) collection, functionM80698l) : Collections2.m79781j(collection, functionM80698l);
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean put(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
        public boolean remove(Object obj, Object obj2) {
            return mo80227s(obj).remove(obj2);
        }

        @Override // com.google.common.collect.Multimap
        public int size() {
            return this.f87103g.size();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static class UnmodifiableListMultimap<K, V> extends UnmodifiableMultimap<K, V> implements ListMultimap<K, V> {
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public ListMultimap mo79608I() {
            return (ListMultimap) super.mo79608I();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public List mo80228v(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public List mo80227s(Object obj) {
            return Collections.unmodifiableList(mo80088M().mo80227s(obj));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class UnmodifiableMultimap<K, V> extends ForwardingMultimap<K, V> implements Serializable {

        /* JADX INFO: renamed from: b */
        final Multimap f87106b;

        /* JADX INFO: renamed from: c */
        transient Collection f87107c;

        /* JADX INFO: renamed from: d */
        transient Set f87108d;

        /* JADX INFO: renamed from: f */
        transient Collection f87109f;

        /* JADX INFO: renamed from: g */
        transient Map f87110g;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Multimap mo79608I() {
            return this.f87106b;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public Collection mo80228v(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: b */
        public Collection mo79632b() {
            Collection collection = this.f87107c;
            if (collection != null) {
                return collection;
            }
            Collection collectionM80807g = Multimaps.m80807g(this.f87106b.mo79632b());
            this.f87107c = collectionM80807g;
            return collectionM80807g;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public Collection mo80227s(Object obj) {
            return Multimaps.m80808h(this.f87106b.mo80227s(obj));
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public Set keySet() {
            Set set = this.f87108d;
            if (set != null) {
                return set;
            }
            Set setUnmodifiableSet = Collections.unmodifiableSet(this.f87106b.keySet());
            this.f87108d = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean put(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        public Collection values() {
            Collection collection = this.f87109f;
            if (collection != null) {
                return collection;
            }
            Collection collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.f87106b.values());
            this.f87109f = collectionUnmodifiableCollection;
            return collectionUnmodifiableCollection;
        }

        @Override // com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: x */
        public Map mo79621x() {
            Map map = this.f87110g;
            if (map != null) {
                return map;
            }
            Map mapUnmodifiableMap = Collections.unmodifiableMap(Maps.m80676R(this.f87106b.mo79621x(), new Function<Collection<V>, Collection<V>>(this) { // from class: com.google.common.collect.Multimaps.UnmodifiableMultimap.1
                @Override // com.google.common.base.Function
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Collection apply(Collection collection) {
                    return Multimaps.m80808h(collection);
                }
            }));
            this.f87110g = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static class UnmodifiableSetMultimap<K, V> extends UnmodifiableMultimap<K, V> implements SetMultimap<K, V> {
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public SetMultimap mo79608I() {
            return (SetMultimap) super.mo79608I();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public Set mo80228v(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: b */
        public Set mo79632b() {
            return Maps.m80680V(mo79608I().mo79632b());
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public Set mo80227s(Object obj) {
            return Collections.unmodifiableSet(mo79608I().mo80227s(obj));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static class UnmodifiableSortedSetMultimap<K, V> extends UnmodifiableSetMultimap<K, V> implements SortedSetMultimap<K, V> {
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public SortedSetMultimap mo79608I() {
            return (SortedSetMultimap) super.mo79608I();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: a */
        public SortedSet mo80228v(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
        /* JADX INFO: renamed from: get */
        public SortedSet mo80227s(Object obj) {
            return Collections.unmodifiableSortedSet(mo79608I().mo80227s(obj));
        }
    }

    /* JADX INFO: renamed from: c */
    static boolean m80803c(Multimap multimap, Object obj) {
        if (obj == multimap) {
            return true;
        }
        if (obj instanceof Multimap) {
            return multimap.mo79621x().equals(((Multimap) obj).mo79621x());
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static ListMultimap m80804d(Map map, Supplier supplier) {
        return new CustomListMultimap(map, supplier);
    }

    /* JADX INFO: renamed from: e */
    public static ListMultimap m80805e(ListMultimap listMultimap, Maps.EntryTransformer entryTransformer) {
        return new TransformedEntriesListMultimap(listMultimap, entryTransformer);
    }

    /* JADX INFO: renamed from: f */
    public static ListMultimap m80806f(ListMultimap listMultimap, Function function) {
        Preconditions.m79303q(function);
        return m80805e(listMultimap, Maps.m80693g(function));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static Collection m80807g(Collection collection) {
        return collection instanceof Set ? Maps.m80680V((Set) collection) : new Maps.UnmodifiableEntries(Collections.unmodifiableCollection(collection));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static Collection m80808h(Collection collection) {
        if (collection instanceof SortedSet) {
            return Collections.unmodifiableSortedSet((SortedSet) collection);
        }
        if (collection instanceof Set) {
            return Collections.unmodifiableSet((Set) collection);
        }
        return collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }
}
