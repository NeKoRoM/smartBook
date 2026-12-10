package com.facebook.ads.redexgen.core;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7814CM {
    public static byte[] A03;
    public static final long[] A04;
    public int A00;
    public int A01;
    public final byte[] A02 = new byte[8];

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{-38, -5, -84, 2, -19, -8, -11, -16, -84, 2, -19, -2, -11, -6, 0, -84, -8, -15, -6, -13, 0, -12, -84, -7, -19, -1, -9, -84, -14, -5, 1, -6, -16};
    }

    static {
        A03();
        A04 = new long[]{128, 64, 32, 16, 8, 4, 2, 1};
    }

    public static int A00(int i3) {
        for (int i4 = 0; i4 < varIntLength; i4++) {
            if ((A04[i4] & ((long) i3)) != 0) {
                return i4 + 1;
            }
        }
        return -1;
    }

    public static long A01(byte[] bArr, int i3, boolean z2) {
        long j3 = ((long) bArr[0]) & 255;
        if (z2) {
            j3 &= A04[i3 - 1] ^ (-1);
        }
        for (int i4 = 1; i4 < i3; i4++) {
            long varint = bArr[i4];
            j3 = (j3 << 8) | (varint & 255);
        }
        return j3;
    }

    public final int A04() {
        return this.A00;
    }

    public final long A05(InterfaceC7790By interfaceC7790By, boolean z2, boolean z3, int i3) throws InterruptedException, IOException {
        if (this.A01 == 0) {
            if (!interfaceC7790By.AEp(this.A02, 0, 1, z2)) {
                return -1L;
            }
            int firstByte = this.A02[0] & 255;
            this.A00 = A00(firstByte);
            if (this.A00 != -1) {
                this.A01 = 1;
            } else {
                throw new IllegalStateException(A02(0, 33, 37));
            }
        }
        int firstByte2 = this.A00;
        if (firstByte2 > i3) {
            this.A01 = 0;
            return -2L;
        }
        if (this.A00 != 1) {
            interfaceC7790By.readFully(this.A02, 1, this.A00 - 1);
        }
        this.A01 = 0;
        return A01(this.A02, this.A00, z3);
    }

    public final void A06() {
        this.A01 = 0;
        this.A00 = 0;
    }
}
