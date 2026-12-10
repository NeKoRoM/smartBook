package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class vz1<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: b */
    final Iterator<? extends F> f160367b;

    vz1(Iterator<? extends F> it) {
        this.f160367b = (Iterator) ud1.m141394a(it);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f160367b.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return (T) ((Map.Entry) this.f160367b.next()).getValue();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f160367b.remove();
    }
}
