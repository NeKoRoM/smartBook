package com.fasterxml.jackson.core.p195io;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class MergedStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final IOContext f69650b;

    /* JADX INFO: renamed from: c */
    private final InputStream f69651c;

    /* JADX INFO: renamed from: d */
    private byte[] f69652d;

    /* JADX INFO: renamed from: f */
    private int f69653f;

    /* JADX INFO: renamed from: g */
    private final int f69654g;

    public MergedStream(IOContext iOContext, InputStream inputStream, byte[] bArr, int i3, int i4) {
        this.f69650b = iOContext;
        this.f69651c = inputStream;
        this.f69652d = bArr;
        this.f69653f = i3;
        this.f69654g = i4;
    }

    /* JADX INFO: renamed from: a */
    private void m62289a() {
        byte[] bArr = this.f69652d;
        if (bArr != null) {
            this.f69652d = null;
            IOContext iOContext = this.f69650b;
            if (iOContext != null) {
                iOContext.m62271r(bArr);
            }
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f69652d != null ? this.f69654g - this.f69653f : this.f69651c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m62289a();
        this.f69651c.close();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i3) {
        if (this.f69652d == null) {
            this.f69651c.mark(i3);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f69652d == null && this.f69651c.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f69652d;
        if (bArr == null) {
            return this.f69651c.read();
        }
        int i3 = this.f69653f;
        int i4 = i3 + 1;
        this.f69653f = i4;
        int i5 = bArr[i3] & 255;
        if (i4 >= this.f69654g) {
            m62289a();
        }
        return i5;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = this.f69652d;
        if (bArr2 == null) {
            return this.f69651c.read(bArr, i3, i4);
        }
        int i5 = this.f69654g;
        int i6 = this.f69653f;
        int i7 = i5 - i6;
        if (i4 > i7) {
            i4 = i7;
        }
        System.arraycopy(bArr2, i6, bArr, i3, i4);
        int i8 = this.f69653f + i4;
        this.f69653f = i8;
        if (i8 >= this.f69654g) {
            m62289a();
        }
        return i4;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        if (this.f69652d == null) {
            this.f69651c.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j3) {
        long j4;
        if (this.f69652d != null) {
            int i3 = this.f69654g;
            int i4 = this.f69653f;
            j4 = i3 - i4;
            if (j4 > j3) {
                this.f69653f = i4 + ((int) j3);
                return j3;
            }
            m62289a();
            j3 -= j4;
        } else {
            j4 = 0;
        }
        return j3 > 0 ? j4 + this.f69651c.skip(j3) : j4;
    }
}
