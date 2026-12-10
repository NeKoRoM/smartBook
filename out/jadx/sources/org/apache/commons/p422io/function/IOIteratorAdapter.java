package org.apache.commons.p422io.function;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
final class IOIteratorAdapter<E> implements IOIterator<E> {

    /* JADX INFO: renamed from: a */
    private final Iterator f184852a;

    IOIteratorAdapter(Iterator it) {
        Objects.requireNonNull(it, "delegate");
        this.f184852a = it;
    }

    /* JADX INFO: renamed from: a */
    static IOIteratorAdapter m162529a(Iterator it) {
        return new IOIteratorAdapter(it);
    }

    @Override // org.apache.commons.p422io.function.IOIterator
    /* JADX INFO: renamed from: C */
    public Iterator mo162528C() {
        return this.f184852a;
    }

    @Override // org.apache.commons.p422io.function.IOIterator
    public /* synthetic */ Iterator asIterator() {
        return AbstractC25562u.m162608a(this);
    }

    @Override // org.apache.commons.p422io.function.IOIterator
    public boolean hasNext() {
        return this.f184852a.hasNext();
    }

    @Override // org.apache.commons.p422io.function.IOIterator
    public Object next() {
        return this.f184852a.next();
    }

    @Override // org.apache.commons.p422io.function.IOIterator
    public /* synthetic */ void remove() {
        AbstractC25562u.m162609b(this);
    }
}
