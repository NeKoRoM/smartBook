package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.Writer;

/* JADX INFO: loaded from: classes10.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class CharStreams {

    /* JADX INFO: loaded from: classes.dex */
    private static final class NullWriter extends Writer {

        /* JADX INFO: renamed from: b */
        private static final NullWriter f87829b = new NullWriter();

        private NullWriter() {
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(char c3) {
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) {
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i3, int i4) {
            Preconditions.m79308v(i3, i4, charSequence == null ? 4 : charSequence.length());
            return this;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return "CharStreams.nullWriter()";
        }

        @Override // java.io.Writer
        public void write(int i3) {
        }

        @Override // java.io.Writer
        public void write(String str) {
            Preconditions.m79303q(str);
        }

        @Override // java.io.Writer
        public void write(String str, int i3, int i4) {
            Preconditions.m79308v(i3, i4 + i3, str.length());
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
            Preconditions.m79303q(cArr);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i3, int i4) {
            Preconditions.m79308v(i3, i4 + i3, cArr.length);
        }
    }
}
