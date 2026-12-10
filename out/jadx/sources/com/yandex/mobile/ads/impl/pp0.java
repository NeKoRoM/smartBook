package com.yandex.mobile.ads.impl;

import com.google.j2objc.annotations.Weak;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
class pp0<K, V> extends cr1.AbstractC21425c<K> {

    /* JADX INFO: renamed from: b */
    @Weak
    final Map<K, V> f156820b;

    pp0(Map<K, V> map) {
        this.f156820b = (Map) ud1.m141394a(map);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object obj) {
        return this.f156820b.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f156820b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f156820b.size();
    }
}
