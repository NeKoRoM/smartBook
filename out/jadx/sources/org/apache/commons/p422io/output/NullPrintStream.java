package org.apache.commons.p422io.output;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes8.dex */
public class NullPrintStream extends PrintStream {

    /* JADX INFO: renamed from: b */
    public static final NullPrintStream f185203b;

    /* JADX INFO: renamed from: c */
    public static final NullPrintStream f185204c;

    static {
        NullPrintStream nullPrintStream = new NullPrintStream();
        f185203b = nullPrintStream;
        f185204c = nullPrintStream;
    }

    public NullPrintStream() {
        super(NullOutputStream.f185201b);
    }
}
