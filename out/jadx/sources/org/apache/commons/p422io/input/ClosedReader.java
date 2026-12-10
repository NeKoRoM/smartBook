package org.apache.commons.p422io.input;

import java.io.Reader;

/* JADX INFO: loaded from: classes7.dex */
public class ClosedReader extends Reader {

    /* JADX INFO: renamed from: b */
    public static final ClosedReader f184930b;

    /* JADX INFO: renamed from: c */
    public static final ClosedReader f184931c;

    static {
        ClosedReader closedReader = new ClosedReader();
        f184930b = closedReader;
        f184931c = closedReader;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) {
        return -1;
    }
}
