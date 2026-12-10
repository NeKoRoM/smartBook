package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC22031m<K, V> extends AbstractC22155o<K, V> implements jn0<K, V> {
    private static final long serialVersionUID = 6588350623831699109L;

    protected AbstractC22031m(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22282q, com.yandex.mobile.ads.impl.sy0
    /* JADX INFO: renamed from: a */
    public final Map<K, Collection<V>> mo138685a() {
        return super.mo138685a();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22282q
    public final boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22155o, com.yandex.mobile.ads.impl.sy0
    @CanIgnoreReturnValue
    public final boolean put(K k3, V v2) {
        return super.put(k3, v2);
    }
}
