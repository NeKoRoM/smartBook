package org.apache.commons.p422io.input;

import java.io.FilterReader;
import java.io.IOException;
import java.nio.CharBuffer;
import org.apache.commons.p422io.IOUtils;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ProxyReader extends FilterReader {
    /* JADX INFO: renamed from: a */
    protected void m162680a(int i3) {
    }

    /* JADX INFO: renamed from: b */
    protected void m162681b(int i3) {
    }

    /* JADX INFO: renamed from: c */
    protected void mo162682c(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterReader) this).in.close();
        } catch (IOException e3) {
            mo162682c(e3);
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public synchronized void mark(int i3) {
        try {
            ((FilterReader) this).in.mark(i3);
        } catch (IOException e3) {
            mo162682c(e3);
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public boolean markSupported() {
        return ((FilterReader) this).in.markSupported();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() throws IOException {
        int i3 = 1;
        try {
            m162681b(1);
            int i4 = ((FilterReader) this).in.read();
            if (i4 == -1) {
                i3 = -1;
            }
            m162680a(i3);
            return i4;
        } catch (IOException e3) {
            mo162682c(e3);
            return -1;
        }
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) throws IOException {
        try {
            m162681b(IOUtils.m162274x(charBuffer));
            int i3 = ((FilterReader) this).in.read(charBuffer);
            m162680a(i3);
            return i3;
        } catch (IOException e3) {
            mo162682c(e3);
            return -1;
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr) throws IOException {
        try {
            m162681b(IOUtils.m162276z(cArr));
            int i3 = ((FilterReader) this).in.read(cArr);
            m162680a(i3);
            return i3;
        } catch (IOException e3) {
            mo162682c(e3);
            return -1;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws IOException {
        try {
            m162681b(i4);
            int i5 = ((FilterReader) this).in.read(cArr, i3, i4);
            m162680a(i5);
            return i5;
        } catch (IOException e3) {
            mo162682c(e3);
            return -1;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public boolean ready() throws IOException {
        try {
            return ((FilterReader) this).in.ready();
        } catch (IOException e3) {
            mo162682c(e3);
            return false;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public synchronized void reset() {
        try {
            ((FilterReader) this).in.reset();
        } catch (IOException e3) {
            mo162682c(e3);
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public long skip(long j3) throws IOException {
        try {
            return ((FilterReader) this).in.skip(j3);
        } catch (IOException e3) {
            mo162682c(e3);
            return 0L;
        }
    }
}
