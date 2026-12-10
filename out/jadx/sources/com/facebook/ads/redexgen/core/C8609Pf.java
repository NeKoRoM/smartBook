package com.facebook.ads.redexgen.core;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8609Pf extends InputStream {
    public static String[] A07 = {"B8lxMUavHKfoRp1ohdiOuIMzoadcXLBz", "taDtiJzBvL", "1gxctnmp", "xW0DP8NMjWRKl", "7bIhL0zS", "nSBO3UXQ6VW4x", "omPJR1lrO3rz1FXfY5MEGpCyJVEjNQz7", "CC4tEEDcP37TF"};
    public int A00;
    public long A01;
    public InterfaceC8078Gz A02;
    public final Uri A03;
    public final C9236Zr A04;
    public final InterfaceC8077Gy A05;
    public final String A06;

    public C8609Pf(C9236Zr c9236Zr, Uri uri, InterfaceC8077Gy interfaceC8077Gy) throws IOException {
        this.A04 = c9236Zr;
        this.A05 = interfaceC8077Gy;
        this.A03 = uri;
        this.A06 = C8724RW.A08(this.A04, this.A03);
        A00(0);
    }

    private void A00(int i3) throws IOException {
        if (this.A02 != null) {
            this.A02.close();
        }
        this.A02 = this.A05.A4t();
        this.A01 = (int) this.A02.AEE(new C8082H3(this.A03, i3, -1L, this.A06));
    }

    @Override // java.io.InputStream
    public final int available() {
        return ((int) this.A01) - this.A00;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.A02.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] b3 = new byte[1];
        return read(b3);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.A02.read(bArr, i3, i4);
        int read = this.A00;
        this.A00 = read + i5;
        return i5;
    }

    @Override // java.io.InputStream
    public final long skip(long j3) throws IOException {
        long j4 = this.A01 - ((long) this.A00);
        if (j4 <= 0) {
            return 0L;
        }
        if (j3 > j4) {
            j3 = j4;
        }
        this.A00 = (int) (((long) this.A00) + j3);
        A00(this.A00);
        if (A07[0].charAt(28) != 'X') {
            throw new RuntimeException();
        }
        A07[1] = "2";
        return j3;
    }
}
