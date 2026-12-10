package com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: renamed from: com.bytedance.sdk.component.Sg.YFl.YFl.YFl.vc */
/* JADX INFO: loaded from: classes8.dex */
public class C5949vc extends InputStream {

    /* JADX INFO: renamed from: Sg */
    HttpURLConnection f63998Sg;
    InputStream YFl;

    public C5949vc(InputStream inputStream, HttpURLConnection httpURLConnection) {
        this.YFl = inputStream;
        this.f63998Sg = httpURLConnection;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.YFl;
        if (inputStream != null) {
            return inputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.YFl;
        if (inputStream != null) {
            inputStream.close();
            this.YFl = null;
        }
        HttpURLConnection httpURLConnection = this.f63998Sg;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.f63998Sg = null;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i3) {
        InputStream inputStream = this.YFl;
        if (inputStream != null) {
            inputStream.mark(i3);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        InputStream inputStream = this.YFl;
        if (inputStream != null) {
            return inputStream.markSupported();
        }
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        InputStream inputStream = this.YFl;
        if (inputStream != null) {
            return inputStream.read();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        InputStream inputStream = this.YFl;
        if (inputStream != null) {
            return inputStream.read(bArr);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        InputStream inputStream = this.YFl;
        if (inputStream != null) {
            return inputStream.read(bArr, i3, i4);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        InputStream inputStream = this.YFl;
        if (inputStream != null) {
            inputStream.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j3) throws IOException {
        InputStream inputStream = this.YFl;
        if (inputStream != null) {
            return inputStream.skip(j3);
        }
        return 0L;
    }
}
