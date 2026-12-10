package org.apache.commons.p422io.output;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class ByteArrayOutputStream extends AbstractByteArrayOutputStream {
    public ByteArrayOutputStream() {
        this(1024);
    }

    public ByteArrayOutputStream(int i3) {
        if (i3 >= 0) {
            synchronized (this) {
                m162884a(i3);
            }
        } else {
            throw new IllegalArgumentException("Negative initial size: " + i3);
        }
    }

    @Override // org.apache.commons.p422io.output.AbstractByteArrayOutputStream
    /* JADX INFO: renamed from: b */
    public synchronized byte[] mo162885b() {
        return m162886c();
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m162894h(OutputStream outputStream) {
        m162889g(outputStream);
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i3) {
        m162887d(i3);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) {
        int i5;
        if (i3 < 0 || i3 > bArr.length || i4 < 0 || (i5 = i3 + i4) > bArr.length || i5 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i4 == 0) {
            return;
        }
        synchronized (this) {
            m162888e(bArr, i3, i4);
        }
    }
}
