package org.apache.commons.p422io.input;

import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes6.dex */
public class BoundedReader extends Reader {

    /* JADX INFO: renamed from: b */
    private final Reader f184896b;

    /* JADX INFO: renamed from: c */
    private int f184897c;

    /* JADX INFO: renamed from: d */
    private int f184898d;

    /* JADX INFO: renamed from: f */
    private int f184899f;

    /* JADX INFO: renamed from: g */
    private final int f184900g;

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f184896b.close();
    }

    @Override // java.io.Reader
    public void mark(int i3) throws IOException {
        int i4 = this.f184897c;
        this.f184899f = i3 - i4;
        this.f184898d = i4;
        this.f184896b.mark(i3);
    }

    @Override // java.io.Reader
    public int read() {
        int i3 = this.f184897c;
        if (i3 >= this.f184900g) {
            return -1;
        }
        int i4 = this.f184898d;
        if (i4 >= 0 && i3 - i4 >= this.f184899f) {
            return -1;
        }
        this.f184897c = i3 + 1;
        return this.f184896b.read();
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = read();
            if (i6 == -1) {
                if (i5 == 0) {
                    return -1;
                }
                return i5;
            }
            cArr[i3 + i5] = (char) i6;
        }
        return i4;
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        this.f184897c = this.f184898d;
        this.f184896b.reset();
    }
}
