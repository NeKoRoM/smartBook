package org.apache.commons.p422io.function;

import java.util.Iterator;
import java.util.Objects;
import java.util.Spliterator;
import java.util.stream.BaseStream;
import org.apache.commons.p422io.function.IOBaseStream;

/* JADX INFO: loaded from: classes5.dex */
final class UncheckedIOBaseStream<T, S extends IOBaseStream<T, S, B>, B extends BaseStream<T, B>> implements BaseStream<T, B> {

    /* JADX INFO: renamed from: b */
    private final IOBaseStream f184858b;

    @Override // java.util.stream.BaseStream, java.lang.AutoCloseable
    public void close() {
        this.f184858b.close();
    }

    @Override // java.util.stream.BaseStream
    public boolean isParallel() {
        return this.f184858b.isParallel();
    }

    @Override // java.util.stream.BaseStream
    public Iterator iterator() {
        return this.f184858b.iterator().asIterator();
    }

    @Override // java.util.stream.BaseStream
    public BaseStream onClose(final Runnable runnable) {
        final IOBaseStream iOBaseStream = this.f184858b;
        Objects.requireNonNull(iOBaseStream);
        return ((IOBaseStream) Uncheck.m162552c(new IOFunction() { // from class: org.apache.commons.io.function.p0
            @Override // org.apache.commons.p422io.function.IOFunction
            public final Object apply(Object obj) {
                return iOBaseStream.mo162524S0((IORunnable) obj);
            }
        }, new IORunnable() { // from class: org.apache.commons.io.function.q0
            @Override // org.apache.commons.p422io.function.IORunnable
            public final void run() {
                runnable.run();
            }
        })).mo162523C();
    }

    @Override // java.util.stream.BaseStream
    public BaseStream parallel() {
        return this.f184858b.parallel().mo162523C();
    }

    @Override // java.util.stream.BaseStream
    public BaseStream sequential() {
        return this.f184858b.sequential().mo162523C();
    }

    @Override // java.util.stream.BaseStream
    public Spliterator spliterator() {
        return this.f184858b.spliterator().mo162530C();
    }

    @Override // java.util.stream.BaseStream
    public BaseStream unordered() {
        return this.f184858b.unordered().mo162523C();
    }
}
