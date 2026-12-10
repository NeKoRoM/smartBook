package org.apache.commons.p422io.input;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.function.Consumer;
import org.apache.commons.p422io.IOUtils;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ProxyInputStream extends FilterInputStream {
    public ProxyInputStream(InputStream inputStream) {
        super(inputStream);
    }

    /* JADX INFO: renamed from: a */
    protected void mo162618a(int i3) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        try {
            return super.available();
        } catch (IOException e3) {
            mo162679c(e3);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m162678b(int i3) {
    }

    /* JADX INFO: renamed from: c */
    protected void mo162679c(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IOUtils.m162259i(((FilterInputStream) this).in, new IOConsumer() { // from class: org.apache.commons.io.input.q
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                this.f185113b.mo162679c((IOException) obj);
            }
        });
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
        ((FilterInputStream) this).in.mark(i3);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i3 = 1;
        try {
            m162678b(1);
            int i4 = ((FilterInputStream) this).in.read();
            if (i4 == -1) {
                i3 = -1;
            }
            mo162618a(i3);
            return i4;
        } catch (IOException e3) {
            mo162679c(e3);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            m162678b(IOUtils.m162275y(bArr));
            int i3 = ((FilterInputStream) this).in.read(bArr);
            mo162618a(i3);
            return i3;
        } catch (IOException e3) {
            mo162679c(e3);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        try {
            m162678b(i4);
            int i5 = ((FilterInputStream) this).in.read(bArr, i3, i4);
            mo162618a(i5);
            return i5;
        } catch (IOException e3) {
            mo162679c(e3);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e3) {
            mo162679c(e3);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) throws IOException {
        try {
            return ((FilterInputStream) this).in.skip(j3);
        } catch (IOException e3) {
            mo162679c(e3);
            return 0L;
        }
    }
}
