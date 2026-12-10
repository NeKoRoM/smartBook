package org.apache.commons.p422io.input;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class ClosedInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    public static final ClosedInputStream f184928b;

    /* JADX INFO: renamed from: c */
    public static final ClosedInputStream f184929c;

    static {
        ClosedInputStream closedInputStream = new ClosedInputStream();
        f184928b = closedInputStream;
        f184929c = closedInputStream;
    }

    @Override // java.io.InputStream
    public int read() {
        return -1;
    }
}
