package org.apache.commons.p422io.input;

import com.json.C14170v8;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes13.dex */
public class NullInputStream extends InputStream {

    /* JADX INFO: renamed from: j */
    public static final NullInputStream f184946j = new NullInputStream();

    /* JADX INFO: renamed from: b */
    private final long f184947b;

    /* JADX INFO: renamed from: c */
    private long f184948c;

    /* JADX INFO: renamed from: d */
    private long f184949d;

    /* JADX INFO: renamed from: f */
    private long f184950f;

    /* JADX INFO: renamed from: g */
    private boolean f184951g;

    /* JADX INFO: renamed from: h */
    private final boolean f184952h;

    /* JADX INFO: renamed from: i */
    private final boolean f184953i;

    public NullInputStream() {
        this(0L, true, false);
    }

    public NullInputStream(long j3, boolean z2, boolean z3) {
        this.f184949d = -1L;
        this.f184947b = j3;
        this.f184953i = z2;
        this.f184952h = z3;
    }

    /* JADX INFO: renamed from: a */
    private int m162656a() throws EOFException {
        this.f184951g = true;
        if (this.f184952h) {
            throw new EOFException();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int available() {
        long j3 = this.f184947b - this.f184948c;
        if (j3 <= 0) {
            return 0;
        }
        if (j3 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j3;
    }

    /* JADX INFO: renamed from: b */
    protected int m162657b() {
        return 0;
    }

    /* JADX INFO: renamed from: c */
    protected void m162658c(byte[] bArr, int i3, int i4) {
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f184951g = false;
        this.f184948c = 0L;
        this.f184949d = -1L;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i3) {
        if (!this.f184953i) {
            throw UnsupportedOperationExceptions.m162793a();
        }
        this.f184949d = this.f184948c;
        this.f184950f = i3;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f184953i;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f184951g) {
            throw new IOException("Read after end of file");
        }
        long j3 = this.f184948c;
        if (j3 == this.f184947b) {
            return m162656a();
        }
        this.f184948c = j3 + 1;
        return m162657b();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        if (this.f184951g) {
            throw new IOException("Read after end of file");
        }
        long j3 = this.f184948c;
        long j4 = this.f184947b;
        if (j3 == j4) {
            return m162656a();
        }
        long j5 = j3 + ((long) i4);
        this.f184948c = j5;
        if (j5 > j4) {
            i4 -= (int) (j5 - j4);
            this.f184948c = j4;
        }
        m162658c(bArr, i3, i4);
        return i4;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        if (!this.f184953i) {
            throw UnsupportedOperationExceptions.m162795c();
        }
        long j3 = this.f184949d;
        if (j3 < 0) {
            throw new IOException("No position has been marked");
        }
        if (this.f184948c > this.f184950f + j3) {
            throw new IOException("Marked position [" + this.f184949d + "] is no longer valid - passed the read limit [" + this.f184950f + C14170v8.i.f104248e);
        }
        this.f184948c = j3;
        this.f184951g = false;
    }

    @Override // java.io.InputStream
    public long skip(long j3) throws IOException {
        if (this.f184951g) {
            throw new IOException("Skip after end of file");
        }
        long j4 = this.f184948c;
        long j5 = this.f184947b;
        if (j4 == j5) {
            return m162656a();
        }
        long j6 = j4 + j3;
        this.f184948c = j6;
        if (j6 <= j5) {
            return j3;
        }
        long j7 = j3 - (j6 - j5);
        this.f184948c = j5;
        return j7;
    }
}
