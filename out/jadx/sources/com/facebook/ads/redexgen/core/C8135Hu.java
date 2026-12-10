package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hu */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8135Hu {
    public static byte[] A02;
    public int A00;
    public long[] A01;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-56, -68, Ascii.f52489SI, 5, Ascii.SYN, 1, -68, 5, Ascii.f52489SI, -68, 41, 78, 86, 65, 76, 73, 68, 0, 73, 78, 68, 69, 88, 0};
    }

    public C8135Hu() {
        this(32);
    }

    public C8135Hu(int i3) {
        this.A01 = new long[i3];
    }

    public final int A02() {
        return this.A00;
    }

    public final long A03(int i3) {
        if (i3 >= 0 && i3 < this.A00) {
            return this.A01[i3];
        }
        throw new IndexOutOfBoundsException(A00(10, 14, 121) + i3 + A00(0, 10, 53) + this.A00);
    }

    public final void A04(long j3) {
        if (this.A00 == this.A01.length) {
            this.A01 = Arrays.copyOf(this.A01, this.A00 * 2);
        }
        long[] jArr = this.A01;
        int i3 = this.A00;
        this.A00 = i3 + 1;
        jArr[i3] = j3;
    }

    public final long[] A05() {
        return Arrays.copyOf(this.A01, this.A00);
    }
}
