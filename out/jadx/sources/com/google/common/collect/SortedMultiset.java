package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface SortedMultiset<E> extends SortedMultisetBridge<E>, SortedIterable<E> {
    /* JADX INFO: renamed from: T1 */
    SortedMultiset mo79979T1(Object obj, BoundType boundType);

    Comparator comparator();

    @Override // com.google.common.collect.Multiset
    Set entrySet();

    Multiset.Entry firstEntry();

    @Override // com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    NavigableSet mo79697i();

    Multiset.Entry lastEntry();

    Multiset.Entry pollFirstEntry();

    Multiset.Entry pollLastEntry();

    /* JADX INFO: renamed from: r */
    SortedMultiset mo79712r();

    /* JADX INFO: renamed from: s1 */
    SortedMultiset mo79713s1(Object obj, BoundType boundType, Object obj2, BoundType boundType2);

    /* JADX INFO: renamed from: y0 */
    SortedMultiset mo79985y0(Object obj, BoundType boundType);
}
