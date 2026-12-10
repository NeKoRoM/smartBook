package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.MoreObjects;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements SetMultimap<K, V> {

    /* JADX INFO: renamed from: i */
    private final transient ImmutableSet f86768i;

    /* JADX INFO: renamed from: j */
    private transient ImmutableSet f86769j;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Builder<K, V> extends ImmutableMultimap.Builder<K, V> {
        @Override // com.google.common.collect.ImmutableMultimap.Builder
        /* JADX INFO: renamed from: b */
        Collection mo80264b() {
            return Platform.m80917g();
        }

        /* JADX INFO: renamed from: d */
        public ImmutableSetMultimap m80327d() {
            Collection collectionEntrySet = this.f86721a.entrySet();
            Comparator comparator = this.f86722b;
            if (comparator != null) {
                collectionEntrySet = Ordering.m80902b(comparator).m80907j().mo79729c(collectionEntrySet);
            }
            return ImmutableSetMultimap.m80321C(collectionEntrySet, this.f86723c);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: d */
        private final transient ImmutableSetMultimap f86770d;

        EntrySet(ImmutableSetMultimap immutableSetMultimap) {
            this.f86770d = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f86770d.mo79693y(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        /* JADX INFO: renamed from: k */
        public UnmodifiableIterator iterator() {
            return this.f86770d.mo79637g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f86770d.size();
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @GwtIncompatible
    private static final class SetFieldSettersHolder {

        /* JADX INFO: renamed from: a */
        static final Serialization.FieldSetter f86771a = Serialization.m80982a(ImmutableSetMultimap.class, "emptySet");
    }

    ImmutableSetMultimap(ImmutableMap immutableMap, int i3, Comparator comparator) {
        super(immutableMap, i3);
        this.f86768i = m80320A(comparator);
    }

    /* JADX INFO: renamed from: A */
    private static ImmutableSet m80320A(Comparator comparator) {
        return comparator == null ? ImmutableSet.m80298A() : ImmutableSortedSet.m80367P(comparator);
    }

    /* JADX INFO: renamed from: C */
    static ImmutableSetMultimap m80321C(Collection collection, Comparator comparator) {
        if (collection.isEmpty()) {
            return m80322E();
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            ImmutableSet immutableSetM80323G = m80323G(comparator, (Collection) entry.getValue());
            if (!immutableSetM80323G.isEmpty()) {
                builder.mo80170g(key, immutableSetM80323G);
                size += immutableSetM80323G.size();
            }
        }
        return new ImmutableSetMultimap(builder.mo80169d(), size, comparator);
    }

    /* JADX INFO: renamed from: E */
    public static ImmutableSetMultimap m80322E() {
        return EmptyImmutableSetMultimap.f86583k;
    }

    /* JADX INFO: renamed from: G */
    private static ImmutableSet m80323G(Comparator comparator, Collection collection) {
        return comparator == null ? ImmutableSet.m80311v(collection) : ImmutableSortedSet.m80366L(comparator, collection);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public ImmutableSet mo79632b() {
        ImmutableSet immutableSet = this.f86769j;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.f86769j = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public ImmutableSet mo80227s(Object obj) {
        return (ImmutableSet) MoreObjects.m79257a((ImmutableSet) this.f86712g.get(obj), this.f86768i);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final ImmutableSet mo80228v(Object obj) {
        throw new UnsupportedOperationException();
    }
}
