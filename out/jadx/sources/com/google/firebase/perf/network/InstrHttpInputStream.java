package com.google.firebase.perf.network;

import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes14.dex */
public final class InstrHttpInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final InputStream f91557b;

    /* JADX INFO: renamed from: c */
    private final NetworkRequestMetricBuilder f91558c;

    /* JADX INFO: renamed from: d */
    private final Timer f91559d;

    /* JADX INFO: renamed from: g */
    private long f91561g;

    /* JADX INFO: renamed from: f */
    private long f91560f = -1;

    /* JADX INFO: renamed from: h */
    private long f91562h = -1;

    public InstrHttpInputStream(InputStream inputStream, NetworkRequestMetricBuilder networkRequestMetricBuilder, Timer timer) {
        this.f91559d = timer;
        this.f91557b = inputStream;
        this.f91558c = networkRequestMetricBuilder;
        this.f91561g = networkRequestMetricBuilder.m85833f();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.f91557b.available();
        } catch (IOException e3) {
            this.f91558c.m85826A(this.f91559d.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91558c);
            throw e3;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long jM86087e = this.f91559d.m86087e();
        if (this.f91562h == -1) {
            this.f91562h = jM86087e;
        }
        try {
            this.f91557b.close();
            long j3 = this.f91560f;
            if (j3 != -1) {
                this.f91558c.m85841y(j3);
            }
            long j4 = this.f91561g;
            if (j4 != -1) {
                this.f91558c.m85827B(j4);
            }
            this.f91558c.m85826A(this.f91562h);
            this.f91558c.m85831c();
        } catch (IOException e3) {
            this.f91558c.m85826A(this.f91559d.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91558c);
            throw e3;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i3) {
        this.f91557b.mark(i3);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f91557b.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i3 = this.f91557b.read();
            long jM86087e = this.f91559d.m86087e();
            if (this.f91561g == -1) {
                this.f91561g = jM86087e;
            }
            if (i3 == -1 && this.f91562h == -1) {
                this.f91562h = jM86087e;
                this.f91558c.m85826A(jM86087e);
                this.f91558c.m85831c();
            } else {
                long j3 = this.f91560f + 1;
                this.f91560f = j3;
                this.f91558c.m85841y(j3);
            }
            return i3;
        } catch (IOException e3) {
            this.f91558c.m85826A(this.f91559d.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91558c);
            throw e3;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i3 = this.f91557b.read(bArr);
            long jM86087e = this.f91559d.m86087e();
            if (this.f91561g == -1) {
                this.f91561g = jM86087e;
            }
            if (i3 == -1 && this.f91562h == -1) {
                this.f91562h = jM86087e;
                this.f91558c.m85826A(jM86087e);
                this.f91558c.m85831c();
            } else {
                long j3 = this.f91560f + ((long) i3);
                this.f91560f = j3;
                this.f91558c.m85841y(j3);
            }
            return i3;
        } catch (IOException e3) {
            this.f91558c.m85826A(this.f91559d.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91558c);
            throw e3;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        try {
            int i5 = this.f91557b.read(bArr, i3, i4);
            long jM86087e = this.f91559d.m86087e();
            if (this.f91561g == -1) {
                this.f91561g = jM86087e;
            }
            if (i5 == -1 && this.f91562h == -1) {
                this.f91562h = jM86087e;
                this.f91558c.m85826A(jM86087e);
                this.f91558c.m85831c();
            } else {
                long j3 = this.f91560f + ((long) i5);
                this.f91560f = j3;
                this.f91558c.m85841y(j3);
            }
            return i5;
        } catch (IOException e3) {
            this.f91558c.m85826A(this.f91559d.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91558c);
            throw e3;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            this.f91557b.reset();
        } catch (IOException e3) {
            this.f91558c.m85826A(this.f91559d.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91558c);
            throw e3;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j3) throws IOException {
        try {
            long jSkip = this.f91557b.skip(j3);
            long jM86087e = this.f91559d.m86087e();
            if (this.f91561g == -1) {
                this.f91561g = jM86087e;
            }
            if (jSkip == -1 && this.f91562h == -1) {
                this.f91562h = jM86087e;
                this.f91558c.m85826A(jM86087e);
            } else {
                long j4 = this.f91560f + jSkip;
                this.f91560f = j4;
                this.f91558c.m85841y(j4);
            }
            return jSkip;
        } catch (IOException e3) {
            this.f91558c.m85826A(this.f91559d.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91558c);
            throw e3;
        }
    }
}
