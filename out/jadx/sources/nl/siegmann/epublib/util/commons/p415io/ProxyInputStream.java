package nl.siegmann.epublib.util.commons.p415io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ProxyInputStream extends FilterInputStream {
    public ProxyInputStream(InputStream inputStream) {
        super(inputStream);
    }

    /* JADX INFO: renamed from: a */
    protected void m161918a(int i3) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        try {
            return super.available();
        } catch (IOException e3) {
            m161920c(e3);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m161919b(int i3) {
    }

    /* JADX INFO: renamed from: c */
    protected void m161920c(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterInputStream) this).in.close();
        } catch (IOException e3) {
            m161920c(e3);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i3) {
        ((FilterInputStream) this).in.mark(i3);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i3 = 1;
        try {
            m161919b(1);
            int i4 = ((FilterInputStream) this).in.read();
            if (i4 == -1) {
                i3 = -1;
            }
            m161918a(i3);
            return i4;
        } catch (IOException e3) {
            m161920c(e3);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int length;
        if (bArr != null) {
            try {
                length = bArr.length;
            } catch (IOException e3) {
                m161920c(e3);
                return -1;
            }
        } else {
            length = 0;
        }
        m161919b(length);
        int i3 = ((FilterInputStream) this).in.read(bArr);
        m161918a(i3);
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        try {
            m161919b(i4);
            int i5 = ((FilterInputStream) this).in.read(bArr, i3, i4);
            m161918a(i5);
            return i5;
        } catch (IOException e3) {
            m161920c(e3);
            return -1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e3) {
            m161920c(e3);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) throws IOException {
        try {
            return ((FilterInputStream) this).in.skip(j3);
        } catch (IOException e3) {
            m161920c(e3);
            return 0L;
        }
    }
}
