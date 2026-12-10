package com.fasterxml.jackson.databind.util;

import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes11.dex */
public class ByteBufferBackedOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    protected final ByteBuffer f71509b;

    public ByteBufferBackedOutputStream(ByteBuffer byteBuffer) {
        this.f71509b = byteBuffer;
    }

    @Override // java.io.OutputStream
    public void write(int i3) {
        this.f71509b.put((byte) i3);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) {
        this.f71509b.put(bArr, i3, i4);
    }
}
