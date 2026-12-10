package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes14.dex */
@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public final class ImmutableRangeSet<C extends Comparable> extends AbstractRangeSet<C> implements Serializable {

    /* JADX INFO: renamed from: c */
    private static final ImmutableRangeSet f86745c = new ImmutableRangeSet(ImmutableList.m80208z());

    /* JADX INFO: renamed from: d */
    private static final ImmutableRangeSet f86746d = new ImmutableRangeSet(ImmutableList.m80194A(Range.m80922a()));

    /* JADX INFO: renamed from: b */
    private final transient ImmutableList f86747b;

    /* JADX INFO: loaded from: classes4.dex */
    private final class AsSet extends ImmutableSortedSet<C> {

        /* JADX INFO: renamed from: g */
        private final DiscreteDomain f86752g;

        /* JADX INFO: renamed from: h */
        private transient Integer f86753h;

        AsSet(DiscreteDomain discreteDomain) {
            super(Ordering.m80903f());
            this.f86752g = discreteDomain;
        }

        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: M */
        ImmutableSortedSet mo79921M() {
            return new DescendingImmutableSortedSet(this);
        }

        @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
        /* JADX INFO: renamed from: N */
        public UnmodifiableIterator descendingIterator() {
            return new AbstractIterator<C>() { // from class: com.google.common.collect.ImmutableRangeSet.AsSet.2

                /* JADX INFO: renamed from: d */
                final Iterator f86758d;

                /* JADX INFO: renamed from: f */
                Iterator f86759f = Iterators.m80435m();

                {
                    this.f86758d = ImmutableRangeSet.this.f86747b.mo80209F().iterator();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Comparable mo79611a() {
                    while (!this.f86759f.hasNext()) {
                        if (!this.f86758d.hasNext()) {
                            return (Comparable) m79612b();
                        }
                        this.f86759f = ContiguousSet.m79920g0((Range) this.f86758d.next(), AsSet.this.f86752g).descendingIterator();
                    }
                    return (Comparable) this.f86759f.next();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                return ImmutableRangeSet.this.mo79703b((Comparable) obj);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return ImmutableRangeSet.this.f86747b.mo79766j();
        }

        @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        /* JADX INFO: renamed from: k */
        public UnmodifiableIterator iterator() {
            return new AbstractIterator<C>() { // from class: com.google.common.collect.ImmutableRangeSet.AsSet.1

                /* JADX INFO: renamed from: d */
                final Iterator f86755d;

                /* JADX INFO: renamed from: f */
                Iterator f86756f = Iterators.m80435m();

                {
                    this.f86755d = ImmutableRangeSet.this.f86747b.iterator();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public Comparable mo79611a() {
                    while (!this.f86756f.hasNext()) {
                        if (!this.f86755d.hasNext()) {
                            return (Comparable) m79612b();
                        }
                        this.f86756f = ContiguousSet.m79920g0((Range) this.f86755d.next(), AsSet.this.f86752g).iterator();
                    }
                    return (Comparable) this.f86756f.next();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet mo79924T(Comparable comparable, boolean z2) {
            return m80292n0(Range.m80934z(comparable, BoundType.m79761b(z2)));
        }

        /* JADX INFO: renamed from: n0 */
        ImmutableSortedSet m80292n0(Range range) {
            return ImmutableRangeSet.this.m80288m(range).m80285f(this.f86752g);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet mo79927Z(Comparable comparable, boolean z2, Comparable comparable2, boolean z3) {
            return (z2 || z3 || Range.m80925f(comparable, comparable2) != 0) ? m80292n0(Range.m80931w(comparable, BoundType.m79761b(z2), comparable2, BoundType.m79761b(z3))) : ImmutableSortedSet.m80368U();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ImmutableSortedSet
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public ImmutableSortedSet mo79930d0(Comparable comparable, boolean z2) {
            return m80292n0(Range.m80927j(comparable, BoundType.m79761b(z2)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.f86753h;
            if (numValueOf == null) {
                UnmodifiableIterator it = ImmutableRangeSet.this.f86747b.iterator();
                long size = 0;
                while (it.hasNext()) {
                    size += (long) ContiguousSet.m79920g0((Range) it.next(), this.f86752g).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(Ints.m81719m(size));
                this.f86753h = numValueOf;
            }
            return numValueOf.intValue();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return ImmutableRangeSet.this.f86747b.toString();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class AsSetSerializedForm<C extends Comparable> implements Serializable {
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class Builder<C extends Comparable<?>> {
    }

    /* JADX INFO: loaded from: classes9.dex */
    private final class ComplementRanges extends ImmutableList<Range<C>> {

        /* JADX INFO: renamed from: d */
        private final boolean f86761d;

        /* JADX INFO: renamed from: f */
        private final boolean f86762f;

        /* JADX INFO: renamed from: g */
        private final int f86763g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ ImmutableRangeSet f86764h;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Range get(int i3) {
            Cut cutM79943c;
            Preconditions.m79301o(i3, this.f86763g);
            if (this.f86761d) {
                cutM79943c = i3 == 0 ? Cut.m79943c() : ((Range) this.f86764h.f86747b.get(i3 - 1)).f87174c;
            } else {
                cutM79943c = ((Range) this.f86764h.f86747b.get(i3)).f87174c;
            }
            return Range.m80926i(cutM79943c, (this.f86762f && i3 == this.f86763g + (-1)) ? Cut.m79941a() : ((Range) this.f86764h.f86747b.get(i3 + (!this.f86761d ? 1 : 0))).f87173b);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86763g;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class SerializedForm<C extends Comparable> implements Serializable {
    }

    ImmutableRangeSet(ImmutableList immutableList) {
        this.f86747b = immutableList;
    }

    /* JADX INFO: renamed from: g */
    private ImmutableList m80281g(final Range range) {
        if (this.f86747b.isEmpty() || range.m80945r()) {
            return ImmutableList.m80208z();
        }
        if (range.m80940k(m80287k())) {
            return this.f86747b;
        }
        final int iM81009a = range.m80941n() ? SortedLists.m81009a(this.f86747b, Range.m80921A(), range.f87173b, SortedLists.KeyPresentBehavior.FIRST_AFTER, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : 0;
        final int iM81009a2 = (range.m80942o() ? SortedLists.m81009a(this.f86747b, Range.m80930t(), range.f87174c, SortedLists.KeyPresentBehavior.FIRST_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_HIGHER) : this.f86747b.size()) - iM81009a;
        return iM81009a2 == 0 ? ImmutableList.m80208z() : new ImmutableList<Range<C>>() { // from class: com.google.common.collect.ImmutableRangeSet.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.List
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public Range get(int i3) {
                Preconditions.m79301o(i3, iM81009a2);
                return (i3 == 0 || i3 == iM81009a2 + (-1)) ? ((Range) ImmutableRangeSet.this.f86747b.get(i3 + iM81009a)).m80943p(range) : (Range) ImmutableRangeSet.this.f86747b.get(i3 + iM81009a);
            }

            @Override // com.google.common.collect.ImmutableCollection
            /* JADX INFO: renamed from: j */
            boolean mo79766j() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return iM81009a2;
            }
        };
    }

    /* JADX INFO: renamed from: j */
    public static ImmutableRangeSet m80282j() {
        return f86745c;
    }

    @Override // com.google.common.collect.AbstractRangeSet
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo79703b(Comparable comparable) {
        return super.mo79703b(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractRangeSet
    /* JADX INFO: renamed from: c */
    public Range mo79704c(Comparable comparable) {
        int iM81010b = SortedLists.m81010b(this.f86747b, Range.m80930t(), Cut.m79944d(comparable), Ordering.m80903f(), SortedLists.KeyPresentBehavior.ANY_PRESENT, SortedLists.KeyAbsentBehavior.NEXT_LOWER);
        if (iM81010b == -1) {
            return null;
        }
        Range range = (Range) this.f86747b.get(iM81010b);
        if (range.m80939g(comparable)) {
            return range;
        }
        return null;
    }

    @Override // com.google.common.collect.RangeSet
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ImmutableSet mo80283a() {
        return this.f86747b.isEmpty() ? ImmutableSet.m80298A() : new RegularImmutableSortedSet(this.f86747b, Range.m80932x());
    }

    @Override // com.google.common.collect.AbstractRangeSet
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public ImmutableSortedSet m80285f(DiscreteDomain discreteDomain) {
        Preconditions.m79303q(discreteDomain);
        if (m80286i()) {
            return ImmutableSortedSet.m80368U();
        }
        Range rangeM80938e = m80287k().m80938e(discreteDomain);
        if (!rangeM80938e.m80941n()) {
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if (!rangeM80938e.m80942o()) {
            try {
                discreteDomain.mo79992b();
            } catch (NoSuchElementException unused) {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new AsSet(discreteDomain);
    }

    /* JADX INFO: renamed from: i */
    public boolean m80286i() {
        return this.f86747b.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public Range m80287k() {
        if (this.f86747b.isEmpty()) {
            throw new NoSuchElementException();
        }
        Cut cut = ((Range) this.f86747b.get(0)).f87173b;
        ImmutableList immutableList = this.f86747b;
        return Range.m80926i(cut, ((Range) immutableList.get(immutableList.size() - 1)).f87174c);
    }

    /* JADX INFO: renamed from: m */
    public ImmutableRangeSet m80288m(Range range) {
        if (!m80286i()) {
            Range rangeM80287k = m80287k();
            if (range.m80940k(rangeM80287k)) {
                return this;
            }
            if (range.m80944q(rangeM80287k)) {
                return new ImmutableRangeSet(m80281g(range));
            }
        }
        return m80282j();
    }
}
