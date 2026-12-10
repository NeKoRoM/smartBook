package org.apache.commons.p422io.input.buffer;

import java.io.FilterInputStream;
import java.io.IOException;
import java.util.Objects;
import org.apache.commons.p422io.IOUtils;

/* JADX INFO: loaded from: classes2.dex */
public class CircularBufferInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: b */
    protected final CircularByteBuffer f185085b;

    /* JADX INFO: renamed from: c */
    private boolean f185086c;

    /* JADX INFO: renamed from: a */
    protected void m162821a() throws IOException {
        if (this.f185086c) {
            return;
        }
        int iM162826d = this.f185085b.m162826d();
        byte[] bArrM162255e = IOUtils.m162255e(iM162826d);
        while (iM162826d > 0) {
            int i3 = ((FilterInputStream) this).in.read(bArrM162255e, 0, iM162826d);
            if (i3 == -1) {
                this.f185086c = true;
                return;
            } else if (i3 > 0) {
                this.f185085b.m162823a(bArrM162255e, 0, i3);
                iM162826d -= i3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    protected boolean m162822b(int i3) throws IOException {
        if (this.f185085b.m162825c() < i3) {
            m162821a();
        }
        return this.f185085b.m162827e();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.f185086c = true;
        this.f185085b.m162824b();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (m162822b(1)) {
            return this.f185085b.m162828f() & 255;
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        Objects.requireNonNull(bArr, "targetBuffer");
        if (i3 < 0) {
            throw new IllegalArgumentException("Offset must not be negative");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("Length must not be negative");
        }
        if (!m162822b(i4)) {
            return -1;
        }
        int iMin = Math.min(i4, this.f185085b.m162825c());
        for (int i5 = 0; i5 < iMin; i5++) {
            bArr[i3 + i5] = this.f185085b.m162828f();
        }
        return iMin;
    }
}
