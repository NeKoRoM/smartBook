package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.C5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7797C5 {
    public static byte[] A02;
    public final C7799C7 A00;
    public final C7799C7 A01;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-106, -118, 101, -72};
    }

    public C7797C5(C7799C7 c7799c7) {
        this(c7799c7, c7799c7);
    }

    public C7797C5(C7799C7 c7799c7, C7799C7 c7799c8) {
        this.A00 = (C7799C7) AbstractC8120Hf.A01(c7799c7);
        this.A01 = (C7799C7) AbstractC8120Hf.A01(c7799c8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7797C5 c7797c5 = (C7797C5) obj;
        return this.A00.equals(c7797c5.A00) && this.A01.equals(c7797c5.A01);
    }

    public final int hashCode() {
        return (this.A00.hashCode() * 31) + this.A01.hashCode();
    }

    public final String toString() {
        return A00(2, 1, 0) + this.A00 + (this.A00.equals(this.A01) ? A00(0, 0, 17) : A00(0, 2, 96) + this.A01) + A00(3, 1, 81);
    }
}
