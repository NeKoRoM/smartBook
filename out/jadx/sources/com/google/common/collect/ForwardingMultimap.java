package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingMultimap<K, V> extends ForwardingObject implements Multimap<K, V> {
    protected ForwardingMultimap() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public abstract Multimap mo79608I();

    /* JADX INFO: renamed from: a */
    public Collection mo80228v(Object obj) {
        return mo79608I().mo80228v(obj);
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: b */
    public Collection mo79632b() {
        return mo79608I().mo79632b();
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        mo79608I().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return mo79608I().containsKey(obj);
    }

    @Override // com.google.common.collect.Multimap
    public boolean equals(Object obj) {
        return obj == this || mo79608I().equals(obj);
    }

    /* JADX INFO: renamed from: get */
    public Collection mo80227s(Object obj) {
        return mo79608I().mo80227s(obj);
    }

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return mo79608I().hashCode();
    }

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        return mo79608I().isEmpty();
    }

    @Override // com.google.common.collect.Multimap
    public Set keySet() {
        return mo79608I().keySet();
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(Object obj, Object obj2) {
        return mo79608I().put(obj, obj2);
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(Object obj, Object obj2) {
        return mo79608I().remove(obj, obj2);
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return mo79608I().size();
    }

    @Override // com.google.common.collect.Multimap
    public Collection values() {
        return mo79608I().values();
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: x */
    public Map mo79621x() {
        return mo79608I().mo79621x();
    }

    @Override // com.google.common.collect.Multimap
    /* JADX INFO: renamed from: y */
    public boolean mo79693y(Object obj, Object obj2) {
        return mo79608I().mo79693y(obj, obj2);
    }
}
