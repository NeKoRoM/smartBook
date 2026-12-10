package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes10.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
class AppendableWriter extends Writer {

    /* JADX INFO: renamed from: b */
    private final Appendable f87760b;

    /* JADX INFO: renamed from: c */
    private boolean f87761c;

    /* JADX INFO: renamed from: a */
    private void m81512a() throws IOException {
        if (this.f87761c) {
            throw new IOException("Cannot write to a closed writer.");
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c3) throws IOException {
        m81512a();
        this.f87760b.append(c3);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        m81512a();
        this.f87760b.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i3, int i4) throws IOException {
        m81512a();
        this.f87760b.append(charSequence, i3, i4);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f87761c = true;
        Appendable appendable = this.f87760b;
        if (appendable instanceof Closeable) {
            ((Closeable) appendable).close();
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        m81512a();
        Appendable appendable = this.f87760b;
        if (appendable instanceof Flushable) {
            ((Flushable) appendable).flush();
        }
    }

    @Override // java.io.Writer
    public void write(int i3) throws IOException {
        m81512a();
        this.f87760b.append((char) i3);
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        Preconditions.m79303q(str);
        m81512a();
        this.f87760b.append(str);
    }

    @Override // java.io.Writer
    public void write(String str, int i3, int i4) throws IOException {
        Preconditions.m79303q(str);
        m81512a();
        this.f87760b.append(str, i3, i4 + i3);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        m81512a();
        this.f87760b.append(new String(cArr, i3, i4));
    }
}
