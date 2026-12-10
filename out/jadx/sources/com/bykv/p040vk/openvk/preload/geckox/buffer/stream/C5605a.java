package com.bykv.p040vk.openvk.preload.geckox.buffer.stream;

import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.buffer.stream.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5605a extends InputStream {

    /* JADX INFO: renamed from: a */
    private InterfaceC5601a f62755a;

    /* JADX INFO: renamed from: b */
    private long f62756b;

    public C5605a(InterfaceC5601a interfaceC5601a) {
        this.f62755a = interfaceC5601a;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long jMo56030b = this.f62755a.mo56030b() - this.f62755a.mo56032c();
        if (jMo56030b > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jMo56030b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i3) {
        this.f62756b = i3;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        return this.f62755a.mo56033d();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return this.f62755a.mo56028b(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        return this.f62755a.mo56029b(bArr, i3, i4);
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        this.f62755a.mo56031b(this.f62756b);
    }

    @Override // java.io.InputStream
    public final long skip(long j3) throws IOException {
        return this.f62755a.mo56024a(j3);
    }
}
