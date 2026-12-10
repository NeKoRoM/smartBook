package com.facebook.ads.redexgen.core;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ys */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9175Ys implements InterfaceC7790By {
    public static String[] A07 = {"UVRdrrF5AQHdn5VM3Ax7WcOvit3GJvfg", "IurwM7uI09sQtW0HXBAe", "aEKj", "lR", "u6F3mb", "doA9UZ62L24DYsON", "v0Wrh1Y4KqLJK8wLp", "upnoaaNR"};
    public int A00;
    public int A01;
    public long A02;
    public final long A04;
    public final InterfaceC8078Gz A05;
    public byte[] A03 = new byte[65536];
    public final byte[] A06 = new byte[4096];

    public C9175Ys(InterfaceC8078Gz interfaceC8078Gz, long j3, long j4) {
        this.A05 = interfaceC8078Gz;
        this.A02 = j3;
        this.A04 = j4;
    }

    private int A00(int i3) {
        int bytesSkipped = Math.min(this.A00, i3);
        A05(bytesSkipped);
        return bytesSkipped;
    }

    private int A01(byte[] bArr, int i3, int i4) {
        if (this.A00 == 0) {
            return 0;
        }
        int iMin = Math.min(this.A00, i4);
        System.arraycopy(this.A03, 0, bArr, i3, iMin);
        A05(iMin);
        return iMin;
    }

    private int A02(byte[] bArr, int i3, int i4, int i5, boolean z2) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int i6 = this.A05.read(bArr, i3 + i5, i4 - i5);
            String[] strArr = A07;
            if (strArr[2].length() == strArr[5].length()) {
                throw new RuntimeException();
            }
            A07[4] = "iBALdr";
            if (i6 == -1) {
                if (i5 == 0 && z2) {
                    return -1;
                }
                throw new EOFException();
            }
            return i5 + i6;
        }
        throw new InterruptedException();
    }

    private void A03(int i3) {
        if (i3 != -1) {
            this.A02 += (long) i3;
        }
    }

    private void A04(int i3) {
        int i4 = this.A01 + i3;
        int requiredLength = this.A03.length;
        if (i4 > requiredLength) {
            int requiredLength2 = this.A03.length;
            int requiredLength3 = 524288 + i4;
            int newPeekCapacity = AbstractC8161IK.A06(requiredLength2 * 2, 65536 + i4, requiredLength3);
            this.A03 = Arrays.copyOf(this.A03, newPeekCapacity);
        }
    }

    private void A05(int i3) {
        this.A00 -= i3;
        this.A01 = 0;
        byte[] bArr = this.A03;
        if (this.A00 < this.A03.length - 524288) {
            bArr = new byte[this.A00 + 65536];
        }
        byte[] newPeekBuffer = this.A03;
        System.arraycopy(newPeekBuffer, i3, bArr, 0, this.A00);
        this.A03 = bArr;
    }

    public final boolean A06(int i3, boolean z2) throws InterruptedException, IOException {
        A04(i3);
        int iMin = Math.min(this.A00 - this.A01, i3);
        while (iMin < i3) {
            iMin = A02(this.A03, this.A01, i3, iMin, z2);
            if (iMin == -1) {
                return false;
            }
        }
        int bytesPeeked = this.A01;
        this.A01 = bytesPeeked + i3;
        int i4 = this.A00;
        int bytesPeeked2 = this.A01;
        this.A00 = Math.max(i4, bytesPeeked2);
        if (A07[6].length() == 13) {
            throw new RuntimeException();
        }
        A07[6] = "PCV";
        return true;
    }

    public final boolean A07(int i3, boolean z2) throws InterruptedException, IOException {
        int iA00 = A00(i3);
        while (iA00 < i3 && iA00 != -1) {
            int bytesSkipped = this.A06.length;
            iA00 = A02(this.A06, -iA00, Math.min(i3, bytesSkipped + iA00), iA00, z2);
        }
        A03(iA00);
        return iA00 != -1;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final void A3s(int i3) throws InterruptedException, IOException {
        A06(i3, false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final long A7g() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final long A81() {
        return this.A02 + ((long) this.A01);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final long A86() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final void AEO(byte[] bArr, int i3, int i4) throws InterruptedException, IOException {
        AEP(bArr, i3, i4, false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final boolean AEP(byte[] bArr, int i3, int i4, boolean z2) throws InterruptedException, IOException {
        if (!A06(i4, z2)) {
            return false;
        }
        System.arraycopy(this.A03, this.A01 - i4, bArr, i3, i4);
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final boolean AEp(byte[] bArr, int i3, int i4, boolean z2) throws InterruptedException, IOException {
        int iA01 = A01(bArr, i3, i4);
        while (iA01 < i4 && iA01 != -1) {
            iA01 = A02(bArr, i3, i4, iA01, z2);
        }
        A03(iA01);
        return iA01 != -1;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final void AFq() {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final int AGn(int i3) throws InterruptedException, IOException {
        int bytesSkipped = A00(i3);
        if (bytesSkipped == 0) {
            bytesSkipped = A02(this.A06, 0, Math.min(i3, this.A06.length), 0, true);
        }
        A03(bytesSkipped);
        return bytesSkipped;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final void AGq(int i3) throws InterruptedException, IOException {
        A07(i3, false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final int read(byte[] bArr, int i3, int i4) throws InterruptedException, IOException {
        int bytesRead = A01(bArr, i3, i4);
        if (bytesRead == 0) {
            bytesRead = A02(bArr, i3, i4, 0, true);
        }
        A03(bytesRead);
        return bytesRead;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7790By
    public final void readFully(byte[] bArr, int i3, int i4) throws InterruptedException, IOException {
        AEp(bArr, i3, i4, false);
    }
}
