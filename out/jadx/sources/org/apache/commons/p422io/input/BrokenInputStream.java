package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.InputStream;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public class BrokenInputStream extends InputStream {

    /* JADX INFO: renamed from: c */
    public static final BrokenInputStream f184901c = new BrokenInputStream();

    /* JADX INFO: renamed from: b */
    private final Supplier f184902b;

    public BrokenInputStream() {
        this(new Supplier() { // from class: org.apache.commons.io.input.h
            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenInputStream.m162630b();
            }
        });
    }

    public BrokenInputStream(Supplier supplier) {
        this.f184902b = supplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ IOException m162630b() {
        return new IOException("Broken input stream");
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        throw ((IOException) this.f184902b.get());
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw ((IOException) this.f184902b.get());
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        throw ((IOException) this.f184902b.get());
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        throw ((IOException) this.f184902b.get());
    }

    @Override // java.io.InputStream
    public long skip(long j3) throws IOException {
        throw ((IOException) this.f184902b.get());
    }
}
