package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface RemovalListener<K, V> {
    /* JADX INFO: renamed from: a */
    void mo79422a(RemovalNotification removalNotification);
}
