package com.bytedance.sdk.component.p138wN.p140tN.YFl.YFl;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import okio.Segment;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.YFl.YFl.tN */
/* JADX INFO: loaded from: classes4.dex */
class C6212tN implements Closeable {
    private int AlY;

    /* JADX INFO: renamed from: Sg */
    private final Charset f64856Sg;
    private final InputStream YFl;

    /* JADX INFO: renamed from: tN */
    private byte[] f64857tN;

    /* JADX INFO: renamed from: wN */
    private int f64858wN;

    public C6212tN(InputStream inputStream, int i3, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(AlY.YFl)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.YFl = inputStream;
        this.f64856Sg = charset;
        this.f64857tN = new byte[i3];
    }

    public C6212tN(InputStream inputStream, Charset charset) {
        this(inputStream, Segment.SIZE, charset);
    }

    /* JADX INFO: renamed from: tN */
    private void m57763tN() throws IOException {
        InputStream inputStream = this.YFl;
        byte[] bArr = this.f64857tN;
        int i3 = inputStream.read(bArr, 0, bArr.length);
        if (i3 == -1) {
            throw new EOFException();
        }
        this.AlY = 0;
        this.f64858wN = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m57764Sg() {
        return this.f64858wN == -1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String YFl() throws IOException {
        int i3;
        byte[] bArr;
        int i4;
        synchronized (this.YFl) {
            try {
                if (this.f64857tN == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.AlY >= this.f64858wN) {
                    m57763tN();
                }
                for (int i5 = this.AlY; i5 != this.f64858wN; i5++) {
                    byte[] bArr2 = this.f64857tN;
                    if (bArr2[i5] == 10) {
                        int i6 = this.AlY;
                        if (i5 != i6) {
                            i4 = i5 - 1;
                            if (bArr2[i4] != 13) {
                                i4 = i5;
                            }
                        } else {
                            i4 = i5;
                        }
                        String str = new String(bArr2, i6, i4 - i6, this.f64856Sg.name());
                        this.AlY = i5 + 1;
                        return str;
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f64858wN - this.AlY) + 80) { // from class: com.bytedance.sdk.component.wN.tN.YFl.YFl.tN.1
                    @Override // java.io.ByteArrayOutputStream
                    public String toString() {
                        int i7 = ((ByteArrayOutputStream) this).count;
                        if (i7 > 0 && ((ByteArrayOutputStream) this).buf[i7 - 1] == 13) {
                            i7--;
                        }
                        try {
                            return new String(((ByteArrayOutputStream) this).buf, 0, i7, C6212tN.this.f64856Sg.name());
                        } catch (UnsupportedEncodingException e3) {
                            throw new AssertionError(e3);
                        }
                    }
                };
                loop1: while (true) {
                    byte[] bArr3 = this.f64857tN;
                    int i7 = this.AlY;
                    byteArrayOutputStream.write(bArr3, i7, this.f64858wN - i7);
                    this.f64858wN = -1;
                    m57763tN();
                    i3 = this.AlY;
                    while (i3 != this.f64858wN) {
                        bArr = this.f64857tN;
                        if (bArr[i3] == 10) {
                            break loop1;
                        }
                        i3++;
                    }
                }
                int i8 = this.AlY;
                if (i3 != i8) {
                    byteArrayOutputStream.write(bArr, i8, i3 - i8);
                }
                this.AlY = i3 + 1;
                return byteArrayOutputStream.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.YFl) {
            try {
                if (this.f64857tN != null) {
                    this.f64857tN = null;
                    this.YFl.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
