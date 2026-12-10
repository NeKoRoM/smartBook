package org.apache.commons.p422io;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class IOIndexedException extends IOException {

    /* JADX INFO: renamed from: b */
    private final int f184632b;

    public IOIndexedException(int i3, Throwable th) {
        super(m162245a(i3, th), th);
        this.f184632b = i3;
    }

    /* JADX INFO: renamed from: a */
    protected static String m162245a(int i3, Throwable th) {
        return String.format("%s #%,d: %s", th == null ? "Null" : th.getClass().getSimpleName(), Integer.valueOf(i3), th != null ? th.getMessage() : "Null");
    }
}
