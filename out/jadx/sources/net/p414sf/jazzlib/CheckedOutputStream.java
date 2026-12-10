package net.p414sf.jazzlib;

import java.io.FilterOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public class CheckedOutputStream extends FilterOutputStream {

    /* JADX INFO: renamed from: b */
    private final Checksum f183791b;

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i3) throws IOException {
        ((FilterOutputStream) this).out.write(i3);
        this.f183791b.update(i3);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i3, i4);
        this.f183791b.update(bArr, i3, i4);
    }
}
