package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class HashMultiset<E> extends AbstractMapBasedMultiset<E> {
    HashMultiset(int i3) {
        super(i3);
    }

    /* JADX INFO: renamed from: m */
    public static HashMultiset m80154m(int i3) {
        return new HashMultiset(i3);
    }

    /* JADX INFO: renamed from: n */
    public static HashMultiset m80155n(Iterable iterable) {
        HashMultiset hashMultisetM80154m = m80154m(Multisets.m80829h(iterable));
        Iterables.m80385a(hashMultisetM80154m, iterable);
        return hashMultisetM80154m;
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ Set mo79697i() {
        return super.mo79697i();
    }

    @Override // com.google.common.collect.AbstractMultiset, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultiset
    /* JADX INFO: renamed from: k */
    ObjectCountHashMap mo79685k(int i3) {
        return new ObjectCountHashMap(i3);
    }
}
