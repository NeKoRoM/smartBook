package com.yandex.mobile.ads.impl;

import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
final class ty0 extends uy0.AbstractC22595c<Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Comparator f159025a;

    ty0(Comparator comparator) {
        this.f159025a = comparator;
    }

    @Override // com.yandex.mobile.ads.impl.uy0.AbstractC22595c
    /* JADX INFO: renamed from: b */
    final <K, V> Map<K, Collection<V>> mo141255b() {
        return new TreeMap(this.f159025a);
    }
}
