package org.apache.commons.p422io.output;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.util.function.Consumer;
import org.apache.commons.p422io.IOUtils;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;

/* JADX INFO: loaded from: classes8.dex */
public class ProxyOutputStream extends FilterOutputStream {
    /* JADX INFO: renamed from: a */
    protected void m162930a(int i3) {
    }

    /* JADX INFO: renamed from: b */
    protected void mo162896b(int i3) {
    }

    /* JADX INFO: renamed from: c */
    protected void mo162931c(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IOUtils.m162259i(((FilterOutputStream) this).out, new IOConsumer() { // from class: org.apache.commons.io.output.r
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                this.f185257b.mo162931c((IOException) obj);
            }
        });
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            ((FilterOutputStream) this).out.flush();
        } catch (IOException e3) {
            mo162931c(e3);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i3) throws IOException {
        try {
            mo162896b(1);
            ((FilterOutputStream) this).out.write(i3);
            m162930a(1);
        } catch (IOException e3) {
            mo162931c(e3);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            int iM162275y = IOUtils.m162275y(bArr);
            mo162896b(iM162275y);
            ((FilterOutputStream) this).out.write(bArr);
            m162930a(iM162275y);
        } catch (IOException e3) {
            mo162931c(e3);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        try {
            mo162896b(i4);
            ((FilterOutputStream) this).out.write(bArr, i3, i4);
            m162930a(i4);
        } catch (IOException e3) {
            mo162931c(e3);
        }
    }
}
