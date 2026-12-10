package com.google.firebase.database.collection;

import java.lang.Comparable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public class StandardComparator<A extends Comparable<A>> implements Comparator<A> {

    /* JADX INFO: renamed from: b */
    private static StandardComparator f90122b = new StandardComparator();

    private StandardComparator() {
    }

    /* JADX INFO: renamed from: b */
    public static StandardComparator m83893b(Class cls) {
        return f90122b;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }
}
