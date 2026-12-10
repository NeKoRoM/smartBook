package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class UnsynchronizedBufferedInputStream extends UnsynchronizedFilterInputStream {

    /* JADX INFO: renamed from: c */
    protected volatile byte[] f185044c;

    /* JADX INFO: renamed from: d */
    protected int f185045d;

    /* JADX INFO: renamed from: f */
    protected int f185046f;

    /* JADX INFO: renamed from: g */
    protected int f185047g;

    /* JADX INFO: renamed from: h */
    protected int f185048h;

    /* JADX INFO: loaded from: classes12.dex */
    public static class Builder extends AbstractStreamBuilder<UnsynchronizedBufferedInputStream, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public UnsynchronizedBufferedInputStream get() {
            return new UnsynchronizedBufferedInputStream(m162312m(), m162309j());
        }
    }

    private UnsynchronizedBufferedInputStream(InputStream inputStream, int i3) {
        super(inputStream);
        this.f185047g = -1;
        if (i3 <= 0) {
            throw new IllegalArgumentException("Size must be > 0");
        }
        this.f185044c = new byte[i3];
    }

    /* JADX INFO: renamed from: a */
    private int m162796a(InputStream inputStream, byte[] bArr) throws IOException {
        int i3 = this.f185047g;
        if (i3 != -1) {
            int i4 = this.f185048h - i3;
            int i5 = this.f185046f;
            if (i4 < i5) {
                if (i3 == 0 && i5 > bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i5) {
                        i5 = length;
                    }
                    byte[] bArr2 = new byte[i5];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f185044c = bArr2;
                    bArr = bArr2;
                } else if (i3 > 0) {
                    System.arraycopy(bArr, i3, bArr, 0, bArr.length - i3);
                }
                int i6 = this.f185048h - this.f185047g;
                this.f185048h = i6;
                this.f185047g = 0;
                this.f185045d = 0;
                int i7 = inputStream.read(bArr, i6, bArr.length - i6);
                int i8 = this.f185048h;
                if (i7 > 0) {
                    i8 += i7;
                }
                this.f185045d = i8;
                return i7;
            }
        }
        int i9 = inputStream.read(bArr);
        if (i9 > 0) {
            this.f185047g = -1;
            this.f185048h = 0;
            this.f185045d = i9;
        }
        return i9;
    }

    @Override // org.apache.commons.p422io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.f185055b;
        if (this.f185044c == null || inputStream == null) {
            throw new IOException("Stream is closed");
        }
        return (this.f185045d - this.f185048h) + inputStream.available();
    }

    @Override // org.apache.commons.p422io.input.UnsynchronizedFilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f185044c = null;
        InputStream inputStream = this.f185055b;
        this.f185055b = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // org.apache.commons.p422io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public void mark(int i3) {
        this.f185046f = i3;
        this.f185047g = this.f185048h;
    }

    @Override // org.apache.commons.p422io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // org.apache.commons.p422io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.f185044c;
        InputStream inputStream = this.f185055b;
        if (bArr == null || inputStream == null) {
            throw new IOException("Stream is closed");
        }
        if (this.f185048h >= this.f185045d && m162796a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f185044c && (bArr = this.f185044c) == null) {
            throw new IOException("Stream is closed");
        }
        int i3 = this.f185045d;
        int i4 = this.f185048h;
        if (i3 - i4 <= 0) {
            return -1;
        }
        this.f185048h = i4 + 1;
        return bArr[i4] & 255;
    }

    @Override // org.apache.commons.p422io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5;
        int i6;
        byte[] bArr2 = this.f185044c;
        if (bArr2 == null) {
            throw new IOException("Stream is closed");
        }
        if (i3 > bArr.length - i4 || i3 < 0 || i4 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i4 == 0) {
            return 0;
        }
        InputStream inputStream = this.f185055b;
        if (inputStream == null) {
            throw new IOException("Stream is closed");
        }
        int i7 = this.f185048h;
        int i8 = this.f185045d;
        if (i7 < i8) {
            int i9 = i8 - i7 >= i4 ? i4 : i8 - i7;
            System.arraycopy(bArr2, i7, bArr, i3, i9);
            this.f185048h += i9;
            if (i9 == i4 || inputStream.available() == 0) {
                return i9;
            }
            i3 += i9;
            i5 = i4 - i9;
        } else {
            i5 = i4;
        }
        while (true) {
            if (this.f185047g == -1 && i5 >= bArr2.length) {
                i6 = inputStream.read(bArr, i3, i5);
                if (i6 == -1) {
                    if (i5 == i4) {
                        return -1;
                    }
                    return i4 - i5;
                }
            } else {
                if (m162796a(inputStream, bArr2) == -1) {
                    if (i5 == i4) {
                        return -1;
                    }
                    return i4 - i5;
                }
                if (bArr2 != this.f185044c && (bArr2 = this.f185044c) == null) {
                    throw new IOException("Stream is closed");
                }
                int i10 = this.f185045d;
                int i11 = this.f185048h;
                i6 = i10 - i11 >= i5 ? i5 : i10 - i11;
                System.arraycopy(bArr2, i11, bArr, i3, i6);
                this.f185048h += i6;
            }
            i5 -= i6;
            if (i5 == 0) {
                return i4;
            }
            if (inputStream.available() == 0) {
                return i4 - i5;
            }
            i3 += i6;
        }
    }

    @Override // org.apache.commons.p422io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        if (this.f185044c == null) {
            throw new IOException("Stream is closed");
        }
        int i3 = this.f185047g;
        if (-1 == i3) {
            throw new IOException("Mark has been invalidated");
        }
        this.f185048h = i3;
    }

    @Override // org.apache.commons.p422io.input.UnsynchronizedFilterInputStream, java.io.InputStream
    public long skip(long j3) throws IOException {
        byte[] bArr = this.f185044c;
        InputStream inputStream = this.f185055b;
        if (bArr == null) {
            throw new IOException("Stream is closed");
        }
        if (j3 < 1) {
            return 0L;
        }
        if (inputStream == null) {
            throw new IOException("Stream is closed");
        }
        int i3 = this.f185045d;
        int i4 = this.f185048h;
        if (i3 - i4 >= j3) {
            this.f185048h = i4 + ((int) j3);
            return j3;
        }
        int i5 = i3 - i4;
        this.f185048h = i3;
        if (this.f185047g == -1 || j3 > this.f185046f) {
            long j4 = i5;
            return j4 + inputStream.skip(j3 - j4);
        }
        if (m162796a(inputStream, bArr) == -1) {
            return i5;
        }
        int i6 = this.f185045d;
        int i7 = this.f185048h;
        if (i6 - i7 >= j3 - ((long) i5)) {
            this.f185048h = i7 + (((int) j3) - i5);
            return j3;
        }
        this.f185048h = i6;
        return i5 + (i6 - i7);
    }
}
