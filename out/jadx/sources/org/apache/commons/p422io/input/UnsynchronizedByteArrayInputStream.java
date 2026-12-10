package org.apache.commons.p422io.input;

import java.io.InputStream;
import java.util.Objects;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes13.dex */
public class UnsynchronizedByteArrayInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final byte[] f185049b;

    /* JADX INFO: renamed from: c */
    private final int f185050c;

    /* JADX INFO: renamed from: d */
    private int f185051d;

    /* JADX INFO: renamed from: f */
    private int f185052f;

    /* JADX INFO: loaded from: classes2.dex */
    public static class Builder extends AbstractStreamBuilder<UnsynchronizedByteArrayInputStream, Builder> {

        /* JADX INFO: renamed from: k */
        private int f185053k;

        /* JADX INFO: renamed from: l */
        private int f185054l;

        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public UnsynchronizedByteArrayInputStream get() {
            return new UnsynchronizedByteArrayInputStream(m162301b().mo162291b(), this.f185053k, this.f185054l);
        }
    }

    public UnsynchronizedByteArrayInputStream(byte[] bArr, int i3, int i4) {
        m162799b(i3, "offset");
        m162799b(i4, "length");
        Objects.requireNonNull(bArr, "data");
        this.f185049b = bArr;
        this.f185050c = Math.min(m162798a(bArr, i3) + i4, bArr.length);
        this.f185051d = m162798a(bArr, i3);
        this.f185052f = m162798a(bArr, i3);
    }

    /* JADX INFO: renamed from: a */
    private static int m162798a(byte[] bArr, int i3) {
        m162799b(i3, "defaultValue");
        return Math.min(i3, bArr.length > 0 ? bArr.length : i3);
    }

    /* JADX INFO: renamed from: b */
    private static int m162799b(int i3, String str) {
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalArgumentException(str + " cannot be negative");
    }

    @Override // java.io.InputStream
    public int available() {
        int i3 = this.f185051d;
        int i4 = this.f185050c;
        if (i3 < i4) {
            return i4 - i3;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public void mark(int i3) {
        this.f185052f = this.f185051d;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        int i3 = this.f185051d;
        if (i3 >= this.f185050c) {
            return -1;
        }
        byte[] bArr = this.f185049b;
        this.f185051d = i3 + 1;
        return bArr[i3] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        Objects.requireNonNull(bArr, "dest");
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        Objects.requireNonNull(bArr, "dest");
        if (i3 < 0 || i4 < 0 || i3 + i4 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i5 = this.f185051d;
        int i6 = this.f185050c;
        if (i5 >= i6) {
            return -1;
        }
        int i7 = i6 - i5;
        if (i4 >= i7) {
            i4 = i7;
        }
        if (i4 <= 0) {
            return 0;
        }
        System.arraycopy(this.f185049b, i5, bArr, i3, i4);
        this.f185051d += i4;
        return i4;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.f185051d = this.f185052f;
    }

    @Override // java.io.InputStream
    public long skip(long j3) {
        if (j3 < 0) {
            throw new IllegalArgumentException("Skipping backward is not supported");
        }
        int i3 = this.f185050c;
        int i4 = this.f185051d;
        long j4 = i3 - i4;
        if (j3 < j4) {
            j4 = j3;
        }
        this.f185051d = AbstractC25596c1.m162830a(i4, AbstractC25593b1.m162820a(j3));
        return j4;
    }
}
