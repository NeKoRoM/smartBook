package net.p414sf.jazzlib;

import java.io.FilterOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class DeflaterOutputStream extends FilterOutputStream {

    /* JADX INFO: renamed from: b */
    protected byte[] f183848b;

    /* JADX INFO: renamed from: c */
    protected Deflater f183849c;

    /* JADX INFO: renamed from: a */
    protected void m161640a() throws IOException {
        while (!this.f183849c.m161604g()) {
            Deflater deflater = this.f183849c;
            byte[] bArr = this.f183848b;
            int iM161598a = deflater.m161598a(bArr, 0, bArr.length);
            if (iM161598a <= 0) {
                break;
            } else {
                ((FilterOutputStream) this).out.write(this.f183848b, 0, iM161598a);
            }
        }
        if (!this.f183849c.m161604g()) {
            throw new InternalError("Can't deflate all input?");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo161641b() throws IOException {
        this.f183849c.m161599b();
        while (!this.f183849c.m161600c()) {
            Deflater deflater = this.f183849c;
            byte[] bArr = this.f183848b;
            int iM161598a = deflater.m161598a(bArr, 0, bArr.length);
            if (iM161598a <= 0) {
                break;
            } else {
                ((FilterOutputStream) this).out.write(this.f183848b, 0, iM161598a);
            }
        }
        if (!this.f183849c.m161600c()) {
            throw new InternalError("Can't deflate all input?");
        }
        ((FilterOutputStream) this).out.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo161641b();
        ((FilterOutputStream) this).out.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f183849c.m161601d();
        m161640a();
        ((FilterOutputStream) this).out.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i3) throws IOException {
        write(new byte[]{(byte) i3}, 0, 1);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        this.f183849c.m161605h(bArr, i3, i4);
        m161640a();
    }
}
