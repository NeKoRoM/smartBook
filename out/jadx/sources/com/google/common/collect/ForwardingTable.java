package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ForwardingTable<R, C, V> extends ForwardingObject implements Table<R, C, V> {
    protected ForwardingTable() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingObject
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public abstract Table mo79608I();

    @Override // com.google.common.collect.Table
    public void clear() {
        mo79608I().clear();
    }

    @Override // com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        return mo79608I().containsValue(obj);
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: d */
    public Map mo79740d() {
        return mo79608I().mo79740d();
    }

    @Override // com.google.common.collect.Table
    public boolean equals(Object obj) {
        return obj == this || mo79608I().equals(obj);
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: g */
    public Map mo79741g() {
        return mo79608I().mo79741g();
    }

    @Override // com.google.common.collect.Table
    public int hashCode() {
        return mo79608I().hashCode();
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return mo79608I().size();
    }

    @Override // com.google.common.collect.Table
    public Collection values() {
        return mo79608I().values();
    }

    @Override // com.google.common.collect.Table
    /* JADX INFO: renamed from: w */
    public Set mo79726w() {
        return mo79608I().mo79726w();
    }
}
