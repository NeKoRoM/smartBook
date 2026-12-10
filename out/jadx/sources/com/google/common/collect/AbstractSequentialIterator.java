package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class AbstractSequentialIterator<T> extends UnmodifiableIterator<T> {

    /* JADX INFO: renamed from: b */
    private Object f86432b;

    protected AbstractSequentialIterator(Object obj) {
        this.f86432b = obj;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo79490a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f86432b != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f86432b;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f86432b = mo79490a(obj);
        return obj;
    }
}
