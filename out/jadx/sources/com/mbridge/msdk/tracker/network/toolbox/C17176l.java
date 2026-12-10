package com.mbridge.msdk.tracker.network.toolbox;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C17176l extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a */
    private final C17167c f125663a;

    public C17176l(C17167c c17167c, int i3) {
        this.f125663a = c17167c;
        ((ByteArrayOutputStream) this).buf = c17167c.m114734a(Math.max(i3, 256));
    }

    /* JADX INFO: renamed from: a */
    private void m114753a(int i3) {
        int i4 = ((ByteArrayOutputStream) this).count;
        if (i4 + i3 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        byte[] bArrM114734a = this.f125663a.m114734a((i4 + i3) * 2);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArrM114734a, 0, ((ByteArrayOutputStream) this).count);
        this.f125663a.m114733a(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = bArrM114734a;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f125663a.m114733a(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void finalize() {
        this.f125663a.m114733a(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i3) {
        m114753a(1);
        super.write(i3);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i3, int i4) {
        m114753a(i4);
        if (bArr != null) {
            super.write(bArr, i3, i4);
        }
    }
}
