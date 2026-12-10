package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes8.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedMultiset<E> extends ForwardingMultiset<E> implements SortedMultiset<E> {

    /* JADX INFO: loaded from: classes3.dex */
    protected abstract class StandardDescendingMultiset extends DescendingMultiset<E> {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ ForwardingSortedMultiset f86628f;

        @Override // com.google.common.collect.DescendingMultiset
        /* JADX INFO: renamed from: N */
        SortedMultiset mo79715N() {
            return this.f86628f;
        }
    }

    protected class StandardElementSet extends SortedMultisets.NavigableElementSet<E> {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingMultiset
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public abstract SortedMultiset mo80088M();

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: T1 */
    public SortedMultiset mo79979T1(Object obj, BoundType boundType) {
        return mo80088M().mo79979T1(obj, boundType);
    }

    @Override // com.google.common.collect.SortedMultiset, com.google.common.collect.SortedIterable
    public Comparator comparator() {
        return mo80088M().comparator();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry firstEntry() {
        return mo80088M().firstEntry();
    }

    @Override // com.google.common.collect.ForwardingMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    public NavigableSet mo79697i() {
        return mo80088M().mo79697i();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry lastEntry() {
        return mo80088M().lastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollFirstEntry() {
        return mo80088M().pollFirstEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    public Multiset.Entry pollLastEntry() {
        return mo80088M().pollLastEntry();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: r */
    public SortedMultiset mo79712r() {
        return mo80088M().mo79712r();
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: s1 */
    public SortedMultiset mo79713s1(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return mo80088M().mo79713s1(obj, boundType, obj2, boundType2);
    }

    @Override // com.google.common.collect.SortedMultiset
    /* JADX INFO: renamed from: y0 */
    public SortedMultiset mo79985y0(Object obj, BoundType boundType) {
        return mo80088M().mo79985y0(obj, boundType);
    }
}
