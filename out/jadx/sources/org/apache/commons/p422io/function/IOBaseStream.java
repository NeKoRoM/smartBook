package org.apache.commons.p422io.function;

import java.io.Closeable;
import java.util.stream.BaseStream;
import org.apache.commons.p422io.function.IOBaseStream;

/* JADX INFO: loaded from: classes5.dex */
public interface IOBaseStream<T, S extends IOBaseStream<T, S, B>, B extends BaseStream<T, B>> extends Closeable {
    /* JADX INFO: renamed from: C */
    BaseStream mo162523C();

    /* JADX INFO: renamed from: S0 */
    IOBaseStream mo162524S0(IORunnable iORunnable);

    /* JADX INFO: renamed from: X */
    IOBaseStream mo162525X(BaseStream baseStream);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    boolean isParallel();

    IOIterator iterator();

    IOBaseStream parallel();

    IOBaseStream sequential();

    IOSpliterator spliterator();

    IOBaseStream unordered();
}
