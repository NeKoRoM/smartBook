package org.apache.commons.codec.binary;

import java.io.FilterInputStream;
import java.io.IOException;
import java.util.Objects;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
public class BaseNCodecInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: b */
    private final BaseNCodec f184376b;

    /* JADX INFO: renamed from: c */
    private final boolean f184377c;

    /* JADX INFO: renamed from: d */
    private final byte[] f184378d;

    /* JADX INFO: renamed from: f */
    private final BaseNCodec.Context f184379f;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return !this.f184379f.f184373f ? 1 : 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i3 = read(this.f184378d, 0, 1);
        while (i3 == 0) {
            i3 = read(this.f184378d, 0, 1);
        }
        if (i3 <= 0) {
            return -1;
        }
        byte b3 = this.f184378d[0];
        return b3 < 0 ? b3 + 256 : b3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        Objects.requireNonNull(bArr, "array");
        if (i3 < 0 || i4 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 > bArr.length || i3 + i4 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i4 == 0) {
            return 0;
        }
        int iM162000q = 0;
        while (iM162000q == 0) {
            if (!this.f184376b.m161998n(this.f184379f)) {
                byte[] bArr2 = new byte[this.f184377c ? 4096 : Segment.SIZE];
                int i5 = ((FilterInputStream) this).in.read(bArr2);
                if (this.f184377c) {
                    this.f184376b.mo161978h(bArr2, 0, i5, this.f184379f);
                } else {
                    this.f184376b.mo161977g(bArr2, 0, i5, this.f184379f);
                }
            }
            iM162000q = this.f184376b.m162000q(bArr, i3, i4, this.f184379f);
        }
        return iM162000q;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        throw new IOException("mark/reset not supported");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) {
        int i3;
        if (j3 < 0) {
            throw new IllegalArgumentException("Negative skip length: " + j3);
        }
        byte[] bArr = new byte[512];
        long j4 = j3;
        while (j4 > 0 && (i3 = read(bArr, 0, (int) Math.min(512, j4))) != -1) {
            j4 -= (long) i3;
        }
        return j3 - j4;
    }
}
