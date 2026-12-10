package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ImmutableMapValues<K, V> extends ImmutableCollection<V> {

    /* JADX INFO: renamed from: c */
    private final ImmutableMap f86708c;

    /* JADX INFO: loaded from: classes6.dex */
    @GwtIncompatible
    private static class SerializedForm<V> implements Serializable {
    }

    ImmutableMapValues(ImmutableMap immutableMap) {
        this.f86708c = immutableMap;
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: b */
    public ImmutableList mo80015b() {
        final ImmutableList immutableListMo80015b = this.f86708c.entrySet().mo80015b();
        return new ImmutableList<V>(this) { // from class: com.google.common.collect.ImmutableMapValues.2
            @Override // java.util.List
            public Object get(int i3) {
                return ((Map.Entry) immutableListMo80015b.get(i3)).getValue();
            }

            @Override // com.google.common.collect.ImmutableCollection
            /* JADX INFO: renamed from: j */
            boolean mo79766j() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return immutableListMo80015b.size();
            }
        };
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return obj != null && Iterators.m80432j(iterator(), obj);
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return true;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: k */
    public UnmodifiableIterator iterator() {
        return new UnmodifiableIterator<V>() { // from class: com.google.common.collect.ImmutableMapValues.1

            /* JADX INFO: renamed from: b */
            final UnmodifiableIterator f86709b;

            {
                this.f86709b = ImmutableMapValues.this.f86708c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86709b.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                return ((Map.Entry) this.f86709b.next()).getValue();
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f86708c.size();
    }
}
