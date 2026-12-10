package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class FilteredEntryMultimap<K, V> extends AbstractMultimap<K, V> implements FilteredMultimap<K, V> {

    /* JADX INFO: renamed from: g */
    final Multimap f86599g;

    /* JADX INFO: renamed from: h */
    final Predicate f86600h;

    /* JADX INFO: loaded from: classes2.dex */
    class AsMap extends Maps.ViewCachingAbstractMap<K, Collection<V>> {
        AsMap() {
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: a */
        Set mo79644a() {
            return new Maps.EntrySet<K, Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1EntrySetImpl
                @Override // com.google.common.collect.Maps.EntrySet
                /* JADX INFO: renamed from: g */
                Map mo79648g() {
                    return AsMap.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator iterator() {
                    return new AbstractIterator<Map.Entry<K, Collection<V>>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1EntrySetImpl.1

                        /* JADX INFO: renamed from: d */
                        final Iterator f86603d;

                        {
                            this.f86603d = FilteredEntryMultimap.this.f86599g.mo79621x().entrySet().iterator();
                        }

                        /* JADX INFO: Access modifiers changed from: protected */
                        @Override // com.google.common.collect.AbstractIterator
                        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                        public Map.Entry mo79611a() {
                            while (this.f86603d.hasNext()) {
                                Map.Entry entry = (Map.Entry) this.f86603d.next();
                                Object key = entry.getKey();
                                Collection collectionM80037o = FilteredEntryMultimap.m80037o((Collection) entry.getValue(), new ValuePredicate(key));
                                if (!collectionM80037o.isEmpty()) {
                                    return Maps.m80707u(key, collectionM80037o);
                                }
                            }
                            return (Map.Entry) m79612b();
                        }
                    };
                }

                @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(Collection collection) {
                    return FilteredEntryMultimap.this.m80041p(Predicates.m79319g(collection));
                }

                @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection collection) {
                    return FilteredEntryMultimap.this.m80041p(Predicates.m79322j(Predicates.m79319g(collection)));
                }

                @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return Iterators.m80419K(iterator());
                }
            };
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: b */
        Set mo79651h() {
            return new Maps.KeySet<K, Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1KeySetImpl
                @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean remove(Object obj) {
                    return AsMap.this.remove(obj) != null;
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(Collection collection) {
                    return FilteredEntryMultimap.this.m80041p(Maps.m80712z(Predicates.m79319g(collection)));
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection collection) {
                    return FilteredEntryMultimap.this.m80041p(Maps.m80712z(Predicates.m79322j(Predicates.m79319g(collection))));
                }
            };
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* JADX INFO: renamed from: c */
        Collection mo80043c() {
            return new Maps.Values<K, Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1ValuesImpl
                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean remove(Object obj) {
                    if (!(obj instanceof Collection)) {
                        return false;
                    }
                    Collection collection = (Collection) obj;
                    Iterator<Map.Entry<K, V>> it = FilteredEntryMultimap.this.f86599g.mo79621x().entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<K, V> next = it.next();
                        Collection collectionM80037o = FilteredEntryMultimap.m80037o((Collection) next.getValue(), new ValuePredicate(next.getKey()));
                        if (!collectionM80037o.isEmpty() && collection.equals(collectionM80037o)) {
                            if (collectionM80037o.size() == ((Collection) next.getValue()).size()) {
                                it.remove();
                                return true;
                            }
                            collectionM80037o.clear();
                            return true;
                        }
                    }
                    return false;
                }

                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean removeAll(Collection collection) {
                    return FilteredEntryMultimap.this.m80041p(Maps.m80688b0(Predicates.m79319g(collection)));
                }

                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean retainAll(Collection collection) {
                    return FilteredEntryMultimap.this.m80041p(Maps.m80688b0(Predicates.m79322j(Predicates.m79319g(collection))));
                }
            };
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            FilteredEntryMultimap.this.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Collection get(Object obj) {
            Collection collection = (Collection) FilteredEntryMultimap.this.f86599g.mo79621x().get(obj);
            if (collection == null) {
                return null;
            }
            Collection collectionM80037o = FilteredEntryMultimap.m80037o(collection, new ValuePredicate(obj));
            if (collectionM80037o.isEmpty()) {
                return null;
            }
            return collectionM80037o;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Collection remove(Object obj) {
            Collection collection = (Collection) FilteredEntryMultimap.this.f86599g.mo79621x().get(obj);
            if (collection == null) {
                return null;
            }
            ArrayList arrayListM80512i = Lists.m80512i();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (FilteredEntryMultimap.this.m80038q(obj, next)) {
                    it.remove();
                    arrayListM80512i.add(next);
                }
            }
            if (arrayListM80512i.isEmpty()) {
                return null;
            }
            return FilteredEntryMultimap.this.f86599g instanceof SetMultimap ? Collections.unmodifiableSet(Sets.m80994l(arrayListM80512i)) : Collections.unmodifiableList(arrayListM80512i);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    class Keys extends Multimaps.Keys<K, V> {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ FilteredEntryMultimap f86607f;

        /* JADX INFO: renamed from: com.google.common.collect.FilteredEntryMultimap$Keys$1 */
        /* JADX INFO: loaded from: classes5.dex */
        class C111001 extends Multisets.EntrySet<K> {
            C111001() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: j */
            public static /* synthetic */ boolean m80048j(Predicate predicate, Map.Entry entry) {
                return predicate.apply(Multisets.m80828g(entry.getKey(), ((Collection) entry.getValue()).size()));
            }

            /* JADX INFO: renamed from: k */
            private boolean m80049k(final Predicate predicate) {
                return Keys.this.f86607f.m80041p(new Predicate() { // from class: com.google.common.collect.a
                    @Override // com.google.common.base.Predicate
                    public final boolean apply(Object obj) {
                        return FilteredEntryMultimap.Keys.C111001.m80048j(predicate, (Map.Entry) obj);
                    }
                });
            }

            @Override // com.google.common.collect.Multisets.EntrySet
            /* JADX INFO: renamed from: g */
            Multiset mo79699g() {
                return Keys.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator iterator() {
                return Keys.this.mo79683g();
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection collection) {
                return m80049k(Predicates.m79319g(collection));
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection collection) {
                return m80049k(Predicates.m79322j(Predicates.m79319g(collection)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return Keys.this.f86607f.keySet().size();
            }
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public Set entrySet() {
            return new C111001();
        }

        @Override // com.google.common.collect.Multimaps.Keys, com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* JADX INFO: renamed from: w1 */
        public int mo79688w1(Object obj, int i3) {
            CollectPreconditions.m79768b(i3, "occurrences");
            if (i3 == 0) {
                return mo79679R1(obj);
            }
            Collection collection = (Collection) this.f86607f.f86599g.mo79621x().get(obj);
            int i4 = 0;
            if (collection == null) {
                return 0;
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (this.f86607f.m80038q(obj, it.next()) && (i4 = i4 + 1) <= i3) {
                    it.remove();
                }
            }
            return i4;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    final class ValuePredicate implements Predicate<V> {

        /* JADX INFO: renamed from: b */
        private final Object f86609b;

        ValuePredicate(Object obj) {
            this.f86609b = obj;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(Object obj) {
            return FilteredEntryMultimap.this.m80038q(this.f86609b, obj);
        }
    }

    /* JADX INFO: renamed from: o */
    static Collection m80037o(Collection collection, Predicate predicate) {
        return collection instanceof Set ? Sets.m80986d((Set) collection, predicate) : Collections2.m79775d(collection, predicate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public boolean m80038q(Object obj, Object obj2) {
        return this.f86600h.apply(Maps.m80707u(obj, obj2));
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    public Collection mo80228v(Object obj) {
        return (Collection) MoreObjects.m79257a((Collection) mo79621x().remove(obj), m80042r());
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: c */
    Map mo79633c() {
        return new AsMap();
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        mo79632b().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return mo79621x().get(obj) != null;
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: d */
    Collection mo79634d() {
        return m80037o(this.f86599g.mo79632b(), this.f86600h);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: e */
    Set mo79635e() {
        return mo79621x().keySet();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: f */
    Collection mo79636f() {
        return new FilteredMultimapValues(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: g */
    Iterator mo79637g() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    public Collection mo80227s(Object obj) {
        return m80037o(this.f86599g.mo80227s(obj), new ValuePredicate(obj));
    }

    @Override // com.google.common.collect.FilteredMultimap
    /* JADX INFO: renamed from: j */
    public Predicate mo80039j() {
        return this.f86600h;
    }

    @Override // com.google.common.collect.FilteredMultimap
    /* JADX INFO: renamed from: k */
    public Multimap mo80040k() {
        return this.f86599g;
    }

    /* JADX INFO: renamed from: p */
    boolean m80041p(Predicate predicate) {
        Iterator<Map.Entry<K, V>> it = this.f86599g.mo79621x().entrySet().iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            K key = next.getKey();
            Collection collectionM80037o = m80037o((Collection) next.getValue(), new ValuePredicate(key));
            if (!collectionM80037o.isEmpty() && predicate.apply(Maps.m80707u(key, collectionM80037o))) {
                if (collectionM80037o.size() == ((Collection) next.getValue()).size()) {
                    it.remove();
                } else {
                    collectionM80037o.clear();
                }
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: r */
    Collection m80042r() {
        return this.f86599g instanceof SetMultimap ? Collections.emptySet() : Collections.emptyList();
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return mo79632b().size();
    }
}
