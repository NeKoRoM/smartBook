package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.Writer;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class TeeReader extends ProxyReader {

    /* JADX INFO: renamed from: b */
    private final Writer f185035b;

    /* JADX INFO: renamed from: c */
    private final boolean f185036c;

    @Override // org.apache.commons.p422io.input.ProxyReader, java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            if (this.f185036c) {
                this.f185035b.close();
            }
        }
    }

    @Override // org.apache.commons.p422io.input.ProxyReader, java.io.FilterReader, java.io.Reader
    public int read() throws IOException {
        int i3 = super.read();
        if (i3 != -1) {
            this.f185035b.write(i3);
        }
        return i3;
    }

    @Override // org.apache.commons.p422io.input.ProxyReader, java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) throws IOException {
        int iPosition = charBuffer.position();
        int i3 = super.read(charBuffer);
        if (i3 != -1) {
            int iPosition2 = charBuffer.position();
            int iLimit = charBuffer.limit();
            try {
                charBuffer.position(iPosition).limit(iPosition2);
                this.f185035b.append((CharSequence) charBuffer);
            } finally {
                charBuffer.position(iPosition2).limit(iLimit);
            }
        }
        return i3;
    }

    @Override // org.apache.commons.p422io.input.ProxyReader, java.io.Reader
    public int read(char[] cArr) throws IOException {
        int i3 = super.read(cArr);
        if (i3 != -1) {
            this.f185035b.write(cArr, 0, i3);
        }
        return i3;
    }

    @Override // org.apache.commons.p422io.input.ProxyReader, java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws IOException {
        int i5 = super.read(cArr, i3, i4);
        if (i5 != -1) {
            this.f185035b.write(cArr, i3, i5);
        }
        return i5;
    }
}
