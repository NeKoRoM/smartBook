package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {

    /* JADX INFO: renamed from: k */
    private static final long[] f87222k = {0};

    /* JADX INFO: renamed from: l */
    static final ImmutableSortedMultiset f87223l = new RegularImmutableSortedMultiset(Ordering.m80903f());

    /* JADX INFO: renamed from: g */
    final transient RegularImmutableSortedSet f87224g;

    /* JADX INFO: renamed from: h */
    private final transient long[] f87225h;

    /* JADX INFO: renamed from: i */
    private final transient int f87226i;

    /* JADX INFO: renamed from: j */
    private final transient int f87227j;

    RegularImmutableSortedMultiset(RegularImmutableSortedSet regularImmutableSortedSet, long[] jArr, int i3, int i4) {
        this.f87224g = regularImmutableSortedSet;
        this.f87225h = jArr;
        this.f87226i = i3;
        this.f87227j = i4;
    }

    RegularImmutableSortedMultiset(Comparator comparator) {
        this.f87224g = ImmutableSortedSet.m80367P(comparator);
        this.f87225h = f87222k;
        this.f87226i = 0;
        this.f87227j = 0;
    }

    /* JADX INFO: renamed from: B */
    private int m80970B(int i3) {
        long[] jArr = this.f87225h;
        int i4 = this.f87226i;
        return (int) (jArr[(i4 + i3) + 1] - jArr[i4 + i3]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: A */
    public ImmutableSortedMultiset mo79979T1(Object obj, BoundType boundType) {
        return m80971C(this.f87224g.m80975n0(obj, Preconditions.m79303q(boundType) == BoundType.CLOSED), this.f87227j);
    }

    /* JADX INFO: renamed from: C */
    ImmutableSortedMultiset m80971C(int i3, int i4) {
        Preconditions.m79308v(i3, i4, this.f87227j);
        if (i3 == i4) {
            return ImmutableSortedMultiset.m80355x(comparator());
        }
        return (i3 == 0 && i4 == this.f87227j) ? this : new RegularImmutableSortedMultiset(this.f87224g.m80973g0(i3, i4), this.f87225h, this.f87226i + i3, i4 - i3);
    }

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: R1 */
    public int mo79679R1(Object obj) {
        int iIndexOf = this.f87224g.indexOf(obj);
        if (iIndexOf >= 0) {
            return m80970B(iIndexOf);
        }
        return 0;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return mo79981s(0);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return this.f87226i > 0 || this.f87227j < this.f87225h.length - 1;
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return mo79981s(this.f87227j - 1);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    /* JADX INFO: renamed from: s */
    Multiset.Entry mo79981s(int i3) {
        return Multisets.m80828g(this.f87224g.mo80015b().get(i3), m80970B(i3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public int size() {
        long[] jArr = this.f87225h;
        int i3 = this.f87226i;
        return Ints.m81719m(jArr[this.f87227j + i3] - jArr[i3]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset
    /* JADX INFO: renamed from: w */
    public ImmutableSortedSet mo79697i() {
        return this.f87224g;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: y */
    public ImmutableSortedMultiset mo79985y0(Object obj, BoundType boundType) {
        return m80971C(0, this.f87224g.m80974m0(obj, Preconditions.m79303q(boundType) == BoundType.CLOSED));
    }
}
