package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes6.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedSetMultimap<K, V> extends ForwardingSetMultimap<K, V> implements SortedSetMultimap<K, V> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingSetMultimap
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public abstract SortedSetMultimap mo79608I();

    @Override // com.google.common.collect.ForwardingSetMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    public SortedSet mo80228v(Object obj) {
        return mo79608I().mo80228v(obj);
    }

    @Override // com.google.common.collect.ForwardingSetMultimap, com.google.common.collect.ForwardingMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    public SortedSet mo80227s(Object obj) {
        return mo79608I().mo80227s(obj);
    }
}
