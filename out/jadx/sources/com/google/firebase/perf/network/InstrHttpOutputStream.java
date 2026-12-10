package com.google.firebase.perf.network;

import com.google.firebase.perf.metrics.NetworkRequestMetricBuilder;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes10.dex */
public final class InstrHttpOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    private final OutputStream f91563b;

    /* JADX INFO: renamed from: c */
    private final Timer f91564c;

    /* JADX INFO: renamed from: d */
    NetworkRequestMetricBuilder f91565d;

    /* JADX INFO: renamed from: f */
    long f91566f = -1;

    public InstrHttpOutputStream(OutputStream outputStream, NetworkRequestMetricBuilder networkRequestMetricBuilder, Timer timer) {
        this.f91563b = outputStream;
        this.f91565d = networkRequestMetricBuilder;
        this.f91564c = timer;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long j3 = this.f91566f;
        if (j3 != -1) {
            this.f91565d.m85838q(j3);
        }
        this.f91565d.m85842z(this.f91564c.m86087e());
        try {
            this.f91563b.close();
        } catch (IOException e3) {
            this.f91565d.m85826A(this.f91564c.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91565d);
            throw e3;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.f91563b.flush();
        } catch (IOException e3) {
            this.f91565d.m85826A(this.f91564c.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91565d);
            throw e3;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        try {
            this.f91563b.write(i3);
            long j3 = this.f91566f + 1;
            this.f91566f = j3;
            this.f91565d.m85838q(j3);
        } catch (IOException e3) {
            this.f91565d.m85826A(this.f91564c.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91565d);
            throw e3;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f91563b.write(bArr);
            long length = this.f91566f + ((long) bArr.length);
            this.f91566f = length;
            this.f91565d.m85838q(length);
        } catch (IOException e3) {
            this.f91565d.m85826A(this.f91564c.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91565d);
            throw e3;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        try {
            this.f91563b.write(bArr, i3, i4);
            long j3 = this.f91566f + ((long) i4);
            this.f91566f = j3;
            this.f91565d.m85838q(j3);
        } catch (IOException e3) {
            this.f91565d.m85826A(this.f91564c.m86087e());
            NetworkRequestMetricBuilderUtil.m85959d(this.f91565d);
            throw e3;
        }
    }
}
