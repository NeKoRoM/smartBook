package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class CharSequenceReader extends Reader {

    /* JADX INFO: renamed from: b */
    private CharSequence f87819b;

    /* JADX INFO: renamed from: c */
    private int f87820c;

    /* JADX INFO: renamed from: d */
    private int f87821d;

    public CharSequenceReader(CharSequence charSequence) {
        this.f87819b = (CharSequence) Preconditions.m79303q(charSequence);
    }

    /* JADX INFO: renamed from: a */
    private void m81535a() throws IOException {
        if (this.f87819b == null) {
            throw new IOException("reader closed");
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m81536b() {
        return m81537c() > 0;
    }

    /* JADX INFO: renamed from: c */
    private int m81537c() {
        Objects.requireNonNull(this.f87819b);
        return this.f87819b.length() - this.f87820c;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f87819b = null;
    }

    @Override // java.io.Reader
    public synchronized void mark(int i3) {
        Preconditions.m79293g(i3 >= 0, "readAheadLimit (%s) may not be negative", i3);
        m81535a();
        this.f87821d = this.f87820c;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public synchronized int read() {
        int iCharAt;
        m81535a();
        Objects.requireNonNull(this.f87819b);
        if (m81536b()) {
            CharSequence charSequence = this.f87819b;
            int i3 = this.f87820c;
            this.f87820c = i3 + 1;
            iCharAt = charSequence.charAt(i3);
        } else {
            iCharAt = -1;
        }
        return iCharAt;
    }

    @Override // java.io.Reader, java.lang.Readable
    public synchronized int read(CharBuffer charBuffer) {
        Preconditions.m79303q(charBuffer);
        m81535a();
        Objects.requireNonNull(this.f87819b);
        if (!m81536b()) {
            return -1;
        }
        int iMin = Math.min(charBuffer.remaining(), m81537c());
        for (int i3 = 0; i3 < iMin; i3++) {
            CharSequence charSequence = this.f87819b;
            int i4 = this.f87820c;
            this.f87820c = i4 + 1;
            charBuffer.put(charSequence.charAt(i4));
        }
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized int read(char[] cArr, int i3, int i4) {
        Preconditions.m79308v(i3, i3 + i4, cArr.length);
        m81535a();
        Objects.requireNonNull(this.f87819b);
        if (!m81536b()) {
            return -1;
        }
        int iMin = Math.min(i4, m81537c());
        for (int i5 = 0; i5 < iMin; i5++) {
            CharSequence charSequence = this.f87819b;
            int i6 = this.f87820c;
            this.f87820c = i6 + 1;
            cArr[i3 + i5] = charSequence.charAt(i6);
        }
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized boolean ready() {
        m81535a();
        return true;
    }

    @Override // java.io.Reader
    public synchronized void reset() {
        m81535a();
        this.f87820c = this.f87821d;
    }

    @Override // java.io.Reader
    public synchronized long skip(long j3) {
        int iMin;
        Preconditions.m79295i(j3 >= 0, "n (%s) may not be negative", j3);
        m81535a();
        iMin = (int) Math.min(m81537c(), j3);
        this.f87820c += iMin;
        return iMin;
    }
}
