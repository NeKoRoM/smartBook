package net.lingala.zip4j.p413io;

import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import net.lingala.zip4j.unzip.UnzipEngine;

/* JADX INFO: loaded from: classes7.dex */
public class InflaterInputStream extends PartInputStream {

    /* JADX INFO: renamed from: m */
    private Inflater f183599m;

    /* JADX INFO: renamed from: n */
    private byte[] f183600n;

    /* JADX INFO: renamed from: o */
    private byte[] f183601o;

    /* JADX INFO: renamed from: p */
    private UnzipEngine f183602p;

    /* JADX INFO: renamed from: q */
    private long f183603q;

    /* JADX INFO: renamed from: r */
    private long f183604r;

    public InflaterInputStream(RandomAccessFile randomAccessFile, long j3, long j4, UnzipEngine unzipEngine) {
        super(randomAccessFile, j3, j4, unzipEngine);
        this.f183601o = new byte[1];
        this.f183599m = new Inflater(true);
        this.f183600n = new byte[4096];
        this.f183602p = unzipEngine;
        this.f183603q = 0L;
        this.f183604r = unzipEngine.m161517j().m161356s();
    }

    /* JADX INFO: renamed from: c */
    private void m161264c() throws EOFException {
        byte[] bArr = this.f183600n;
        int i3 = super.read(bArr, 0, bArr.length);
        if (i3 == -1) {
            throw new EOFException("Unexpected end of ZLIB input stream");
        }
        this.f183599m.setInput(this.f183600n, 0, i3);
    }

    @Override // net.lingala.zip4j.p413io.PartInputStream, net.lingala.zip4j.p413io.BaseInputStream
    /* JADX INFO: renamed from: a */
    public UnzipEngine mo161251a() {
        return super.mo161251a();
    }

    @Override // net.lingala.zip4j.p413io.PartInputStream, net.lingala.zip4j.p413io.BaseInputStream, java.io.InputStream
    public int available() {
        return !this.f183599m.finished() ? 1 : 0;
    }

    @Override // net.lingala.zip4j.p413io.PartInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
    }

    @Override // net.lingala.zip4j.p413io.PartInputStream, net.lingala.zip4j.p413io.BaseInputStream, java.io.InputStream
    public int read() {
        if (read(this.f183601o, 0, 1) == -1) {
            return -1;
        }
        return this.f183601o[0] & 255;
    }

    @Override // net.lingala.zip4j.p413io.PartInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        if (bArr != null) {
            return read(bArr, 0, bArr.length);
        }
        throw new NullPointerException("input buffer is null");
    }

    @Override // net.lingala.zip4j.p413io.PartInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("input buffer is null");
        }
        if (i3 < 0 || i4 < 0 || i4 > bArr.length - i3) {
            throw new IndexOutOfBoundsException();
        }
        if (i4 == 0) {
            return 0;
        }
        try {
            if (this.f183603q >= this.f183604r) {
                return -1;
            }
            while (true) {
                int iInflate = this.f183599m.inflate(bArr, i3, i4);
                if (iInflate != 0) {
                    this.f183603q += (long) iInflate;
                    return iInflate;
                }
                if (!this.f183599m.finished() && !this.f183599m.needsDictionary()) {
                    if (this.f183599m.needsInput()) {
                        m161264c();
                    }
                }
                return -1;
            }
        } catch (DataFormatException e3) {
            String message = e3.getMessage() != null ? e3.getMessage() : "Invalid ZLIB data format";
            UnzipEngine unzipEngine = this.f183602p;
            if (unzipEngine != null && unzipEngine.m161519l().m161395q() && this.f183602p.m161519l().m161383e() == 0) {
                message = message + " - Wrong Password?";
            }
            throw new IOException(message);
        }
    }

    @Override // net.lingala.zip4j.p413io.PartInputStream, java.io.InputStream
    public long skip(long j3) throws IOException {
        if (j3 < 0) {
            throw new IllegalArgumentException("negative skip length");
        }
        int iMin = (int) Math.min(j3, 2147483647L);
        byte[] bArr = new byte[512];
        int i3 = 0;
        while (i3 < iMin) {
            int i4 = iMin - i3;
            if (i4 > 512) {
                i4 = 512;
            }
            int i5 = read(bArr, 0, i4);
            if (i5 == -1) {
                break;
            }
            i3 += i5;
        }
        return i3;
    }
}
