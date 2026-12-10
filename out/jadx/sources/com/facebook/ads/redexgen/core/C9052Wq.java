package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wq */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9052Wq implements InterfaceC8076Gx {
    public static String[] A0B = {"O9FvuKNm9Ic7vWVIOgmWo6M6Rn16GEKF", "jzCTQcr3kWPaI80CUjbIE10W230TUzkC", "OGCWJ8MD0aQs1rzTOn0Vjde8DqfkZq8g", "ED1Lm6gLEaTbYzKuTAynsKw0VrQmiyDF", "ADZm06Sr8xsGprSkDFbUPye7calVVjK5", "4YYO9RaBhRqFLuXkLeBvFQjBmPoVatzd", "qTUPArcDYrTCckej64g9Bs5w5vMlxcQY", "EfRxebdqtmYzM7REr089ZAH8rT5xoOFL"};
    public long A00;
    public long A01;
    public C8082H3 A02;
    public C8152IB A03;
    public File A04;
    public FileOutputStream A05;
    public OutputStream A06;
    public final int A07;
    public final long A08;
    public final InterfaceC8104HP A09;
    public final boolean A0A;

    public C9052Wq(InterfaceC8104HP interfaceC8104HP, long j3) {
        this(interfaceC8104HP, j3, CacheDataSink.DEFAULT_BUFFER_SIZE, true);
    }

    public C9052Wq(InterfaceC8104HP interfaceC8104HP, long j3, int i3, boolean z2) {
        this.A09 = (InterfaceC8104HP) AbstractC8120Hf.A01(interfaceC8104HP);
        this.A08 = j3;
        this.A07 = i3;
        this.A0A = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A00() throws IOException {
        if (this.A06 == null) {
            return;
        }
        boolean z2 = false;
        try {
            this.A06.flush();
            if (this.A0A) {
                this.A05.getFD().sync();
            }
            boolean z3 = true;
            Object[] objArr = objArr == true ? 1 : 0;
        } finally {
            AbstractC8161IK.A0X(this.A06);
            this.A06 = null;
            File file = this.A04;
            this.A04 = null;
            if (z2) {
                this.A09.A4j(file);
            } else {
                file.delete();
            }
        }
    }

    private void A01() throws IOException {
        long maxLength;
        if (this.A02.A02 == -1) {
            maxLength = this.A08;
        } else {
            maxLength = Math.min(this.A02.A02 - this.A00, this.A08);
        }
        this.A04 = this.A09.AGu(this.A02.A05, this.A00 + this.A02.A01, maxLength);
        this.A05 = new FileOutputStream(this.A04);
        if (this.A07 > 0) {
            if (this.A03 == null) {
                this.A03 = new C8152IB(this.A05, this.A07);
            } else {
                this.A03.A00(this.A05);
            }
            this.A06 = this.A03;
        } else {
            this.A06 = this.A05;
        }
        this.A01 = 0L;
        if (A0B[1].charAt(8) == 'w') {
            throw new RuntimeException();
        }
        A0B[1] = "Vc4jFbtJFhDJOpD2utN43xt10XGoOu5t";
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8076Gx
    public final void AEG(C8082H3 c8082h3) throws IOException {
        if (c8082h3.A02 == -1 && !c8082h3.A02(2)) {
            this.A02 = null;
            return;
        }
        this.A02 = c8082h3;
        this.A00 = 0L;
        try {
            A01();
        } catch (IOException e3) {
            throw new C9053Wr(e3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8076Gx
    public final void close() throws IOException {
        if (this.A02 == null) {
            return;
        }
        try {
            A00();
        } catch (IOException e3) {
            throw new C9053Wr(e3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8076Gx
    public final void write(byte[] bArr, int i3, int i4) throws IOException {
        if (this.A02 == null) {
            return;
        }
        int i5 = 0;
        while (i5 < i4) {
            try {
                if (this.A01 == this.A08) {
                    A00();
                    A01();
                }
                int bytesWritten = i4 - i5;
                int iMin = (int) Math.min(bytesWritten, this.A08 - this.A01);
                int bytesWritten2 = i3 + i5;
                this.A06.write(bArr, bytesWritten2, iMin);
                i5 += iMin;
                this.A01 += (long) iMin;
                this.A00 += (long) iMin;
            } catch (IOException e3) {
                throw new C9053Wr(e3);
            }
        }
    }
}
