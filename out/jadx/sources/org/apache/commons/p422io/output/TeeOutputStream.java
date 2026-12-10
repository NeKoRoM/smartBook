package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class TeeOutputStream extends ProxyOutputStream {

    /* JADX INFO: renamed from: b */
    protected OutputStream f185211b;

    @Override // org.apache.commons.p422io.output.ProxyOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            this.f185211b.close();
        }
    }

    @Override // org.apache.commons.p422io.output.ProxyOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        super.flush();
        this.f185211b.flush();
    }

    @Override // org.apache.commons.p422io.output.ProxyOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(int i3) {
        super.write(i3);
        this.f185211b.write(i3);
    }

    @Override // org.apache.commons.p422io.output.ProxyOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr) {
        super.write(bArr);
        this.f185211b.write(bArr);
    }

    @Override // org.apache.commons.p422io.output.ProxyOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i3, int i4) {
        super.write(bArr, i3, i4);
        this.f185211b.write(bArr, i3, i4);
    }
}
