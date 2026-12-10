package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public class SequenceReader extends Reader {

    /* JADX INFO: renamed from: b */
    private Reader f185009b;

    /* JADX INFO: renamed from: c */
    private final Iterator f185010c;

    /* JADX INFO: renamed from: a */
    private Reader m162714a() throws IOException {
        Reader reader = this.f185009b;
        if (reader != null) {
            reader.close();
        }
        if (this.f185010c.hasNext()) {
            this.f185009b = (Reader) this.f185010c.next();
        } else {
            this.f185009b = null;
        }
        return this.f185009b;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (m162714a() != null) {
        }
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        int i3 = -1;
        while (true) {
            Reader reader = this.f185009b;
            if (reader == null || (i3 = reader.read()) != -1) {
                break;
            }
            m162714a();
        }
        return i3;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws IOException {
        Objects.requireNonNull(cArr, "cbuf");
        if (i4 < 0 || i3 < 0 || i3 + i4 > cArr.length) {
            throw new IndexOutOfBoundsException("Array Size=" + cArr.length + ", offset=" + i3 + ", length=" + i4);
        }
        int i5 = 0;
        while (true) {
            Reader reader = this.f185009b;
            if (reader == null) {
                break;
            }
            int i6 = reader.read(cArr, i3, i4);
            if (i6 == -1) {
                m162714a();
            } else {
                i5 += i6;
                i3 += i6;
                i4 -= i6;
                if (i4 <= 0) {
                    break;
                }
            }
        }
        if (i5 > 0) {
            return i5;
        }
        return -1;
    }
}
