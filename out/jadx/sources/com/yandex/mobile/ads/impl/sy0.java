package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@DoNotMock
public interface sy0<K, V> {
    /* JADX INFO: renamed from: a */
    Map<K, Collection<V>> mo138685a();

    @CanIgnoreReturnValue
    boolean put(K k3, V v2);

    Collection<V> values();
}
