package com.yandex.mobile.ads.impl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class jd1 extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: b */
    private final C21937kk f154176b;

    public jd1(C21937kk c21937kk, int i3) {
        this.f154176b = c21937kk;
        ((ByteArrayOutputStream) this).buf = c21937kk.m138269a(Math.max(i3, 256));
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f154176b.m138268a(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void finalize() {
        this.f154176b.m138268a(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i3) {
        int i4 = ((ByteArrayOutputStream) this).count + 1;
        if (i4 > ((ByteArrayOutputStream) this).buf.length) {
            byte[] bArrM138269a = this.f154176b.m138269a(i4 * 2);
            System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrM138269a, 0, ((ByteArrayOutputStream) this).count);
            this.f154176b.m138268a(((ByteArrayOutputStream) this).buf);
            ((ByteArrayOutputStream) this).buf = bArrM138269a;
        }
        super.write(i3);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i3, int i4) {
        int i5 = ((ByteArrayOutputStream) this).count + i4;
        if (i5 > ((ByteArrayOutputStream) this).buf.length) {
            byte[] bArrM138269a = this.f154176b.m138269a(i5 * 2);
            System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrM138269a, 0, ((ByteArrayOutputStream) this).count);
            this.f154176b.m138268a(((ByteArrayOutputStream) this).buf);
            ((ByteArrayOutputStream) this).buf = bArrM138269a;
        }
        super.write(bArr, i3, i4);
    }
}
