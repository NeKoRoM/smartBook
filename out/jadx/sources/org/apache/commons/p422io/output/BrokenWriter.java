package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.Writer;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes12.dex */
public class BrokenWriter extends Writer {

    /* JADX INFO: renamed from: c */
    public static final BrokenWriter f185171c = new BrokenWriter();

    /* JADX INFO: renamed from: b */
    private final Supplier f185172b;

    public BrokenWriter() {
        this(new Supplier() { // from class: org.apache.commons.io.output.b
            @Override // java.util.function.Supplier
            public final Object get() {
                return BrokenWriter.m162893b();
            }
        });
    }

    public BrokenWriter(Supplier supplier) {
        this.f185172b = supplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ IOException m162893b() {
        return new IOException("Broken writer");
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        throw ((IOException) this.f185172b.get());
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        throw ((IOException) this.f185172b.get());
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        throw ((IOException) this.f185172b.get());
    }
}
