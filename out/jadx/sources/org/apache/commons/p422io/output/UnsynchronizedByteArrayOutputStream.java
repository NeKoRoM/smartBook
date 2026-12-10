package org.apache.commons.p422io.output;

import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes2.dex */
public final class UnsynchronizedByteArrayOutputStream extends AbstractByteArrayOutputStream {

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder extends AbstractStreamBuilder<UnsynchronizedByteArrayOutputStream, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public UnsynchronizedByteArrayOutputStream get() {
            return new UnsynchronizedByteArrayOutputStream(m162309j());
        }
    }

    public UnsynchronizedByteArrayOutputStream(int i3) {
        if (i3 >= 0) {
            m162884a(i3);
            return;
        }
        throw new IllegalArgumentException("Negative initial size: " + i3);
    }

    /* JADX INFO: renamed from: h */
    public static Builder m162974h() {
        return new Builder();
    }

    @Override // org.apache.commons.p422io.output.AbstractByteArrayOutputStream
    /* JADX INFO: renamed from: b */
    public byte[] mo162885b() {
        return m162886c();
    }

    @Override // java.io.OutputStream
    public void write(int i3) {
        m162887d(i3);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) {
        int i5;
        if (i3 < 0 || i3 > bArr.length || i4 < 0 || (i5 = i3 + i4) > bArr.length || i5 < 0) {
            throw new IndexOutOfBoundsException(String.format("offset=%,d, length=%,d", Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        if (i4 == 0) {
            return;
        }
        m162888e(bArr, i3, i4);
    }
}
