package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class FilteredEntrySetMultimap<K, V> extends FilteredEntryMultimap<K, V> implements FilteredSetMultimap<K, V> {
    @Override // com.google.common.collect.FilteredEntryMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    public Set mo80228v(Object obj) {
        return (Set) super.mo80228v(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: b */
    public Set mo79632b() {
        return (Set) super.mo79632b();
    }

    @Override // com.google.common.collect.FilteredEntryMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    public Set mo80227s(Object obj) {
        return (Set) super.mo80227s(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.FilteredEntryMultimap, com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Set mo79634d() {
        return Sets.m80986d(mo80040k().mo79632b(), mo80039j());
    }

    @Override // com.google.common.collect.FilteredEntryMultimap, com.google.common.collect.FilteredMultimap
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public SetMultimap mo80040k() {
        return (SetMultimap) this.f86599g;
    }
}
