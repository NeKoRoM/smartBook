package org.jsoup.internal;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class ConstrainableInputStream extends BufferedInputStream {

    /* JADX INFO: renamed from: b */
    private final boolean f186520b;

    /* JADX INFO: renamed from: c */
    private final int f186521c;

    /* JADX INFO: renamed from: d */
    private long f186522d;

    /* JADX INFO: renamed from: f */
    private long f186523f;

    /* JADX INFO: renamed from: g */
    private int f186524g;

    /* JADX INFO: renamed from: h */
    private boolean f186525h;

    /* JADX INFO: renamed from: a */
    private boolean m164110a() {
        return this.f186523f != 0 && System.nanoTime() - this.f186522d > this.f186523f;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5;
        if (this.f186525h || (this.f186520b && this.f186524g <= 0)) {
            return -1;
        }
        if (Thread.currentThread().isInterrupted()) {
            this.f186525h = true;
            return -1;
        }
        if (m164110a()) {
            throw new SocketTimeoutException("Read timeout");
        }
        if (this.f186520b && i4 > (i5 = this.f186524g)) {
            i4 = i5;
        }
        try {
            int i6 = super.read(bArr, i3, i4);
            this.f186524g -= i6;
            return i6;
        } catch (SocketTimeoutException unused) {
            return 0;
        }
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        this.f186524g = this.f186521c - ((BufferedInputStream) this).markpos;
    }
}
