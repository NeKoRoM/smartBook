package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.lang.Enum;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class ImmutableEnumMap<K extends Enum<K>, V> extends ImmutableMap.IteratorBasedImmutableMap<K, V> {

    /* JADX INFO: renamed from: g */
    private final transient EnumMap f86679g;

    private static class EnumSerializedForm<K extends Enum<K>, V> implements Serializable {
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f86679g.containsKey(obj);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ImmutableEnumMap) {
            obj = ((ImmutableEnumMap) obj).f86679g;
        }
        return this.f86679g.equals(obj);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public Object get(Object obj) {
        return this.f86679g.get(obj);
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: k */
    boolean mo79969k() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: m */
    UnmodifiableIterator mo80193m() {
        return Iterators.m80422N(this.f86679g.keySet().iterator());
    }

    @Override // java.util.Map
    public int size() {
        return this.f86679g.size();
    }

    @Override // com.google.common.collect.ImmutableMap.IteratorBasedImmutableMap
    /* JADX INFO: renamed from: w */
    UnmodifiableIterator mo79974w() {
        return Maps.m80679U(this.f86679g.entrySet().iterator());
    }
}
