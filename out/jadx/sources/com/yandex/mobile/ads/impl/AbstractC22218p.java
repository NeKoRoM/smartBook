package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p */
/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractC22218p<K, V> implements Map.Entry<K, V> {
    AbstractC22218p() {
    }

    @Override // java.util.Map.Entry
    public final boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return e81.m135727a(getKey(), entry.getKey()) && e81.m135727a(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        K key = getKey();
        V value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public final String toString() {
        return getKey() + C14170v8.i.f104242b + getValue();
    }
}
