package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Objects;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMapEntry<K, V> extends ForwardingObject implements Map.Entry<K, V> {
    protected ForwardingMapEntry() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public abstract Map.Entry mo79608I();

    /* JADX INFO: renamed from: C */
    protected boolean m80084C(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.m79272a(getKey(), entry.getKey()) && Objects.m79272a(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        return mo79608I().equals(obj);
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return mo79608I().getKey();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return mo79608I().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return mo79608I().hashCode();
    }

    public Object setValue(Object obj) {
        return mo79608I().setValue(obj);
    }
}
