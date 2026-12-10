package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class FilteredKeyListMultimap<K, V> extends FilteredKeyMultimap<K, V> implements ListMultimap<K, V> {
    @Override // com.google.common.collect.FilteredKeyMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    public List mo80228v(Object obj) {
        return (List) super.mo80228v(obj);
    }

    @Override // com.google.common.collect.FilteredKeyMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    public List mo80227s(Object obj) {
        return (List) super.mo80227s(obj);
    }

    @Override // com.google.common.collect.FilteredKeyMultimap, com.google.common.collect.FilteredMultimap
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ListMultimap mo80040k() {
        return (ListMultimap) super.mo80040k();
    }
}
