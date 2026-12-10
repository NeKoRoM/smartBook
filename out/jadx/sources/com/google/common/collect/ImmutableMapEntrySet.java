package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
abstract class ImmutableMapEntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

    /* JADX INFO: loaded from: classes3.dex */
    @GwtIncompatible
    private static class EntrySetSerializedForm<K, V> implements Serializable {
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class RegularEntrySet<K, V> extends ImmutableMapEntrySet<K, V> {

        /* JADX INFO: renamed from: d */
        private final transient ImmutableMap f86705d;

        /* JADX INFO: renamed from: f */
        private final transient ImmutableList f86706f;

        @Override // com.google.common.collect.ImmutableMapEntrySet
        /* JADX INFO: renamed from: H */
        ImmutableMap mo80247H() {
            return this.f86705d;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: d */
        int mo80181d(Object[] objArr, int i3) {
            return this.f86706f.mo80181d(objArr, i3);
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        /* JADX INFO: renamed from: k */
        public UnmodifiableIterator iterator() {
            return this.f86706f.iterator();
        }

        @Override // com.google.common.collect.ImmutableSet
        /* JADX INFO: renamed from: y */
        ImmutableList mo80251y() {
            return this.f86706f;
        }
    }

    ImmutableMapEntrySet() {
    }

    /* JADX INFO: renamed from: H */
    abstract ImmutableMap mo80247H();

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = mo80247H().get(entry.getKey());
        return obj2 != null && obj2.equals(entry.getValue());
    }

    @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return mo80247H().hashCode();
    }

    @Override // com.google.common.collect.ImmutableCollection
    /* JADX INFO: renamed from: j */
    boolean mo79766j() {
        return mo80247H().mo79969k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return mo80247H().size();
    }

    @Override // com.google.common.collect.ImmutableSet
    /* JADX INFO: renamed from: z */
    boolean mo80016z() {
        return mo80247H().mo80240j();
    }
}
