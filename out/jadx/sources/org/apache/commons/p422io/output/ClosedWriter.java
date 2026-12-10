package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
public class ClosedWriter extends Writer {

    /* JADX INFO: renamed from: b */
    public static final ClosedWriter f185177b;

    /* JADX INFO: renamed from: c */
    public static final ClosedWriter f185178c;

    static {
        ClosedWriter closedWriter = new ClosedWriter();
        f185177b = closedWriter;
        f185178c = closedWriter;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        throw new IOException("flush() failed: stream is closed");
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        throw new IOException("write(" + new String(cArr) + ", " + i3 + ", " + i4 + ") failed: stream is closed");
    }
}
