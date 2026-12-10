package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class RegularContiguousSet<C extends Comparable> extends ContiguousSet<C> {

    /* JADX INFO: renamed from: h */
    private final Range f87179h;

    /* JADX INFO: loaded from: classes5.dex */
    @GwtIncompatible
    private static final class SerializedForm<C extends Comparable> implements Serializable {
    }

    RegularContiguousSet(Range range, DiscreteDomain discreteDomain) {
        super(discreteDomain);
        this.f87179h = range;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static boolean m80952C0(Comparable comparable, Comparable comparable2) {
        return comparable2 != null && Range.m80925f(comparable, comparable2) == 0;
    }

    /* JADX INFO: renamed from: E0 */
    private ContiguousSet m80953E0(Range range) {
        return this.f87179h.m80944q(range) ? ContiguousSet.m79920g0(this.f87179h.m80943p(range), this.f86545g) : new EmptyContiguousSet(this.f86545g);
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public Comparable first() {
        Comparable comparableMo79952p = this.f87179h.f87173b.mo79952p(this.f86545g);
        Objects.requireNonNull(comparableMo79952p);
        return comparableMo79952p;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.SortedSet
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public Comparable last() {
        Comparable comparableMo79950m = this.f87179h.f87174c.mo79950m(this.f86545g);
        Objects.requireNonNull(comparableMo79950m);
        return comparableMo79950m;
    }

    /* JADX INFO: renamed from: H0 */
    public Range m80956H0(BoundType boundType, BoundType boundType2) {
        return Range.m80926i(this.f87179h.f87173b.mo79955s(boundType, this.f86545g), this.f87179h.f87174c.mo79956t(boundType2, this.f86545g));
    }

    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    /* JADX INFO: renamed from: N */
    public UnmodifiableIterator descendingIterator() {
        return new AbstractSequentialIterator<C>(last()) { // from class: com.google.common.collect.RegularContiguousSet.2

            /* JADX INFO: renamed from: c */
            final Comparable f87182c;

            {
                this.f87182c = RegularContiguousSet.this.first();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractSequentialIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Comparable mo79490a(Comparable comparable) {
                if (RegularContiguousSet.m80952C0(comparable, this.f87182c)) {
                    return null;
                }
                return RegularContiguousSet.this.f86545g.mo79996f(comparable);
            }
        };
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            return this.f87179h.m80939g((Comparable) obj);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        return Collections2.m79773b(this, collection);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RegularContiguousSet) {
            RegularContiguousSet regularContiguousSet = (RegularContiguousSet) obj;
            if (this.f86545g.equals(regularContiguousSet.f86545g)) {
                return first().equals(regularContiguousSet.first()) && last().equals(regularContiguousSet.last());
            }
        }
        return super.equals(obj);
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return Sets.m80988f(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableSortedSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public UnmodifiableIterator iterator() {
        return new AbstractSequentialIterator<C>(first()) { // from class: com.google.common.collect.RegularContiguousSet.1

            /* JADX INFO: renamed from: c */
            final Comparable f87180c;

            {
                this.f87180c = RegularContiguousSet.this.last();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractSequentialIterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Comparable mo79490a(Comparable comparable) {
                if (RegularContiguousSet.m80952C0(comparable, this.f87180c)) {
                    return null;
                }
                return RegularContiguousSet.this.f86545g.mo79994d(comparable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: o0 */
    public ContiguousSet mo79924T(Comparable comparable, boolean z2) {
        return m80953E0(Range.m80934z(comparable, BoundType.m79761b(z2)));
    }

    @Override // com.google.common.collect.ContiguousSet
    /* JADX INFO: renamed from: p0 */
    public Range mo79934p0() {
        BoundType boundType = BoundType.CLOSED;
        return m80956H0(boundType, boundType);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        long jMo79991a = this.f86545g.mo79991a(first(), last());
        if (jMo79991a >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return ((int) jMo79991a) + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: u0 */
    public ContiguousSet mo79927Z(Comparable comparable, boolean z2, Comparable comparable2, boolean z3) {
        return (comparable.compareTo(comparable2) != 0 || z2 || z3) ? m80953E0(Range.m80931w(comparable, BoundType.m79761b(z2), comparable2, BoundType.m79761b(z3))) : new EmptyContiguousSet(this.f86545g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ContiguousSet, com.google.common.collect.ImmutableSortedSet
    /* JADX INFO: renamed from: x0 */
    public ContiguousSet mo79930d0(Comparable comparable, boolean z2) {
        return m80953E0(Range.m80927j(comparable, BoundType.m79761b(z2)));
    }

    @Override // com.google.common.collect.ImmutableSet
    /* JADX INFO: renamed from: y */
    ImmutableList mo80251y() {
        return this.f86545g.f86576b ? new ImmutableAsList<C>() { // from class: com.google.common.collect.RegularContiguousSet.3
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.ImmutableAsList
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public ImmutableSortedSet mo80160L() {
                return RegularContiguousSet.this;
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
            public Comparable get(int i3) {
                Preconditions.m79301o(i3, size());
                RegularContiguousSet regularContiguousSet = RegularContiguousSet.this;
                return regularContiguousSet.f86545g.mo79995e(regularContiguousSet.first(), i3);
            }
        } : super.mo80251y();
    }
}
