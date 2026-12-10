package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.Writer;
import java.lang.Appendable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class AppendableWriter<T extends Appendable> extends Writer {

    /* JADX INFO: renamed from: b */
    private final Appendable f185168b;

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c3) throws IOException {
        this.f185168b.append(c3);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        this.f185168b.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i3, int i4) throws IOException {
        this.f185168b.append(charSequence, i3, i4);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer
    public void write(int i3) throws IOException {
        this.f185168b.append((char) i3);
    }

    @Override // java.io.Writer
    public void write(String str, int i3, int i4) throws IOException {
        Objects.requireNonNull(str, "String is missing");
        this.f185168b.append(str, i3, i4 + i3);
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        Objects.requireNonNull(cArr, "Character array is missing");
        if (i4 >= 0 && i3 + i4 <= cArr.length) {
            for (int i5 = 0; i5 < i4; i5++) {
                this.f185168b.append(cArr[i3 + i5]);
            }
            return;
        }
        throw new IndexOutOfBoundsException("Array Size=" + cArr.length + ", offset=" + i3 + ", length=" + i4);
    }
}
