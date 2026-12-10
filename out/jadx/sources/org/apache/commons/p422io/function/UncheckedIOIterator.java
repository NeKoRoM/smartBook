package org.apache.commons.p422io.function;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
final class UncheckedIOIterator<E> implements Iterator<E> {

    /* JADX INFO: renamed from: b */
    private final IOIterator f184859b;

    UncheckedIOIterator(IOIterator iOIterator) {
        Objects.requireNonNull(iOIterator, "delegate");
        this.f184859b = iOIterator;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        final IOIterator iOIterator = this.f184859b;
        Objects.requireNonNull(iOIterator);
        return ((Boolean) Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.function.t0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return Boolean.valueOf(iOIterator.hasNext());
            }
        })).booleanValue();
    }

    @Override // java.util.Iterator
    public Object next() {
        final IOIterator iOIterator = this.f184859b;
        Objects.requireNonNull(iOIterator);
        return Uncheck.m162554e(new IOSupplier() { // from class: org.apache.commons.io.function.r0
            @Override // org.apache.commons.p422io.function.IOSupplier
            public final Object get() {
                return iOIterator.next();
            }
        });
    }

    @Override // java.util.Iterator
    public void remove() {
        final IOIterator iOIterator = this.f184859b;
        Objects.requireNonNull(iOIterator);
        Uncheck.m162555f(new IORunnable() { // from class: org.apache.commons.io.function.s0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() {
                iOIterator.remove();
            }
        });
    }
}
