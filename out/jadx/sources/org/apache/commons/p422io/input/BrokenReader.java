package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.Reader;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes12.dex */
public class BrokenReader extends Reader {

    /* JADX INFO: renamed from: c */
    public static final BrokenReader f184903c = new BrokenReader();

    /* JADX INFO: renamed from: b */
    private final Supplier f184904b;

    public BrokenReader() {
        this(new Supplier() { // from class: org.apache.commons.io.input.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenReader.m162632b();
            }
        });
    }

    public BrokenReader(Supplier supplier) {
        this.f184904b = supplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ IOException m162632b() {
        return new IOException("Broken reader");
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw ((IOException) this.f184904b.get());
    }

    @Override // java.io.Reader
    public void mark(int i3) throws IOException {
        throw ((IOException) this.f184904b.get());
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws IOException {
        throw ((IOException) this.f184904b.get());
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        throw ((IOException) this.f184904b.get());
    }

    @Override // java.io.Reader
    public synchronized void reset() {
        throw ((IOException) this.f184904b.get());
    }

    @Override // java.io.Reader
    public long skip(long j3) throws IOException {
        throw ((IOException) this.f184904b.get());
    }
}
