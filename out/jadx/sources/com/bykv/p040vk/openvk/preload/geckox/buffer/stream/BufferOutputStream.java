package com.bykv.p040vk.openvk.preload.geckox.buffer.stream;

import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public class BufferOutputStream extends AbstractC5606b {
    private InterfaceC5601a mBuffer;

    public BufferOutputStream(InterfaceC5601a interfaceC5601a) {
        this.mBuffer = interfaceC5601a;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // java.io.OutputStream
    public void write(int i3) throws IOException {
        this.mBuffer.mo56026a(i3);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.stream.AbstractC5606b
    public void write(long j3, int i3) throws IOException {
        synchronized (this) {
            this.mBuffer.mo56031b(j3);
            this.mBuffer.mo56026a(i3);
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.stream.AbstractC5606b
    public void write(long j3, byte[] bArr) throws IOException {
        synchronized (this) {
            this.mBuffer.mo56031b(j3);
            this.mBuffer.mo56027a(bArr);
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.buffer.stream.AbstractC5606b
    public void write(long j3, byte[] bArr, int i3, int i4) throws IOException {
        synchronized (this) {
            this.mBuffer.mo56031b(j3);
            this.mBuffer.mo56023a(bArr, i3, i4);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.mBuffer.mo56027a(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        this.mBuffer.mo56023a(bArr, i3, i4);
    }
}
