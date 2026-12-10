package net.p414sf.jazzlib;

import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class CheckedInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: b */
    private final Checksum f183790b;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i3 = ((FilterInputStream) this).in.read();
        if (i3 != -1) {
            this.f183790b.update(i3);
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = ((FilterInputStream) this).in.read(bArr, i3, i4);
        if (i5 != -1) {
            this.f183790b.update(bArr, i3, i5);
        }
        return i5;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j3) {
        int i3;
        if (j3 == 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j3, 1024L);
        byte[] bArr = new byte[iMin];
        long j4 = 0;
        while (j3 > 0 && (i3 = ((FilterInputStream) this).in.read(bArr, 0, iMin)) != -1) {
            long j5 = i3;
            j3 -= j5;
            j4 += j5;
            int iMin2 = (int) Math.min(j3, 1024L);
            this.f183790b.update(bArr, 0, i3);
            iMin = iMin2;
        }
        return j4;
    }
}
