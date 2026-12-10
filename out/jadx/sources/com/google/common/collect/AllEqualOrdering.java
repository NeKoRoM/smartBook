package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class AllEqualOrdering extends Ordering<Object> implements Serializable {

    /* JADX INFO: renamed from: b */
    static final AllEqualOrdering f86440b = new AllEqualOrdering();

    AllEqualOrdering() {
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: c */
    public ImmutableList mo79729c(Iterable iterable) {
        return ImmutableList.m80204s(iterable);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return 0;
    }

    @Override // com.google.common.collect.Ordering
    /* JADX INFO: renamed from: m */
    public Ordering mo79730m() {
        return this;
    }

    public String toString() {
        return "Ordering.allEqual()";
    }
}
