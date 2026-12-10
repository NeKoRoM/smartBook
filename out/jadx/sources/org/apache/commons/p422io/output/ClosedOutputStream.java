package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class ClosedOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    public static final ClosedOutputStream f185175b;

    /* JADX INFO: renamed from: c */
    public static final ClosedOutputStream f185176c;

    static {
        ClosedOutputStream closedOutputStream = new ClosedOutputStream();
        f185175b = closedOutputStream;
        f185176c = closedOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        throw new IOException("flush() failed: stream is closed");
    }

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        throw new IOException("write(" + i3 + ") failed: stream is closed");
    }
}
