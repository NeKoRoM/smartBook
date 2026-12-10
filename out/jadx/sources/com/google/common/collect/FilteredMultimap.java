package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Predicate;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
interface FilteredMultimap<K, V> extends Multimap<K, V> {
    /* JADX INFO: renamed from: j */
    Predicate mo80039j();

    /* JADX INFO: renamed from: k */
    Multimap mo80040k();
}
