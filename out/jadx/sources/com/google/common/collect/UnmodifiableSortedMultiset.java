package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class UnmodifiableSortedMultiset<E> extends Multisets.UnmodifiableMultiset<E> implements SortedMultiset<E> {

    /* JADX INFO: renamed from: f */
    private transient UnmodifiableSortedMultiset f87471f;

    UnmodifiableSortedMultiset(SortedMultiset sortedMultiset) {
        super(sortedMultiset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public NavigableSet mo80845L() {
        return Sets.m80998p(mo80088M().mo79697i());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.ForwardingMultiset
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public SortedMultiset mo80088M() {
        return (SortedMultiset) super.mo80088M();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: T1 */
    public SortedMultiset mo79979T1(Object obj, BoundType boundType) {
        return Multisets.m80836o(mo80088M().mo79979T1(obj, boundType));
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator comparator() {
        return mo80088M().comparator();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry firstEntry() {
        return mo80088M().firstEntry();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    public NavigableSet mo79697i() {
        return (NavigableSet) super.mo79697i();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry lastEntry() {
        return mo80088M().lastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: r */
    public SortedMultiset mo79712r() {
        UnmodifiableSortedMultiset unmodifiableSortedMultiset = this.f87471f;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset(mo80088M().mo79712r());
        unmodifiableSortedMultiset2.f87471f = this;
        this.f87471f = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: s1 */
    public SortedMultiset mo79713s1(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return Multisets.m80836o(mo80088M().mo79713s1(obj, boundType, obj2, boundType2));
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: y0 */
    public SortedMultiset mo79985y0(Object obj, BoundType boundType) {
        return Multisets.m80836o(mo80088M().mo79985y0(obj, boundType));
    }
}
