package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes8.dex */
public class UnsynchronizedFilterInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    protected volatile InputStream f185055b;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder extends AbstractStreamBuilder<UnsynchronizedFilterInputStream, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public UnsynchronizedFilterInputStream get() {
            return new UnsynchronizedFilterInputStream(m162312m());
        }
    }

    UnsynchronizedFilterInputStream(InputStream inputStream) {
        this.f185055b = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f185055b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f185055b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i3) {
        this.f185055b.mark(i3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f185055b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        return this.f185055b.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        return this.f185055b.read(bArr, i3, i4);
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f185055b.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j3) {
        return this.f185055b.skip(j3);
    }
}
