package com.fasterxml.jackson.databind.util;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ByteBufferBackedInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    protected final ByteBuffer f71508b;

    public ByteBufferBackedInputStream(ByteBuffer byteBuffer) {
        this.f71508b = byteBuffer;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f71508b.remaining();
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f71508b.hasRemaining()) {
            return this.f71508b.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) {
        if (!this.f71508b.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i4, this.f71508b.remaining());
        this.f71508b.get(bArr, i3, iMin);
        return iMin;
    }
}
