package org.apache.commons.p422io.input;

import com.json.C14170v8;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes11.dex */
public class NullReader extends Reader {

    /* JADX INFO: renamed from: j */
    public static final NullReader f184954j = new NullReader();

    /* JADX INFO: renamed from: b */
    private final long f184955b;

    /* JADX INFO: renamed from: c */
    private long f184956c;

    /* JADX INFO: renamed from: d */
    private long f184957d;

    /* JADX INFO: renamed from: f */
    private long f184958f;

    /* JADX INFO: renamed from: g */
    private boolean f184959g;

    /* JADX INFO: renamed from: h */
    private final boolean f184960h;

    /* JADX INFO: renamed from: i */
    private final boolean f184961i;

    public NullReader() {
        this(0L, true, false);
    }

    public NullReader(long j3, boolean z2, boolean z3) {
        this.f184957d = -1L;
        this.f184955b = j3;
        this.f184961i = z2;
        this.f184960h = z3;
    }

    /* JADX INFO: renamed from: a */
    private int m162659a() throws EOFException {
        this.f184959g = true;
        if (this.f184960h) {
            throw new EOFException();
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    protected int m162660b() {
        return 0;
    }

    /* JADX INFO: renamed from: c */
    protected void m162661c(char[] cArr, int i3, int i4) {
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f184959g = false;
        this.f184956c = 0L;
        this.f184957d = -1L;
    }

    @Override // java.io.Reader
    public synchronized void mark(int i3) {
        if (!this.f184961i) {
            throw UnsupportedOperationExceptions.m162793a();
        }
        this.f184957d = this.f184956c;
        this.f184958f = i3;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return this.f184961i;
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        if (this.f184959g) {
            throw new IOException("Read after end of file");
        }
        long j3 = this.f184956c;
        if (j3 == this.f184955b) {
            return m162659a();
        }
        this.f184956c = j3 + 1;
        return m162660b();
    }

    @Override // java.io.Reader
    public int read(char[] cArr) {
        return read(cArr, 0, cArr.length);
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws IOException {
        if (this.f184959g) {
            throw new IOException("Read after end of file");
        }
        long j3 = this.f184956c;
        long j4 = this.f184955b;
        if (j3 == j4) {
            return m162659a();
        }
        long j5 = j3 + ((long) i4);
        this.f184956c = j5;
        if (j5 > j4) {
            i4 -= (int) (j5 - j4);
            this.f184956c = j4;
        }
        m162661c(cArr, i3, i4);
        return i4;
    }

    @Override // java.io.Reader
    public synchronized void reset() {
        if (!this.f184961i) {
            throw UnsupportedOperationExceptions.m162795c();
        }
        long j3 = this.f184957d;
        if (j3 < 0) {
            throw new IOException("No position has been marked");
        }
        if (this.f184956c > this.f184958f + j3) {
            throw new IOException("Marked position [" + this.f184957d + "] is no longer valid - passed the read limit [" + this.f184958f + C14170v8.i.f104248e);
        }
        this.f184956c = j3;
        this.f184959g = false;
    }

    @Override // java.io.Reader
    public long skip(long j3) throws IOException {
        if (this.f184959g) {
            throw new IOException("Skip after end of file");
        }
        long j4 = this.f184956c;
        long j5 = this.f184955b;
        if (j4 == j5) {
            return m162659a();
        }
        long j6 = j4 + j3;
        this.f184956c = j6;
        if (j6 <= j5) {
            return j3;
        }
        long j7 = j3 - (j6 - j5);
        this.f184956c = j5;
        return j7;
    }
}
