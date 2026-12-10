package org.apache.commons.p422io.output;

import java.io.FilterOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class CloseShieldOutputStream extends ProxyOutputStream {
    @Override // org.apache.commons.p422io.output.ProxyOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((FilterOutputStream) this).out = ClosedOutputStream.f185175b;
    }
}
