package org.apache.commons.p422io.input;

import java.io.FilterInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class CloseShieldInputStream extends ProxyInputStream {
    @Override // org.apache.commons.p422io.input.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((FilterInputStream) this).in = ClosedInputStream.f184928b;
    }
}
