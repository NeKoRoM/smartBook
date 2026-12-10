package com.squareup.picasso;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes14.dex */
final class MarkableInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final InputStream f130988b;

    /* JADX INFO: renamed from: c */
    private long f130989c;

    /* JADX INFO: renamed from: d */
    private long f130990d;

    /* JADX INFO: renamed from: f */
    private long f130991f;

    /* JADX INFO: renamed from: g */
    private long f130992g;

    /* JADX INFO: renamed from: h */
    private boolean f130993h;

    /* JADX INFO: renamed from: i */
    private int f130994i;

    MarkableInputStream(InputStream inputStream) {
        this(inputStream, 4096);
    }

    MarkableInputStream(InputStream inputStream, int i3) {
        this(inputStream, i3, 1024);
    }

    private MarkableInputStream(InputStream inputStream, int i3, int i4) {
        this.f130992g = -1L;
        this.f130993h = true;
        this.f130994i = -1;
        this.f130988b = inputStream.markSupported() ? inputStream : new BufferedInputStream(inputStream, i3);
        this.f130994i = i4;
    }

    /* JADX INFO: renamed from: d */
    private void m119575d(long j3) {
        try {
            long j4 = this.f130990d;
            long j5 = this.f130989c;
            if (j4 >= j5 || j5 > this.f130991f) {
                this.f130990d = j5;
                this.f130988b.mark((int) (j3 - j5));
            } else {
                this.f130988b.reset();
                this.f130988b.mark((int) (j3 - this.f130990d));
                m119576e(this.f130990d, this.f130989c);
            }
            this.f130991f = j3;
        } catch (IOException e3) {
            throw new IllegalStateException("Unable to mark: " + e3);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m119576e(long j3, long j4) throws IOException {
        while (j3 < j4) {
            long jSkip = this.f130988b.skip(j4 - j3);
            if (jSkip == 0) {
                if (read() == -1) {
                    return;
                } else {
                    jSkip = 1;
                }
            }
            j3 += jSkip;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m119577a(boolean z2) {
        this.f130993h = z2;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f130988b.available();
    }

    /* JADX INFO: renamed from: b */
    public void m119578b(long j3) throws IOException {
        if (this.f130989c > this.f130991f || j3 < this.f130990d) {
            throw new IOException("Cannot reset");
        }
        this.f130988b.reset();
        m119576e(this.f130990d, j3);
        this.f130989c = j3;
    }

    /* JADX INFO: renamed from: c */
    public long m119579c(int i3) {
        long j3 = this.f130989c + ((long) i3);
        if (this.f130991f < j3) {
            m119575d(j3);
        }
        return this.f130989c;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f130988b.close();
    }

    @Override // java.io.InputStream
    public void mark(int i3) {
        this.f130992g = m119579c(i3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f130988b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (!this.f130993h) {
            long j3 = this.f130989c + 1;
            long j4 = this.f130991f;
            if (j3 > j4) {
                m119575d(j4 + ((long) this.f130994i));
            }
        }
        int i3 = this.f130988b.read();
        if (i3 != -1) {
            this.f130989c++;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        if (!this.f130993h) {
            long j3 = this.f130989c;
            if (((long) bArr.length) + j3 > this.f130991f) {
                m119575d(j3 + ((long) bArr.length) + ((long) this.f130994i));
            }
        }
        int i3 = this.f130988b.read(bArr);
        if (i3 != -1) {
            this.f130989c += (long) i3;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        if (!this.f130993h) {
            long j3 = this.f130989c;
            long j4 = i4;
            if (j3 + j4 > this.f130991f) {
                m119575d(j3 + j4 + ((long) this.f130994i));
            }
        }
        int i5 = this.f130988b.read(bArr, i3, i4);
        if (i5 != -1) {
            this.f130989c += (long) i5;
        }
        return i5;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        m119578b(this.f130992g);
    }

    @Override // java.io.InputStream
    public long skip(long j3) throws IOException {
        if (!this.f130993h) {
            long j4 = this.f130989c;
            if (j4 + j3 > this.f130991f) {
                m119575d(j4 + j3 + ((long) this.f130994i));
            }
        }
        long jSkip = this.f130988b.skip(j3);
        this.f130989c += jSkip;
        return jSkip;
    }
}
