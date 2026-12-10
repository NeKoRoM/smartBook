package com.yandex.mobile.ads.impl;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class wl0 extends z02<Object> {

    /* JADX INFO: renamed from: b */
    boolean f160577b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Object f160578c;

    wl0(Object obj) {
        this.f160578c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f160577b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f160577b) {
            throw new NoSuchElementException();
        }
        this.f160577b = true;
        return this.f160578c;
    }
}
