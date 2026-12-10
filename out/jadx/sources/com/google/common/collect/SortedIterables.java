package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class SortedIterables {
    /* JADX INFO: renamed from: a */
    public static Comparator m81007a(SortedSet sortedSet) {
        Comparator comparator = sortedSet.comparator();
        return comparator == null ? Ordering.m80903f() : comparator;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81008b(Comparator comparator, Iterable iterable) {
        Comparator comparator2;
        Preconditions.m79303q(comparator);
        Preconditions.m79303q(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = m81007a((SortedSet) iterable);
        } else {
            if (!(iterable instanceof SortedIterable)) {
                return false;
            }
            comparator2 = ((SortedIterable) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
