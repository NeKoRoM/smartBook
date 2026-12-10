package org.apache.commons.p422io.output;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class NullOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    public static final NullOutputStream f185201b;

    /* JADX INFO: renamed from: c */
    public static final NullOutputStream f185202c;

    static {
        NullOutputStream nullOutputStream = new NullOutputStream();
        f185201b = nullOutputStream;
        f185202c = nullOutputStream;
    }

    @Override // java.io.OutputStream
    public void write(int i3) {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) {
    }
}
