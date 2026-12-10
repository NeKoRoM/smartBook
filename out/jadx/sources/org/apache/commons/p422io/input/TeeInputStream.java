package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes13.dex */
public class TeeInputStream extends ProxyInputStream {

    /* JADX INFO: renamed from: b */
    private final OutputStream f185033b;

    /* JADX INFO: renamed from: c */
    private final boolean f185034c;

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            if (this.f185034c) {
                this.f185033b.close();
            }
        }
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i3 = super.read();
        if (i3 != -1) {
            this.f185033b.write(i3);
        }
        return i3;
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i3 = super.read(bArr);
        if (i3 != -1) {
            this.f185033b.write(bArr, 0, i3);
        }
        return i3;
    }

    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = super.read(bArr, i3, i4);
        if (i5 != -1) {
            this.f185033b.write(bArr, i3, i5);
        }
        return i5;
    }
}
