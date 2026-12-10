package com.fasterxml.jackson.core.p195io;

import com.fasterxml.jackson.core.util.BufferRecycler;
import com.fasterxml.jackson.core.util.TextBuffer;
import java.io.Writer;

/* JADX INFO: loaded from: classes14.dex */
public final class SegmentedStringWriter extends Writer {

    /* JADX INFO: renamed from: b */
    private final TextBuffer f69667b;

    public SegmentedStringWriter(BufferRecycler bufferRecycler) {
        this.f69667b = new TextBuffer(bufferRecycler);
    }

    /* JADX INFO: renamed from: a */
    public String m62328a() {
        String strM62837l = this.f69667b.m62837l();
        this.f69667b.m62847x();
        return strM62837l;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c3) {
        write(c3);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        String string = charSequence.toString();
        this.f69667b.m62830b(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i3, int i4) {
        String string = charSequence.subSequence(i3, i4).toString();
        this.f69667b.m62830b(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer
    public void write(int i3) {
        this.f69667b.m62829a((char) i3);
    }

    @Override // java.io.Writer
    public void write(String str) {
        this.f69667b.m62830b(str, 0, str.length());
    }

    @Override // java.io.Writer
    public void write(String str, int i3, int i4) {
        this.f69667b.m62830b(str, i3, i4);
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        this.f69667b.m62831c(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) {
        this.f69667b.m62831c(cArr, i3, i4);
    }
}
