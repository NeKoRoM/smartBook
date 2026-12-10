package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.DoNotCall;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a12<E> extends z02<E> implements ListIterator<E> {
    protected a12() {
    }

    @Override // java.util.ListIterator
    @DoNotCall
    @Deprecated
    public final void add(E e3) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @DoNotCall
    @Deprecated
    public final void set(E e3) {
        throw new UnsupportedOperationException();
    }
}
