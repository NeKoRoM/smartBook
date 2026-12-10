package net.lingala.zip4j.p413io;

import java.io.IOException;
import java.io.InputStream;
import net.lingala.zip4j.exception.ZipException;

/* JADX INFO: loaded from: classes.dex */
public class ZipInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private BaseInputStream f183621b;

    public ZipInputStream(BaseInputStream baseInputStream) {
        this.f183621b = baseInputStream;
    }

    /* JADX INFO: renamed from: a */
    public void m161271a(boolean z2) throws IOException {
        try {
            this.f183621b.close();
            if (z2 || this.f183621b.mo161251a() == null) {
                return;
            }
            this.f183621b.mo161251a().m161515b();
        } catch (ZipException e3) {
            throw new IOException(e3.getMessage());
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f183621b.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m161271a(false);
    }

    @Override // java.io.InputStream
    public int read() {
        int i3 = this.f183621b.read();
        if (i3 != -1) {
            this.f183621b.mo161251a().m161523u(i3);
        }
        return i3;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.f183621b.read(bArr, i3, i4);
        if (i5 > 0 && this.f183621b.mo161251a() != null) {
            this.f183621b.mo161251a().m161524v(bArr, i3, i5);
        }
        return i5;
    }

    @Override // java.io.InputStream
    public long skip(long j3) {
        return this.f183621b.skip(j3);
    }
}
