package org.apache.commons.p422io.input;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.p422io.IOUtils;

/* JADX INFO: loaded from: classes2.dex */
public class DemuxInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private final InheritableThreadLocal f184933b;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IOUtils.m162258h((Closeable) this.f184933b.get());
    }

    @Override // java.io.InputStream
    public int read() {
        InputStream inputStream = (InputStream) this.f184933b.get();
        if (inputStream != null) {
            return inputStream.read();
        }
        return -1;
    }
}
