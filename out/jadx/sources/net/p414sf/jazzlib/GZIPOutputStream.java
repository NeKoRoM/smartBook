package net.p414sf.jazzlib;

import java.io.FilterOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class GZIPOutputStream extends DeflaterOutputStream {

    /* JADX INFO: renamed from: d */
    protected CRC32 f183853d;

    @Override // net.p414sf.jazzlib.DeflaterOutputStream
    /* JADX INFO: renamed from: b */
    public void mo161641b() throws IOException {
        super.mo161641b();
        int iM161602e = this.f183849c.m161602e();
        int iM161596a = (int) this.f183853d.m161596a();
        ((FilterOutputStream) this).out.write(new byte[]{(byte) iM161596a, (byte) (iM161596a >> 8), (byte) (iM161596a >> 16), (byte) (iM161596a >> 24), (byte) iM161602e, (byte) (iM161602e >> 8), (byte) (iM161602e >> 16), (byte) (iM161602e >> 24)});
    }

    @Override // net.p414sf.jazzlib.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo161641b();
        ((FilterOutputStream) this).out.close();
    }

    @Override // net.p414sf.jazzlib.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i3, int i4) {
        super.write(bArr, i3, i4);
        this.f183853d.update(bArr, i3, i4);
    }
}
