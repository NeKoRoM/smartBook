package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Objects;
import com.json.C14170v8;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.g */
/* JADX INFO: loaded from: classes10.dex */
abstract class AbstractC4382g implements Map.Entry {
    AbstractC4382g() {
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equal(getKey(), entry.getKey()) && Objects.equal(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public abstract Object getKey();

    @Override // java.util.Map.Entry
    public abstract Object getValue();

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public String toString() {
        return getKey() + C14170v8.i.f104242b + getValue();
    }
}
