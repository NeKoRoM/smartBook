package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.impl.AbstractC22155o.a.C28397a;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class rp0<K, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: b */
    @CheckForNull
    private transient Set<Map.Entry<K, V>> f157873b;

    /* JADX INFO: renamed from: c */
    @CheckForNull
    private transient Collection<V> f157874c;

    rp0() {
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f157873b;
        if (set != null) {
            return set;
        }
        AbstractC22155o.a.C28397a c28397a = ((AbstractC22155o.a) this).new C28397a();
        this.f157873b = c28397a;
        return c28397a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.f157874c;
        if (collection != null) {
            return collection;
        }
        qp0 qp0Var = new qp0(this);
        this.f157874c = qp0Var;
        return qp0Var;
    }
}
