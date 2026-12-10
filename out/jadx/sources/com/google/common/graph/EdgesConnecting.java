package com.google.common.graph;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
final class EdgesConnecting<E> extends AbstractSet<E> {

    /* JADX INFO: renamed from: b */
    private final Map f87550b;

    /* JADX INFO: renamed from: c */
    private final Object f87551c;

    /* JADX INFO: renamed from: b */
    private Object m81314b() {
        return this.f87550b.get(this.f87551c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Object objM81314b = m81314b();
        return objM81314b != null && objM81314b.equals(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public UnmodifiableIterator iterator() {
        Object objM81314b = m81314b();
        return objM81314b == null ? ImmutableSet.m80298A().iterator() : Iterators.m80418J(objM81314b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return m81314b() == null ? 0 : 1;
    }
}
