package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.p422io.IOUtils;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractByteArrayOutputStream extends OutputStream {

    /* JADX INFO: renamed from: c */
    private int f185162c;

    /* JADX INFO: renamed from: d */
    private int f185163d;

    /* JADX INFO: renamed from: f */
    private byte[] f185164f;

    /* JADX INFO: renamed from: g */
    protected int f185165g;

    /* JADX INFO: renamed from: b */
    private final List f185161b = new ArrayList();

    /* JADX INFO: renamed from: h */
    private boolean f185166h = true;

    @FunctionalInterface
    protected interface InputStreamConstructor<T extends InputStream> {
    }

    /* JADX INFO: renamed from: a */
    protected void m162884a(int i3) {
        if (this.f185162c < this.f185161b.size() - 1) {
            this.f185163d += this.f185164f.length;
            int i4 = this.f185162c + 1;
            this.f185162c = i4;
            this.f185164f = (byte[]) this.f185161b.get(i4);
            return;
        }
        byte[] bArr = this.f185164f;
        if (bArr == null) {
            this.f185163d = 0;
        } else {
            i3 = Math.max(bArr.length << 1, i3 - this.f185163d);
            this.f185163d += this.f185164f.length;
        }
        this.f185162c++;
        byte[] bArrM162255e = IOUtils.m162255e(i3);
        this.f185164f = bArrM162255e;
        this.f185161b.add(bArrM162255e);
    }

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo162885b();

    /* JADX INFO: renamed from: c */
    protected byte[] m162886c() {
        int i3 = this.f185165g;
        if (i3 == 0) {
            return IOUtils.f184634b;
        }
        byte[] bArrM162255e = IOUtils.m162255e(i3);
        int i4 = 0;
        for (byte[] bArr : this.f185161b) {
            int iMin = Math.min(bArr.length, i3);
            System.arraycopy(bArr, 0, bArrM162255e, i4, iMin);
            i4 += iMin;
            i3 -= iMin;
            if (i3 == 0) {
                break;
            }
        }
        return bArrM162255e;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX INFO: renamed from: d */
    protected void m162887d(int i3) {
        int i4 = this.f185165g;
        int i5 = i4 - this.f185163d;
        if (i5 == this.f185164f.length) {
            m162884a(i4 + 1);
            i5 = 0;
        }
        this.f185164f[i5] = (byte) i3;
        this.f185165g++;
    }

    /* JADX INFO: renamed from: e */
    protected void m162888e(byte[] bArr, int i3, int i4) {
        int i5 = this.f185165g;
        int i6 = i5 + i4;
        int i7 = i5 - this.f185163d;
        int i8 = i4;
        while (i8 > 0) {
            int iMin = Math.min(i8, this.f185164f.length - i7);
            System.arraycopy(bArr, (i3 + i4) - i8, this.f185164f, i7, iMin);
            i8 -= iMin;
            if (i8 > 0) {
                m162884a(i6);
                i7 = 0;
            }
        }
        this.f185165g = i6;
    }

    /* JADX INFO: renamed from: g */
    protected void m162889g(OutputStream outputStream) throws IOException {
        int i3 = this.f185165g;
        for (byte[] bArr : this.f185161b) {
            int iMin = Math.min(bArr.length, i3);
            outputStream.write(bArr, 0, iMin);
            i3 -= iMin;
            if (i3 == 0) {
                return;
            }
        }
    }

    public String toString() {
        return new String(mo162885b(), Charset.defaultCharset());
    }
}
