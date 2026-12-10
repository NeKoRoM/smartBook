package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.DoNotCall;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class z02<E> implements Iterator<E> {
    protected z02() {
    }

    @Override // java.util.Iterator
    @DoNotCall
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
