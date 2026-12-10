package org.apache.commons.codec.binary;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
public class BaseNCodecOutputStream extends FilterOutputStream {

    /* JADX INFO: renamed from: b */
    private final boolean f184380b;

    /* JADX INFO: renamed from: c */
    private final BaseNCodec f184381c;

    /* JADX INFO: renamed from: d */
    private final byte[] f184382d;

    /* JADX INFO: renamed from: f */
    private final BaseNCodec.Context f184383f;

    /* JADX INFO: renamed from: b */
    private void m162001b(boolean z2) throws IOException {
        byte[] bArr;
        int iM162000q;
        int iM161991c = this.f184381c.m161991c(this.f184383f);
        if (iM161991c > 0 && (iM162000q = this.f184381c.m162000q((bArr = new byte[iM161991c]), 0, iM161991c, this.f184383f)) > 0) {
            ((FilterOutputStream) this).out.write(bArr, 0, iM162000q);
        }
        if (z2) {
            ((FilterOutputStream) this).out.flush();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m162002a() {
        if (this.f184380b) {
            this.f184381c.mo161978h(this.f184382d, 0, -1, this.f184383f);
        } else {
            this.f184381c.mo161977g(this.f184382d, 0, -1, this.f184383f);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m162002a();
        flush();
        ((FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m162001b(true);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i3) throws IOException {
        byte[] bArr = this.f184382d;
        bArr[0] = (byte) i3;
        write(bArr, 0, 1);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        Objects.requireNonNull(bArr, "array");
        if (i3 < 0 || i4 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 > bArr.length || i3 + i4 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (i4 > 0) {
            if (this.f184380b) {
                this.f184381c.mo161978h(bArr, i3, i4, this.f184383f);
            } else {
                this.f184381c.mo161977g(bArr, i3, i4, this.f184383f);
            }
            m162001b(false);
        }
    }
}
