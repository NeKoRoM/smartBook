package com.yandex.mobile.ads.impl;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
final class xf0<K, V> extends AbstractC22218p<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: b */
    final K f160880b;

    /* JADX INFO: renamed from: c */
    final V f160881c;

    xf0(K k3, V v2) {
        this.f160880b = k3;
        this.f160881c = v2;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f160880b;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f160881c;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v2) {
        throw new UnsupportedOperationException();
    }
}
