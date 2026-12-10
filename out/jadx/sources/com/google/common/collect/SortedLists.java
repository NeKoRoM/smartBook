package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class SortedLists {

    /* JADX INFO: loaded from: classes14.dex */
    enum KeyAbsentBehavior {
        NEXT_LOWER { // from class: com.google.common.collect.SortedLists.KeyAbsentBehavior.1
            @Override // com.google.common.collect.SortedLists.KeyAbsentBehavior
            /* JADX INFO: renamed from: b */
            int mo81013b(int i3) {
                return i3 - 1;
            }
        },
        NEXT_HIGHER { // from class: com.google.common.collect.SortedLists.KeyAbsentBehavior.2
            @Override // com.google.common.collect.SortedLists.KeyAbsentBehavior
            /* JADX INFO: renamed from: b */
            public int mo81013b(int i3) {
                return i3;
            }
        },
        INVERTED_INSERTION_INDEX { // from class: com.google.common.collect.SortedLists.KeyAbsentBehavior.3
            @Override // com.google.common.collect.SortedLists.KeyAbsentBehavior
            /* JADX INFO: renamed from: b */
            public int mo81013b(int i3) {
                return ~i3;
            }
        };

        /* JADX INFO: renamed from: b */
        abstract int mo81013b(int i3);
    }

    /* JADX INFO: loaded from: classes8.dex */
    enum KeyPresentBehavior {
        ANY_PRESENT { // from class: com.google.common.collect.SortedLists.KeyPresentBehavior.1
            @Override // com.google.common.collect.SortedLists.KeyPresentBehavior
            /* JADX INFO: renamed from: b */
            int mo81015b(Comparator comparator, Object obj, List list, int i3) {
                return i3;
            }
        },
        LAST_PRESENT { // from class: com.google.common.collect.SortedLists.KeyPresentBehavior.2
            @Override // com.google.common.collect.SortedLists.KeyPresentBehavior
            /* JADX INFO: renamed from: b */
            int mo81015b(Comparator comparator, Object obj, List list, int i3) {
                int size = list.size() - 1;
                while (i3 < size) {
                    int i4 = ((i3 + size) + 1) >>> 1;
                    if (comparator.compare(list.get(i4), obj) > 0) {
                        size = i4 - 1;
                    } else {
                        i3 = i4;
                    }
                }
                return i3;
            }
        },
        FIRST_PRESENT { // from class: com.google.common.collect.SortedLists.KeyPresentBehavior.3
            @Override // com.google.common.collect.SortedLists.KeyPresentBehavior
            /* JADX INFO: renamed from: b */
            int mo81015b(Comparator comparator, Object obj, List list, int i3) {
                int i4 = 0;
                while (i4 < i3) {
                    int i5 = (i4 + i3) >>> 1;
                    if (comparator.compare(list.get(i5), obj) < 0) {
                        i4 = i5 + 1;
                    } else {
                        i3 = i5;
                    }
                }
                return i4;
            }
        },
        FIRST_AFTER { // from class: com.google.common.collect.SortedLists.KeyPresentBehavior.4
            @Override // com.google.common.collect.SortedLists.KeyPresentBehavior
            /* JADX INFO: renamed from: b */
            public int mo81015b(Comparator comparator, Object obj, List list, int i3) {
                return KeyPresentBehavior.LAST_PRESENT.mo81015b(comparator, obj, list, i3) + 1;
            }
        },
        LAST_BEFORE { // from class: com.google.common.collect.SortedLists.KeyPresentBehavior.5
            @Override // com.google.common.collect.SortedLists.KeyPresentBehavior
            /* JADX INFO: renamed from: b */
            public int mo81015b(Comparator comparator, Object obj, List list, int i3) {
                return KeyPresentBehavior.FIRST_PRESENT.mo81015b(comparator, obj, list, i3) - 1;
            }
        };

        /* JADX INFO: renamed from: b */
        abstract int mo81015b(Comparator comparator, Object obj, List list, int i3);
    }

    /* JADX INFO: renamed from: a */
    public static int m81009a(List list, Function function, Comparable comparable, KeyPresentBehavior keyPresentBehavior, KeyAbsentBehavior keyAbsentBehavior) {
        Preconditions.m79303q(comparable);
        return m81010b(list, function, comparable, Ordering.m80903f(), keyPresentBehavior, keyAbsentBehavior);
    }

    /* JADX INFO: renamed from: b */
    public static int m81010b(List list, Function function, Object obj, Comparator comparator, KeyPresentBehavior keyPresentBehavior, KeyAbsentBehavior keyAbsentBehavior) {
        return m81011c(Lists.m80519p(list, function), obj, comparator, keyPresentBehavior, keyAbsentBehavior);
    }

    /* JADX INFO: renamed from: c */
    public static int m81011c(List list, Object obj, Comparator comparator, KeyPresentBehavior keyPresentBehavior, KeyAbsentBehavior keyAbsentBehavior) {
        Preconditions.m79303q(comparator);
        Preconditions.m79303q(list);
        Preconditions.m79303q(keyPresentBehavior);
        Preconditions.m79303q(keyAbsentBehavior);
        if (!(list instanceof RandomAccess)) {
            list = Lists.m80513j(list);
        }
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iCompare = comparator.compare(obj, list.get(i4));
            if (iCompare < 0) {
                size = i4 - 1;
            } else {
                if (iCompare <= 0) {
                    return i3 + keyPresentBehavior.mo81015b(comparator, obj, list.subList(i3, size + 1), i4 - i3);
                }
                i3 = i4 + 1;
            }
        }
        return keyAbsentBehavior.mo81013b(i3);
    }
}
