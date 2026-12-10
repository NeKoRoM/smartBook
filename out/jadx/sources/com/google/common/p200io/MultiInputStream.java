package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class MultiInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private Iterator f87858b;

    /* JADX INFO: renamed from: c */
    private InputStream f87859c;

    public MultiInputStream(Iterator it) {
        this.f87858b = (Iterator) Preconditions.m79303q(it);
        m81560a();
    }

    /* JADX INFO: renamed from: a */
    private void m81560a() {
        close();
        if (this.f87858b.hasNext()) {
            this.f87859c = ((ByteSource) this.f87858b.next()).mo81520a();
        }
    }

    @Override // java.io.InputStream
    public int available() {
        InputStream inputStream = this.f87859c;
        if (inputStream == null) {
            return 0;
        }
        return inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = this.f87859c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } finally {
                this.f87859c = null;
            }
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        while (true) {
            InputStream inputStream = this.f87859c;
            if (inputStream == null) {
                return -1;
            }
            int i3 = inputStream.read();
            if (i3 != -1) {
                return i3;
            }
            m81560a();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        Preconditions.m79303q(bArr);
        while (true) {
            InputStream inputStream = this.f87859c;
            if (inputStream == null) {
                return -1;
            }
            int i5 = inputStream.read(bArr, i3, i4);
            if (i5 != -1) {
                return i5;
            }
            m81560a();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j3) throws IOException {
        InputStream inputStream = this.f87859c;
        if (inputStream == null || j3 <= 0) {
            return 0L;
        }
        long jSkip = inputStream.skip(j3);
        if (jSkip != 0) {
            return jSkip;
        }
        if (read() == -1) {
            return 0L;
        }
        return this.f87859c.skip(j3 - 1) + 1;
    }
}
