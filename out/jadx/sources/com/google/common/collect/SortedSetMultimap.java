package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface SortedSetMultimap<K, V> extends SetMultimap<K, V> {
    @Override // com.google.common.collect.SetMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    SortedSet mo80228v(Object obj);

    @Override // com.google.common.collect.SetMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    SortedSet mo80227s(Object obj);
}
