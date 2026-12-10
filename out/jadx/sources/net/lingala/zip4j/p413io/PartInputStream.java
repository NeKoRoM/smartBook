package net.lingala.zip4j.p413io;

import java.io.IOException;
import java.io.RandomAccessFile;
import net.lingala.zip4j.crypto.AESDecrypter;
import net.lingala.zip4j.crypto.IDecrypter;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.unzip.UnzipEngine;

/* JADX INFO: loaded from: classes6.dex */
public class PartInputStream extends BaseInputStream {

    /* JADX INFO: renamed from: b */
    private RandomAccessFile f183605b;

    /* JADX INFO: renamed from: d */
    private long f183607d;

    /* JADX INFO: renamed from: f */
    private UnzipEngine f183608f;

    /* JADX INFO: renamed from: g */
    private IDecrypter f183609g;

    /* JADX INFO: renamed from: k */
    private boolean f183613k;

    /* JADX INFO: renamed from: h */
    private byte[] f183610h = new byte[1];

    /* JADX INFO: renamed from: i */
    private byte[] f183611i = new byte[16];

    /* JADX INFO: renamed from: j */
    private int f183612j = 0;

    /* JADX INFO: renamed from: l */
    private int f183614l = -1;

    /* JADX INFO: renamed from: c */
    private long f183606c = 0;

    public PartInputStream(RandomAccessFile randomAccessFile, long j3, long j4, UnzipEngine unzipEngine) {
        this.f183613k = false;
        this.f183605b = randomAccessFile;
        this.f183608f = unzipEngine;
        this.f183609g = unzipEngine.m161516i();
        this.f183607d = j4;
        this.f183613k = unzipEngine.m161517j().m161361x() && unzipEngine.m161517j().m161345h() == 99;
    }

    /* JADX INFO: renamed from: b */
    private void m161265b() throws IOException {
        IDecrypter iDecrypter;
        if (this.f183613k && (iDecrypter = this.f183609g) != null && (iDecrypter instanceof AESDecrypter) && ((AESDecrypter) iDecrypter).m161209f() == null) {
            byte[] bArr = new byte[10];
            int i3 = this.f183605b.read(bArr);
            if (i3 != 10) {
                if (!this.f183608f.m161520p().m161449l()) {
                    throw new IOException("Error occured while reading stored AES authentication bytes");
                }
                this.f183605b.close();
                RandomAccessFile randomAccessFileM161521s = this.f183608f.m161521s();
                this.f183605b = randomAccessFileM161521s;
                randomAccessFileM161521s.read(bArr, i3, 10 - i3);
            }
            ((AESDecrypter) this.f183608f.m161516i()).m161210h(bArr);
        }
    }

    @Override // net.lingala.zip4j.p413io.BaseInputStream
    /* JADX INFO: renamed from: a */
    public UnzipEngine mo161251a() {
        return this.f183608f;
    }

    @Override // net.lingala.zip4j.p413io.BaseInputStream, java.io.InputStream
    public int available() {
        long j3 = this.f183607d - this.f183606c;
        if (j3 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j3;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f183605b.close();
    }

    @Override // net.lingala.zip4j.p413io.BaseInputStream, java.io.InputStream
    public int read() {
        if (this.f183606c >= this.f183607d) {
            return -1;
        }
        if (!this.f183613k) {
            if (read(this.f183610h, 0, 1) == -1) {
                return -1;
            }
            return this.f183610h[0] & 255;
        }
        int i3 = this.f183612j;
        if (i3 == 0 || i3 == 16) {
            if (read(this.f183611i) == -1) {
                return -1;
            }
            this.f183612j = 0;
        }
        byte[] bArr = this.f183611i;
        int i4 = this.f183612j;
        this.f183612j = i4 + 1;
        return bArr[i4] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        int i5;
        long j3 = i4;
        long j4 = this.f183607d;
        long j5 = this.f183606c;
        if (j3 > j4 - j5 && (i4 = (int) (j4 - j5)) == 0) {
            m161265b();
            return -1;
        }
        if ((this.f183608f.m161516i() instanceof AESDecrypter) && this.f183606c + ((long) i4) < this.f183607d && (i5 = i4 % 16) != 0) {
            i4 -= i5;
        }
        synchronized (this.f183605b) {
            try {
                int i6 = this.f183605b.read(bArr, i3, i4);
                this.f183614l = i6;
                if (i6 < i4 && this.f183608f.m161520p().m161449l()) {
                    this.f183605b.close();
                    RandomAccessFile randomAccessFileM161521s = this.f183608f.m161521s();
                    this.f183605b = randomAccessFileM161521s;
                    if (this.f183614l < 0) {
                        this.f183614l = 0;
                    }
                    int i7 = this.f183614l;
                    int i8 = randomAccessFileM161521s.read(bArr, i7, i4 - i7);
                    if (i8 > 0) {
                        this.f183614l += i8;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i9 = this.f183614l;
        if (i9 > 0) {
            IDecrypter iDecrypter = this.f183609g;
            if (iDecrypter != null) {
                try {
                    iDecrypter.mo161205a(bArr, i3, i9);
                } catch (ZipException e3) {
                    throw new IOException(e3.getMessage());
                }
            }
            this.f183606c += (long) this.f183614l;
        }
        if (this.f183606c >= this.f183607d) {
            m161265b();
        }
        return this.f183614l;
    }

    @Override // java.io.InputStream
    public long skip(long j3) {
        if (j3 < 0) {
            throw new IllegalArgumentException();
        }
        long j4 = this.f183607d;
        long j5 = this.f183606c;
        if (j3 > j4 - j5) {
            j3 = j4 - j5;
        }
        this.f183606c = j5 + j3;
        return j3;
    }
}
