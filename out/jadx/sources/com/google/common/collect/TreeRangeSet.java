package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;

/* JADX INFO: loaded from: classes14.dex */
@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public class TreeRangeSet<C extends Comparable<?>> extends AbstractRangeSet<C> implements Serializable {

    /* JADX INFO: renamed from: b */
    final NavigableMap f87425b;

    /* JADX INFO: renamed from: c */
    private transient Set f87426c;

    /* JADX INFO: loaded from: classes9.dex */
    final class AsRanges extends ForwardingCollection<Range<C>> implements Set<Range<C>> {

        /* JADX INFO: renamed from: b */
        final Collection f87427b;

        AsRanges(TreeRangeSet treeRangeSet, Collection collection) {
            this.f87427b = collection;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* JADX INFO: renamed from: B */
        public Collection mo80088M() {
            return this.f87427b;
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

    /* JADX INFO: loaded from: classes7.dex */
    private final class Complement extends TreeRangeSet<C> {
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class ComplementRangesByLowerBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {

        /* JADX INFO: renamed from: b */
        private final NavigableMap f87428b;

        /* JADX INFO: renamed from: c */
        private final NavigableMap f87429c;

        /* JADX INFO: renamed from: d */
        private final Range f87430d;

        private ComplementRangesByLowerBound(NavigableMap navigableMap, Range range) {
            this.f87428b = navigableMap;
            this.f87429c = new RangesByUpperBound(navigableMap);
            this.f87430d = range;
        }

        /* JADX INFO: renamed from: h */
        private NavigableMap m81193h(Range range) {
            if (!this.f87430d.m80944q(range)) {
                return ImmutableSortedMap.m80330H();
            }
            return new ComplementRangesByLowerBound(this.f87428b, range.m80943p(this.f87430d));
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* JADX INFO: renamed from: a */
        Iterator mo79747a() {
            Collection collectionValues;
            Cut cutM79943c;
            if (this.f87430d.m80941n()) {
                collectionValues = this.f87429c.tailMap((Cut) this.f87430d.m80947v(), this.f87430d.m80946u() == BoundType.CLOSED).values();
            } else {
                collectionValues = this.f87429c.values();
            }
            PeekingIterator peekingIteratorM80413E = Iterators.m80413E(collectionValues.iterator());
            if (this.f87430d.m80939g(Cut.m79943c()) && (!peekingIteratorM80413E.hasNext() || ((Range) peekingIteratorM80413E.peek()).f87173b != Cut.m79943c())) {
                cutM79943c = Cut.m79943c();
            } else {
                if (!peekingIteratorM80413E.hasNext()) {
                    return Iterators.m80435m();
                }
                cutM79943c = ((Range) peekingIteratorM80413E.next()).f87174c;
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>(cutM79943c, peekingIteratorM80413E) { // from class: com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.1

                /* JADX INFO: renamed from: d */
                Cut f87431d;

                /* JADX INFO: renamed from: f */
                final /* synthetic */ Cut f87432f;

                /* JADX INFO: renamed from: g */
                final /* synthetic */ PeekingIterator f87433g;

                {
                    this.f87432f = cutM79943c;
                    this.f87433g = peekingIteratorM80413E;
                    this.f87431d = cutM79943c;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Map.Entry mo79611a() {
                    Range rangeM80926i;
                    if (ComplementRangesByLowerBound.this.f87430d.f87174c.mo79951n(this.f87431d) || this.f87431d == Cut.m79941a()) {
                        return (Map.Entry) m79612b();
                    }
                    if (this.f87433g.hasNext()) {
                        Range range = (Range) this.f87433g.next();
                        rangeM80926i = Range.m80926i(this.f87431d, range.f87173b);
                        this.f87431d = range.f87174c;
                    } else {
                        rangeM80926i = Range.m80926i(this.f87431d, Cut.m79941a());
                        this.f87431d = Cut.m79941a();
                    }
                    return Maps.m80707u(rangeM80926i.f87173b, rangeM80926i);
                }
            };
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        /* JADX INFO: renamed from: b */
        Iterator mo79700b() {
            Cut cut;
            PeekingIterator peekingIteratorM80413E = Iterators.m80413E(this.f87429c.headMap(this.f87430d.m80942o() ? (Cut) this.f87430d.m80936C() : Cut.m79941a(), this.f87430d.m80942o() && this.f87430d.m80935B() == BoundType.CLOSED).descendingMap().values().iterator());
            if (peekingIteratorM80413E.hasNext()) {
                cut = ((Range) peekingIteratorM80413E.peek()).f87174c == Cut.m79941a() ? ((Range) peekingIteratorM80413E.next()).f87173b : (Cut) this.f87428b.higherKey(((Range) peekingIteratorM80413E.peek()).f87174c);
            } else {
                if (!this.f87430d.m80939g(Cut.m79943c()) || this.f87428b.containsKey(Cut.m79943c())) {
                    return Iterators.m80435m();
                }
                cut = (Cut) this.f87428b.higherKey(Cut.m79943c());
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>((Cut) MoreObjects.m79257a(cut, Cut.m79941a()), peekingIteratorM80413E) { // from class: com.google.common.collect.TreeRangeSet.ComplementRangesByLowerBound.2

                /* JADX INFO: renamed from: d */
                Cut f87435d;

                /* JADX INFO: renamed from: f */
                final /* synthetic */ Cut f87436f;

                /* JADX INFO: renamed from: g */
                final /* synthetic */ PeekingIterator f87437g;

                {
                    this.f87436f = cut;
                    this.f87437g = peekingIteratorM80413E;
                    this.f87435d = cut;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Map.Entry mo79611a() {
                    if (this.f87435d == Cut.m79943c()) {
                        return (Map.Entry) m79612b();
                    }
                    if (this.f87437g.hasNext()) {
                        Range range = (Range) this.f87437g.next();
                        Range rangeM80926i = Range.m80926i(range.f87174c, this.f87435d);
                        this.f87435d = range.f87173b;
                        if (ComplementRangesByLowerBound.this.f87430d.f87173b.mo79951n(rangeM80926i.f87173b)) {
                            return Maps.m80707u(rangeM80926i.f87173b, rangeM80926i);
                        }
                    } else if (ComplementRangesByLowerBound.this.f87430d.f87173b.mo79951n(Cut.m79943c())) {
                        Range rangeM80926i2 = Range.m80926i(Cut.m79943c(), this.f87435d);
                        this.f87435d = Cut.m79943c();
                        return Maps.m80707u(Cut.m79943c(), rangeM80926i2);
                    }
                    return (Map.Entry) m79612b();
                }
            };
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return Ordering.m80903f();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    Map.Entry entryFirstEntry = tailMap(cut, true).firstEntry();
                    if (entryFirstEntry != null && ((Cut) entryFirstEntry.getKey()).equals(cut)) {
                        return (Range) entryFirstEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Cut cut, boolean z2) {
            return m81193h(Range.m80934z(cut, BoundType.m79761b(z2)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Cut cut, boolean z2, Cut cut2, boolean z3) {
            return m81193h(Range.m80931w(cut, BoundType.m79761b(z2), cut2, BoundType.m79761b(z3)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Cut cut, boolean z2) {
            return m81193h(Range.m80927j(cut, BoundType.m79761b(z2)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.m80419K(mo79747a());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @VisibleForTesting
    static final class RangesByUpperBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {

        /* JADX INFO: renamed from: b */
        private final NavigableMap f87439b;

        /* JADX INFO: renamed from: c */
        private final Range f87440c;

        RangesByUpperBound(NavigableMap navigableMap) {
            this.f87439b = navigableMap;
            this.f87440c = Range.m80922a();
        }

        private RangesByUpperBound(NavigableMap navigableMap, Range range) {
            this.f87439b = navigableMap;
            this.f87440c = range;
        }

        /* JADX INFO: renamed from: h */
        private NavigableMap m81201h(Range range) {
            return range.m80944q(this.f87440c) ? new RangesByUpperBound(this.f87439b, range.m80943p(this.f87440c)) : ImmutableSortedMap.m80330H();
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* JADX INFO: renamed from: a */
        Iterator mo79747a() {
            Map.Entry entryLowerEntry;
            final Iterator it;
            if (this.f87440c.m80941n() && (entryLowerEntry = this.f87439b.lowerEntry((Cut) this.f87440c.m80947v())) != null) {
                it = this.f87440c.f87173b.mo79951n(((Range) entryLowerEntry.getValue()).f87174c) ? this.f87439b.tailMap((Cut) entryLowerEntry.getKey(), true).values().iterator() : this.f87439b.tailMap((Cut) this.f87440c.m80947v(), true).values().iterator();
            } else {
                it = this.f87439b.values().iterator();
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.RangesByUpperBound.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Map.Entry mo79611a() {
                    if (!it.hasNext()) {
                        return (Map.Entry) m79612b();
                    }
                    Range range = (Range) it.next();
                    return RangesByUpperBound.this.f87440c.f87174c.mo79951n(range.f87174c) ? (Map.Entry) m79612b() : Maps.m80707u(range.f87174c, range);
                }
            };
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        /* JADX INFO: renamed from: b */
        Iterator mo79700b() {
            final PeekingIterator peekingIteratorM80413E = Iterators.m80413E((this.f87440c.m80942o() ? this.f87439b.headMap((Cut) this.f87440c.m80936C(), false).descendingMap().values() : this.f87439b.descendingMap().values()).iterator());
            if (peekingIteratorM80413E.hasNext() && this.f87440c.f87174c.mo79951n(((Range) peekingIteratorM80413E.peek()).f87174c)) {
                peekingIteratorM80413E.next();
            }
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.RangesByUpperBound.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Map.Entry mo79611a() {
                    if (!peekingIteratorM80413E.hasNext()) {
                        return (Map.Entry) m79612b();
                    }
                    Range range = (Range) peekingIteratorM80413E.next();
                    return RangesByUpperBound.this.f87440c.f87173b.mo79951n(range.f87174c) ? Maps.m80707u(range.f87174c, range) : (Map.Entry) m79612b();
                }
            };
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return Ordering.m80903f();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            Map.Entry entryLowerEntry;
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    if (this.f87440c.m80939g(cut) && (entryLowerEntry = this.f87439b.lowerEntry(cut)) != null && ((Range) entryLowerEntry.getValue()).f87174c.equals(cut)) {
                        return (Range) entryLowerEntry.getValue();
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Cut cut, boolean z2) {
            return m81201h(Range.m80934z(cut, BoundType.m79761b(z2)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Cut cut, boolean z2, Cut cut2, boolean z3) {
            return m81201h(Range.m80931w(cut, BoundType.m79761b(z2), cut2, BoundType.m79761b(z3)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Cut cut, boolean z2) {
            return m81201h(Range.m80927j(cut, BoundType.m79761b(z2)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            if (this.f87440c.equals(Range.m80922a())) {
                return this.f87439b.isEmpty();
            }
            return !mo79747a().hasNext();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f87440c.equals(Range.m80922a()) ? this.f87439b.size() : Iterators.m80419K(mo79747a());
        }
    }

    private final class SubRangeSet extends TreeRangeSet<C> {

        /* JADX INFO: renamed from: d */
        private final Range f87445d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ TreeRangeSet f87446f;

        @Override // com.google.common.collect.TreeRangeSet, com.google.common.collect.AbstractRangeSet
        /* JADX INFO: renamed from: c */
        public Range mo79704c(Comparable comparable) {
            Range rangeMo79704c;
            if (this.f87445d.m80939g(comparable) && (rangeMo79704c = this.f87446f.mo79704c(comparable)) != null) {
                return rangeMo79704c.m80943p(this.f87445d);
            }
            return null;
        }
    }

    private static final class SubRangeSetRangesByLowerBound<C extends Comparable<?>> extends AbstractNavigableMap<Cut<C>, Range<C>> {

        /* JADX INFO: renamed from: b */
        private final Range f87447b;

        /* JADX INFO: renamed from: c */
        private final Range f87448c;

        /* JADX INFO: renamed from: d */
        private final NavigableMap f87449d;

        /* JADX INFO: renamed from: f */
        private final NavigableMap f87450f;

        private SubRangeSetRangesByLowerBound(Range range, Range range2, NavigableMap navigableMap) {
            this.f87447b = (Range) Preconditions.m79303q(range);
            this.f87448c = (Range) Preconditions.m79303q(range2);
            this.f87449d = (NavigableMap) Preconditions.m79303q(navigableMap);
            this.f87450f = new RangesByUpperBound(navigableMap);
        }

        /* JADX INFO: renamed from: i */
        private NavigableMap m81210i(Range range) {
            return !range.m80944q(this.f87447b) ? ImmutableSortedMap.m80330H() : new SubRangeSetRangesByLowerBound(this.f87447b.m80943p(range), this.f87448c, this.f87449d);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* JADX INFO: renamed from: a */
        Iterator mo79747a() {
            final Iterator it;
            if (!this.f87448c.m80945r() && !this.f87447b.f87174c.mo79951n(this.f87448c.f87173b)) {
                if (this.f87447b.f87173b.mo79951n(this.f87448c.f87173b)) {
                    it = this.f87450f.tailMap(this.f87448c.f87173b, false).values().iterator();
                } else {
                    it = this.f87449d.tailMap((Cut) this.f87447b.f87173b.mo79949k(), this.f87447b.m80946u() == BoundType.CLOSED).values().iterator();
                }
                final Cut cut = (Cut) Ordering.m80903f().mo80906e(this.f87447b.f87174c, Cut.m79944d(this.f87448c.f87174c));
                return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // com.google.common.collect.AbstractIterator
                    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                    public Map.Entry mo79611a() {
                        if (!it.hasNext()) {
                            return (Map.Entry) m79612b();
                        }
                        Range range = (Range) it.next();
                        if (cut.mo79951n(range.f87173b)) {
                            return (Map.Entry) m79612b();
                        }
                        Range rangeM80943p = range.m80943p(SubRangeSetRangesByLowerBound.this.f87448c);
                        return Maps.m80707u(rangeM80943p.f87173b, rangeM80943p);
                    }
                };
            }
            return Iterators.m80435m();
        }

        @Override // com.google.common.collect.AbstractNavigableMap
        /* JADX INFO: renamed from: b */
        Iterator mo79700b() {
            if (this.f87448c.m80945r()) {
                return Iterators.m80435m();
            }
            Cut cut = (Cut) Ordering.m80903f().mo80906e(this.f87447b.f87174c, Cut.m79944d(this.f87448c.f87174c));
            final Iterator it = this.f87449d.headMap((Cut) cut.mo79949k(), cut.mo79954r() == BoundType.CLOSED).descendingMap().values().iterator();
            return new AbstractIterator<Map.Entry<Cut<C>, Range<C>>>() { // from class: com.google.common.collect.TreeRangeSet.SubRangeSetRangesByLowerBound.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Map.Entry mo79611a() {
                    if (!it.hasNext()) {
                        return (Map.Entry) m79612b();
                    }
                    Range range = (Range) it.next();
                    if (SubRangeSetRangesByLowerBound.this.f87448c.f87173b.compareTo(range.f87174c) >= 0) {
                        return (Map.Entry) m79612b();
                    }
                    Range rangeM80943p = range.m80943p(SubRangeSetRangesByLowerBound.this.f87448c);
                    return SubRangeSetRangesByLowerBound.this.f87447b.m80939g(rangeM80943p.f87173b) ? Maps.m80707u(rangeM80943p.f87173b, rangeM80943p) : (Map.Entry) m79612b();
                }
            };
        }

        @Override // java.util.SortedMap
        public Comparator comparator() {
            return Ordering.m80903f();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Range get(Object obj) {
            if (obj instanceof Cut) {
                try {
                    Cut cut = (Cut) obj;
                    if (this.f87447b.m80939g(cut) && cut.compareTo(this.f87448c.f87173b) >= 0 && cut.compareTo(this.f87448c.f87174c) < 0) {
                        if (cut.equals(this.f87448c.f87173b)) {
                            Range range = (Range) Maps.m80686a0(this.f87449d.floorEntry(cut));
                            if (range != null && range.f87174c.compareTo(this.f87448c.f87173b) > 0) {
                                return range.m80943p(this.f87448c);
                            }
                        } else {
                            Range range2 = (Range) this.f87449d.get(cut);
                            if (range2 != null) {
                                return range2.m80943p(this.f87448c);
                            }
                        }
                    }
                } catch (ClassCastException unused) {
                }
            }
            return null;
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public NavigableMap headMap(Cut cut, boolean z2) {
            return m81210i(Range.m80934z(cut, BoundType.m79761b(z2)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public NavigableMap subMap(Cut cut, boolean z2, Cut cut2, boolean z3) {
            return m81210i(Range.m80931w(cut, BoundType.m79761b(z2), cut2, BoundType.m79761b(z3)));
        }

        @Override // java.util.NavigableMap
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public NavigableMap tailMap(Cut cut, boolean z2) {
            return m81210i(Range.m80927j(cut, BoundType.m79761b(z2)));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return Iterators.m80419K(mo79747a());
        }
    }

    @Override // com.google.common.collect.RangeSet
    /* JADX INFO: renamed from: a */
    public Set mo80283a() {
        Set set = this.f87426c;
        if (set != null) {
            return set;
        }
        AsRanges asRanges = new AsRanges(this, this.f87425b.values());
        this.f87426c = asRanges;
        return asRanges;
    }

    @Override // com.google.common.collect.AbstractRangeSet
    /* JADX INFO: renamed from: c */
    public Range mo79704c(Comparable comparable) {
        Preconditions.m79303q(comparable);
        Map.Entry entryFloorEntry = this.f87425b.floorEntry(Cut.m79944d(comparable));
        if (entryFloorEntry == null || !((Range) entryFloorEntry.getValue()).m80939g(comparable)) {
            return null;
        }
        return (Range) entryFloorEntry.getValue();
    }

    @Override // com.google.common.collect.AbstractRangeSet
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }
}
