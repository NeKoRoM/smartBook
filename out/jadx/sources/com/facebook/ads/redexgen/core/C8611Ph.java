package com.facebook.ads.redexgen.core;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ph */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8611Ph extends InputStream {
    public static byte[] A04;
    public MessageDigest A00;
    public final C9236Zr A01;
    public final InterfaceC8610Pg A02;
    public final FileInputStream A03;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 43);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{-52, -61, -76, -23, -8, -15};
    }

    public C8611Ph(C9236Zr c9236Zr, FileInputStream fileInputStream, InterfaceC8610Pg interfaceC8610Pg) {
        this.A03 = fileInputStream;
        this.A02 = interfaceC8610Pg;
        this.A01 = c9236Zr;
        try {
            this.A00 = MessageDigest.getInstance(A00(0, 3, 84));
        } catch (NoSuchAlgorithmException unused) {
            this.A00 = null;
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.A03.available();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] b3 = new byte[1];
        return read(b3);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.A03.read(bArr, i3, i4);
        if (this.A00 != null) {
            try {
                if (i5 > 0) {
                    this.A00.update(bArr, i3, i5);
                } else if (i5 == -1) {
                    this.A02.A92(C8348LS.A05(this.A00.digest()));
                    this.A00 = null;
                }
            } catch (Exception e3) {
                this.A00 = null;
                this.A01.A07().AAS(A00(3, 3, 90), AbstractC75628E.A13, new C75638F(e3));
            }
        }
        return i5;
    }

    @Override // java.io.InputStream
    public final long skip(long j3) throws IOException {
        int actuallyRead = (int) j3;
        byte[] bArr = new byte[1024];
        long j4 = 0;
        while (actuallyRead > 0) {
            int bytesToRead = read(bArr, 0, Math.min(actuallyRead, 1024));
            if (bytesToRead <= 0) {
                break;
            }
            actuallyRead -= bytesToRead;
            j4 += (long) bytesToRead;
        }
        return j4;
    }
}
