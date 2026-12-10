package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class TreeRangeMap<K extends Comparable, V> implements RangeMap<K, V> {

    /* JADX INFO: renamed from: c */
    private static final RangeMap f87408c = new RangeMap<Comparable<?>, Object>() { // from class: com.google.common.collect.TreeRangeMap.1
        @Override // com.google.common.collect.RangeMap
        /* JADX INFO: renamed from: a */
        public Map mo80277a() {
            return Collections.emptyMap();
        }
    };

    /* JADX INFO: renamed from: b */
    private final NavigableMap f87409b;

    private final class AsMapOfRanges extends Maps.IteratorBasedAbstractMap<Range<K>, V> {

        /* JADX INFO: renamed from: b */
        final Iterable f87410b;

        AsMapOfRanges(Iterable iterable) {
            this.f87410b = iterable;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* JADX INFO: renamed from: a */
        Iterator mo79747a() {
            return this.f87410b.iterator();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            if (!(obj instanceof Range)) {
                return null;
            }
            Range range = (Range) obj;
            RangeMapEntry rangeMapEntry = (RangeMapEntry) TreeRangeMap.this.f87409b.get(range.f87173b);
            if (rangeMapEntry == null || !rangeMapEntry.getKey().equals(range)) {
                return null;
            }
            return rangeMapEntry.getValue();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return TreeRangeMap.this.f87409b.size();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class RangeMapEntry<K extends Comparable, V> extends AbstractMapEntry<Range<K>, V> {

        /* JADX INFO: renamed from: b */
        private final Range f87412b;

        /* JADX INFO: renamed from: c */
        private final Object f87413c;

        RangeMapEntry(Cut cut, Cut cut2, Object obj) {
            this(Range.m80926i(cut, cut2), obj);
        }

        RangeMapEntry(Range range, Object obj) {
            this.f87412b = range;
            this.f87413c = obj;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Range getKey() {
            return this.f87412b;
        }

        /* JADX INFO: renamed from: c */
        Cut m81183c() {
            return this.f87412b.f87173b;
        }

        /* JADX INFO: renamed from: g */
        Cut m81184g() {
            return this.f87412b.f87174c;
        }

        @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
        public Object getValue() {
            return this.f87413c;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class SubRangeMap implements RangeMap<K, V> {

        /* JADX INFO: renamed from: b */
        private final Range f87414b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ TreeRangeMap f87415c;

        /* JADX INFO: renamed from: com.google.common.collect.TreeRangeMap$SubRangeMap$1 */
        class C112501 extends TreeRangeMap<Comparable, Object>.SubRangeMap.SubRangeMapAsMap {

            /* JADX INFO: renamed from: c */
            final /* synthetic */ SubRangeMap f87416c;

            @Override // com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap
            /* JADX INFO: renamed from: b */
            Iterator mo81187b() {
                if (this.f87416c.f87414b.m80945r()) {
                    return Iterators.m80435m();
                }
                final Iterator<V> it = this.f87416c.f87415c.f87409b.headMap(this.f87416c.f87414b.f87174c, false).descendingMap().values().iterator();
                return new AbstractIterator<Map.Entry<Range<Comparable>, Object>>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.1.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.AbstractIterator
                    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                    public Map.Entry mo79611a() {
                        if (!it.hasNext()) {
                            return (Map.Entry) m79612b();
                        }
                        RangeMapEntry rangeMapEntry = (RangeMapEntry) it.next();
                        return rangeMapEntry.m81184g().compareTo(C112501.this.f87416c.f87414b.f87173b) <= 0 ? (Map.Entry) m79612b() : Maps.m80707u(rangeMapEntry.getKey().m80943p(C112501.this.f87416c.f87414b), rangeMapEntry.getValue());
                    }
                };
            }
        }

        /* JADX INFO: loaded from: classes6.dex */
        class SubRangeMapAsMap extends AbstractMap<Range<K>, V> {
            SubRangeMapAsMap() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public boolean m81190c(Predicate predicate) {
                ArrayList arrayListM80512i = Lists.m80512i();
                for (Map.Entry entry : entrySet()) {
                    if (predicate.apply(entry)) {
                        arrayListM80512i.add((Range) entry.getKey());
                    }
                }
                Iterator it = arrayListM80512i.iterator();
                while (it.hasNext()) {
                    SubRangeMap.this.f87415c.m81181d((Range) it.next());
                }
                return !arrayListM80512i.isEmpty();
            }

            /* JADX INFO: renamed from: b */
            Iterator mo81187b() {
                if (SubRangeMap.this.f87414b.m80945r()) {
                    return Iterators.m80435m();
                }
                final Iterator<V> it = SubRangeMap.this.f87415c.f87409b.tailMap((Cut) MoreObjects.m79257a((Cut) SubRangeMap.this.f87415c.f87409b.floorKey(SubRangeMap.this.f87414b.f87173b), SubRangeMap.this.f87414b.f87173b), true).values().iterator();
                return new AbstractIterator<Map.Entry<Range<K>, V>>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.3
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.AbstractIterator
                    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                    public Map.Entry mo79611a() {
                        while (it.hasNext()) {
                            RangeMapEntry rangeMapEntry = (RangeMapEntry) it.next();
                            if (rangeMapEntry.m81183c().compareTo(SubRangeMap.this.f87414b.f87174c) >= 0) {
                                return (Map.Entry) m79612b();
                            }
                            if (rangeMapEntry.m81184g().compareTo(SubRangeMap.this.f87414b.f87173b) > 0) {
                                return Maps.m80707u(rangeMapEntry.getKey().m80943p(SubRangeMap.this.f87414b), rangeMapEntry.getValue());
                            }
                        }
                        return (Map.Entry) m79612b();
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public void clear() {
                SubRangeMap.this.m81186c();
            }

            @Override // java.util.AbstractMap, java.util.Map
            public boolean containsKey(Object obj) {
                return get(obj) != null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set entrySet() {
                return new Maps.EntrySet<Range<K>, V>() { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.2
                    @Override // com.google.common.collect.Maps.EntrySet
                    /* JADX INFO: renamed from: g */
                    Map mo79648g() {
                        return SubRangeMapAsMap.this;
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean isEmpty() {
                        return !iterator().hasNext();
                    }

                    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                    public Iterator iterator() {
                        return SubRangeMapAsMap.this.mo81187b();
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean retainAll(Collection collection) {
                        return SubRangeMapAsMap.this.m81190c(Predicates.m79322j(Predicates.m79319g(collection)));
                    }

                    @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public int size() {
                        return Iterators.m80419K(iterator());
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Object get(Object obj) {
                RangeMapEntry rangeMapEntry;
                try {
                    if (obj instanceof Range) {
                        Range range = (Range) obj;
                        if (SubRangeMap.this.f87414b.m80940k(range) && !range.m80945r()) {
                            if (range.f87173b.compareTo(SubRangeMap.this.f87414b.f87173b) == 0) {
                                Map.Entry entryFloorEntry = SubRangeMap.this.f87415c.f87409b.floorEntry(range.f87173b);
                                rangeMapEntry = entryFloorEntry != null ? (RangeMapEntry) entryFloorEntry.getValue() : null;
                            } else {
                                rangeMapEntry = (RangeMapEntry) SubRangeMap.this.f87415c.f87409b.get(range.f87173b);
                            }
                            if (rangeMapEntry != null && rangeMapEntry.getKey().m80944q(SubRangeMap.this.f87414b) && rangeMapEntry.getKey().m80943p(SubRangeMap.this.f87414b).equals(range)) {
                                return rangeMapEntry.getValue();
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Set keySet() {
                return new Maps.KeySet<Range<K>, V>(this) { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.1
                    @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean remove(Object obj) {
                        return SubRangeMapAsMap.this.remove(obj) != null;
                    }

                    @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                    public boolean retainAll(Collection collection) {
                        return SubRangeMapAsMap.this.m81190c(Predicates.m79317e(Predicates.m79322j(Predicates.m79319g(collection)), Maps.m80709w()));
                    }
                };
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Object remove(Object obj) {
                Object obj2 = get(obj);
                if (obj2 == null) {
                    return null;
                }
                Objects.requireNonNull(obj);
                SubRangeMap.this.f87415c.m81181d((Range) obj);
                return obj2;
            }

            @Override // java.util.AbstractMap, java.util.Map
            public Collection values() {
                return new Maps.Values<Range<K>, V>(this) { // from class: com.google.common.collect.TreeRangeMap.SubRangeMap.SubRangeMapAsMap.4
                    @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                    public boolean removeAll(Collection collection) {
                        return SubRangeMapAsMap.this.m81190c(Predicates.m79317e(Predicates.m79319g(collection), Maps.m80683Y()));
                    }

                    @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                    public boolean retainAll(Collection collection) {
                        return SubRangeMapAsMap.this.m81190c(Predicates.m79317e(Predicates.m79322j(Predicates.m79319g(collection)), Maps.m80683Y()));
                    }
                };
            }
        }

        @Override // com.google.common.collect.RangeMap
        /* JADX INFO: renamed from: a */
        public Map mo80277a() {
            return new SubRangeMapAsMap();
        }

        /* JADX INFO: renamed from: c */
        public void m81186c() {
            this.f87415c.m81181d(this.f87414b);
        }

        public boolean equals(Object obj) {
            if (obj instanceof RangeMap) {
                return mo80277a().equals(((RangeMap) obj).mo80277a());
            }
            return false;
        }

        public int hashCode() {
            return mo80277a().hashCode();
        }

        public String toString() {
            return mo80277a().toString();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m81180c(Cut cut, Cut cut2, Object obj) {
        this.f87409b.put(cut, new RangeMapEntry(cut, cut2, obj));
    }

    @Override // com.google.common.collect.RangeMap
    /* JADX INFO: renamed from: a */
    public Map mo80277a() {
        return new AsMapOfRanges(this.f87409b.values());
    }

    /* JADX INFO: renamed from: d */
    public void m81181d(Range range) {
        if (range.m80945r()) {
            return;
        }
        Map.Entry entryLowerEntry = this.f87409b.lowerEntry(range.f87173b);
        if (entryLowerEntry != null) {
            RangeMapEntry rangeMapEntry = (RangeMapEntry) entryLowerEntry.getValue();
            if (rangeMapEntry.m81184g().compareTo(range.f87173b) > 0) {
                if (rangeMapEntry.m81184g().compareTo(range.f87174c) > 0) {
                    m81180c(range.f87174c, rangeMapEntry.m81184g(), ((RangeMapEntry) entryLowerEntry.getValue()).getValue());
                }
                m81180c(rangeMapEntry.m81183c(), range.f87173b, ((RangeMapEntry) entryLowerEntry.getValue()).getValue());
            }
        }
        Map.Entry entryLowerEntry2 = this.f87409b.lowerEntry(range.f87174c);
        if (entryLowerEntry2 != null) {
            RangeMapEntry rangeMapEntry2 = (RangeMapEntry) entryLowerEntry2.getValue();
            if (rangeMapEntry2.m81184g().compareTo(range.f87174c) > 0) {
                m81180c(range.f87174c, rangeMapEntry2.m81184g(), ((RangeMapEntry) entryLowerEntry2.getValue()).getValue());
            }
        }
        this.f87409b.subMap(range.f87173b, range.f87174c).clear();
    }

    public boolean equals(Object obj) {
        if (obj instanceof RangeMap) {
            return mo80277a().equals(((RangeMap) obj).mo80277a());
        }
        return false;
    }

    public int hashCode() {
        return mo80277a().hashCode();
    }

    public String toString() {
        return this.f87409b.values().toString();
    }
}
