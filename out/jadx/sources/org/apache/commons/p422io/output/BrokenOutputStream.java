package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.OutputStream;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes11.dex */
public class BrokenOutputStream extends OutputStream {

    /* JADX INFO: renamed from: c */
    public static final BrokenOutputStream f185169c = new BrokenOutputStream();

    /* JADX INFO: renamed from: b */
    private final Supplier f185170b;

    public BrokenOutputStream() {
        this(new Supplier() { // from class: org.apache.commons.io.output.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenOutputStream.m162891b();
            }
        });
    }

    public BrokenOutputStream(Supplier supplier) {
        this.f185170b = supplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ IOException m162891b() {
        return new IOException("Broken output stream");
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw ((IOException) this.f185170b.get());
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        throw ((IOException) this.f185170b.get());
    }

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        throw ((IOException) this.f185170b.get());
    }
}
