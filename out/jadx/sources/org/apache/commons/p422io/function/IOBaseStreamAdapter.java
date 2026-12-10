package org.apache.commons.p422io.function;

import java.util.Objects;
import java.util.stream.BaseStream;
import org.apache.commons.p422io.function.IOBaseStream;

/* JADX INFO: loaded from: classes3.dex */
abstract class IOBaseStreamAdapter<T, S extends IOBaseStream<T, S, B>, B extends BaseStream<T, B>> implements IOBaseStream<T, S, B> {

    /* JADX INFO: renamed from: b */
    private final BaseStream f184850b;

    IOBaseStreamAdapter(BaseStream baseStream) {
        Objects.requireNonNull(baseStream, "delegate");
        this.f184850b = AbstractC25552p.m162599a(baseStream);
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream
    /* JADX INFO: renamed from: C */
    public BaseStream mo162523C() {
        return this.f184850b;
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream
    /* JADX INFO: renamed from: S0 */
    public /* synthetic */ IOBaseStream mo162524S0(IORunnable iORunnable) {
        return AbstractC25550o.m162592d(this, iORunnable);
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream, java.io.Closeable, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        AbstractC25550o.m162589a(this);
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream
    public /* synthetic */ boolean isParallel() {
        return AbstractC25550o.m162590b(this);
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream
    public /* synthetic */ IOIterator iterator() {
        return AbstractC25550o.m162591c(this);
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream
    public /* synthetic */ IOBaseStream parallel() {
        return AbstractC25550o.m162593e(this);
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream
    public /* synthetic */ IOBaseStream sequential() {
        return AbstractC25550o.m162594f(this);
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream
    public /* synthetic */ IOSpliterator spliterator() {
        return AbstractC25550o.m162595g(this);
    }

    @Override // org.apache.commons.p422io.function.IOBaseStream
    public /* synthetic */ IOBaseStream unordered() {
        return AbstractC25550o.m162596h(this);
    }
}
