package org.apache.commons.p422io.output;

import java.io.Serializable;
import java.io.Writer;

/* JADX INFO: loaded from: classes9.dex */
public class StringBuilderWriter extends Writer implements Serializable {

    /* JADX INFO: renamed from: b */
    private final StringBuilder f185208b = new StringBuilder();

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c3) {
        this.f185208b.append(c3);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        this.f185208b.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i3, int i4) {
        this.f185208b.append(charSequence, i3, i4);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public String toString() {
        return this.f185208b.toString();
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str != null) {
            this.f185208b.append(str);
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) {
        if (cArr != null) {
            this.f185208b.append(cArr, i3, i4);
        }
    }
}
