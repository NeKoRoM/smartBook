package org.apache.commons.p422io.output;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.p422io.IOUtils;

/* JADX INFO: loaded from: classes9.dex */
public class DemuxOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    private final InheritableThreadLocal f185192b;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IOUtils.m162258h((Closeable) this.f185192b.get());
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = (OutputStream) this.f185192b.get();
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        OutputStream outputStream = (OutputStream) this.f185192b.get();
        if (outputStream != null) {
            outputStream.write(i3);
        }
    }
}
