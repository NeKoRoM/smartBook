package com.fasterxml.jackson.core.p195io;

import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import okio.Utf8;

/* JADX INFO: loaded from: classes7.dex */
public class UTF32Reader extends Reader {

    /* JADX INFO: renamed from: b */
    protected final IOContext f69673b;

    /* JADX INFO: renamed from: c */
    protected InputStream f69674c;

    /* JADX INFO: renamed from: d */
    protected byte[] f69675d;

    /* JADX INFO: renamed from: f */
    protected int f69676f;

    /* JADX INFO: renamed from: g */
    protected int f69677g;

    /* JADX INFO: renamed from: h */
    protected final boolean f69678h;

    /* JADX INFO: renamed from: i */
    protected char f69679i = 0;

    /* JADX INFO: renamed from: j */
    protected int f69680j;

    /* JADX INFO: renamed from: k */
    protected int f69681k;

    /* JADX INFO: renamed from: l */
    protected final boolean f69682l;

    /* JADX INFO: renamed from: m */
    protected char[] f69683m;

    public UTF32Reader(IOContext iOContext, InputStream inputStream, byte[] bArr, int i3, int i4, boolean z2) {
        this.f69673b = iOContext;
        this.f69674c = inputStream;
        this.f69675d = bArr;
        this.f69676f = i3;
        this.f69677g = i4;
        this.f69678h = z2;
        this.f69682l = inputStream != null;
    }

    /* JADX INFO: renamed from: a */
    private void m62329a() {
        byte[] bArr = this.f69675d;
        if (bArr != null) {
            this.f69675d = null;
            IOContext iOContext = this.f69673b;
            if (iOContext != null) {
                iOContext.m62271r(bArr);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m62330b(int i3) throws IOException {
        byte[] bArr;
        InputStream inputStream = this.f69674c;
        if (inputStream == null || (bArr = this.f69675d) == null) {
            return false;
        }
        this.f69681k += this.f69677g - i3;
        if (i3 > 0) {
            int i4 = this.f69676f;
            if (i4 > 0) {
                System.arraycopy(bArr, i4, bArr, 0, i3);
                this.f69676f = 0;
            }
            this.f69677g = i3;
        } else {
            this.f69676f = 0;
            int i5 = inputStream.read(bArr);
            if (i5 < 1) {
                this.f69677g = 0;
                if (i5 < 0) {
                    if (this.f69682l) {
                        m62329a();
                    }
                    return false;
                }
                m62333e();
            }
            this.f69677g = i5;
        }
        while (true) {
            int i6 = this.f69677g;
            if (i6 >= 4) {
                return true;
            }
            InputStream inputStream2 = this.f69674c;
            byte[] bArr2 = this.f69675d;
            int i7 = inputStream2.read(bArr2, i6, bArr2.length - i6);
            if (i7 < 1) {
                if (i7 < 0) {
                    if (this.f69682l) {
                        m62329a();
                    }
                    m62334g(this.f69677g, 4);
                }
                m62333e();
            }
            this.f69677g += i7;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m62331c(char[] cArr, int i3, int i4) {
        throw new ArrayIndexOutOfBoundsException(String.format("read(buf,%d,%d), cbuf[%d]", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(cArr.length)));
    }

    /* JADX INFO: renamed from: d */
    private void m62332d(int i3, int i4, String str) throws CharConversionException {
        int i5 = (this.f69681k + this.f69676f) - 1;
        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(i3) + str + " at char #" + (this.f69680j + i4) + ", byte #" + i5 + ")");
    }

    /* JADX INFO: renamed from: e */
    private void m62333e() throws IOException {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    /* JADX INFO: renamed from: g */
    private void m62334g(int i3, int i4) throws CharConversionException {
        int i5 = this.f69681k + i3;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i3 + ", needed " + i4 + ", at char #" + this.f69680j + ", byte #" + i5 + ")");
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f69674c;
        if (inputStream != null) {
            this.f69674c = null;
            m62329a();
            inputStream.close();
        }
    }

    @Override // java.io.Reader
    public int read() {
        if (this.f69683m == null) {
            this.f69683m = new char[1];
        }
        if (read(this.f69683m, 0, 1) < 1) {
            return -1;
        }
        return this.f69683m[0];
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws CharConversionException {
        int i5;
        int i6;
        int i7;
        if (this.f69675d == null) {
            return -1;
        }
        if (i4 < 1) {
            return i4;
        }
        if (i3 < 0 || i3 + i4 > cArr.length) {
            m62331c(cArr, i3, i4);
        }
        int i8 = i4 + i3;
        char c3 = this.f69679i;
        if (c3 != 0) {
            i5 = i3 + 1;
            cArr[i3] = c3;
            this.f69679i = (char) 0;
        } else {
            int i9 = this.f69677g - this.f69676f;
            if (i9 < 4 && !m62330b(i9)) {
                if (i9 == 0) {
                    return -1;
                }
                m62334g(this.f69677g - this.f69676f, 4);
            }
            i5 = i3;
        }
        int i10 = this.f69677g - 4;
        while (i5 < i8) {
            int i11 = this.f69676f;
            if (i11 > i10) {
                break;
            }
            if (this.f69678h) {
                byte[] bArr = this.f69675d;
                i6 = (bArr[i11] << 8) | (bArr[i11 + 1] & 255);
                i7 = (bArr[i11 + 3] & 255) | ((bArr[i11 + 2] & 255) << 8);
            } else {
                byte[] bArr2 = this.f69675d;
                int i12 = (bArr2[i11] & 255) | ((bArr2[i11 + 1] & 255) << 8);
                i6 = (bArr2[i11 + 3] << 8) | (bArr2[i11 + 2] & 255);
                i7 = i12;
            }
            this.f69676f = i11 + 4;
            if (i6 != 0) {
                int i13 = 65535 & i6;
                int i14 = i7 | ((i13 - 1) << 16);
                if (i13 > 16) {
                    m62332d(i14, i5 - i3, String.format(" (above 0x%08x)", 1114111));
                }
                int i15 = i5 + 1;
                cArr[i5] = (char) ((i14 >> 10) + 55296);
                int i16 = (i14 & 1023) | Utf8.LOG_SURROGATE_HEADER;
                if (i15 >= i8) {
                    this.f69679i = (char) i14;
                    i5 = i15;
                    break;
                }
                i7 = i16;
                i5 = i15;
            }
            cArr[i5] = (char) i7;
            i5++;
        }
        int i17 = i5 - i3;
        this.f69680j += i17;
        return i17;
    }
}
