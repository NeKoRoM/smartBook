package org.apache.commons.p422io;

import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public enum StandardLineSeparator {
    CR("\r"),
    CRLF("\r\n"),
    LF("\n");


    /* JADX INFO: renamed from: b */
    private final String f184655b;

    StandardLineSeparator(String str) {
        Objects.requireNonNull(str, "lineSeparator");
        this.f184655b = str;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m162284b(Charset charset) {
        return this.f184655b.getBytes(charset);
    }

    /* JADX INFO: renamed from: c */
    public String m162285c() {
        return this.f184655b;
    }
}
