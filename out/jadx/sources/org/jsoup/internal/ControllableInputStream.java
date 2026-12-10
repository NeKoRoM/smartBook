package org.jsoup.internal;

import java.io.FilterInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes13.dex */
public class ControllableInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: b */
    private final boolean f186526b;

    /* JADX INFO: renamed from: c */
    private final int f186527c;

    /* JADX INFO: renamed from: d */
    private long f186528d;

    /* JADX INFO: renamed from: f */
    private long f186529f;

    /* JADX INFO: renamed from: g */
    private int f186530g;

    /* JADX INFO: renamed from: h */
    private int f186531h;

    /* JADX INFO: renamed from: i */
    private boolean f186532i;

    /* JADX INFO: renamed from: a */
    private boolean m164111a() {
        return this.f186529f != 0 && System.nanoTime() - this.f186528d > this.f186529f;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i3) {
        super.mark(i3);
        this.f186531h = this.f186527c - this.f186530g;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5;
        if (this.f186532i || (this.f186526b && this.f186530g <= 0)) {
            return -1;
        }
        if (Thread.currentThread().isInterrupted()) {
            this.f186532i = true;
            return -1;
        }
        if (m164111a()) {
            throw new SocketTimeoutException("Read timeout");
        }
        if (this.f186526b && i4 > (i5 = this.f186530g)) {
            i4 = i5;
        }
        try {
            int i6 = super.read(bArr, i3, i4);
            this.f186530g -= i6;
            return i6;
        } catch (SocketTimeoutException unused) {
            return 0;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        this.f186530g = this.f186527c - this.f186531h;
    }
}
