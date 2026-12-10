package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface ListMultimap<K, V> extends Multimap<K, V> {
    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    List mo80228v(Object obj);

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    List mo80227s(Object obj);
}
