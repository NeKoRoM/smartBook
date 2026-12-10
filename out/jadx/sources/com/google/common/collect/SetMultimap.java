package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface SetMultimap<K, V> extends Multimap<K, V> {
    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    Set mo80228v(Object obj);

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: b */
    Set mo79632b();

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    Set mo80227s(Object obj);
}
