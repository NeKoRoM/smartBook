package org.apache.commons.p422io;

import java.util.Iterator;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes12.dex */
public final class StreamIterator<E> implements Iterator<E>, AutoCloseable {

    /* JADX INFO: renamed from: b */
    private final Iterator f184656b;

    /* JADX INFO: renamed from: c */
    private final Stream f184657c;

    /* JADX INFO: renamed from: d */
    private boolean f184658d;

    @Override // java.lang.AutoCloseable
    public void close() {
        this.f184658d = true;
        this.f184657c.close();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f184658d) {
            return false;
        }
        boolean zHasNext = this.f184656b.hasNext();
        if (!zHasNext) {
            close();
        }
        return zHasNext;
    }

    @Override // java.util.Iterator
    public Object next() {
        Object next = this.f184656b.next();
        if (next == null) {
            close();
        }
        return next;
    }
}
