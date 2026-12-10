package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface RowSortedTable<R, C, V> extends Table<R, C, V> {
    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: d */
    SortedMap mo79740d();
}
