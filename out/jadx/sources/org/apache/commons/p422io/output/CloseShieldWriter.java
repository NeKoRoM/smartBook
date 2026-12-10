package org.apache.commons.p422io.output;

import java.io.FilterWriter;

/* JADX INFO: loaded from: classes6.dex */
public class CloseShieldWriter extends ProxyWriter {
    @Override // org.apache.commons.p422io.output.ProxyWriter, java.io.FilterWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ((FilterWriter) this).out = ClosedWriter.f185177b;
    }
}
