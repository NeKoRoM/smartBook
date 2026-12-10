package org.apache.commons.p422io.input;

import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public class BoundedInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: b */
    private final long f184892b;

    /* JADX INFO: renamed from: c */
    private long f184893c;

    /* JADX INFO: renamed from: d */
    private long f184894d;

    /* JADX INFO: renamed from: f */
    private boolean f184895f;

    /* JADX INFO: renamed from: a */
    private boolean m162627a() {
        long j3 = this.f184892b;
        return j3 >= 0 && this.f184893c >= j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        if (!m162627a()) {
            return ((FilterInputStream) this).in.available();
        }
        m162628b(this.f184892b, this.f184893c);
        return 0;
    }

    /* JADX INFO: renamed from: b */
    protected void m162628b(long j3, long j4) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f184895f) {
            ((FilterInputStream) this).in.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
        ((FilterInputStream) this).in.mark(i3);
        this.f184894d = this.f184893c;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m162627a()) {
            m162628b(this.f184892b, this.f184893c);
            return -1;
        }
        int i3 = ((FilterInputStream) this).in.read();
        this.f184893c++;
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        if (m162627a()) {
            m162628b(this.f184892b, this.f184893c);
            return -1;
        }
        long j3 = this.f184892b;
        int i5 = ((FilterInputStream) this).in.read(bArr, i3, (int) (j3 >= 0 ? Math.min(i4, j3 - this.f184893c) : i4));
        if (i5 == -1) {
            return -1;
        }
        this.f184893c += (long) i5;
        return i5;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        ((FilterInputStream) this).in.reset();
        this.f184893c = this.f184894d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) throws IOException {
        long j4 = this.f184892b;
        if (j4 >= 0) {
            j3 = Math.min(j3, j4 - this.f184893c);
        }
        long jSkip = ((FilterInputStream) this).in.skip(j3);
        this.f184893c += jSkip;
        return jSkip;
    }

    public String toString() {
        return ((FilterInputStream) this).in.toString();
    }
}
