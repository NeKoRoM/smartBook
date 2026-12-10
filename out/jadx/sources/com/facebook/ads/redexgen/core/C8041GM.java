package com.facebook.ads.redexgen.core;

import android.text.Layout;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8041GM {
    public static byte[] A0E;
    public static String[] A0F = {"qGv4Ar1pPX57WAHh5VU", "JK4BXp3", "hkMdgbGuGt", "myKKM", "21uhsW4yaSW", "5251CPxGdu3uRv", "iZvaw", "zE"};
    public float A00;
    public int A01;
    public int A03;
    public Layout.Alignment A08;
    public String A09;
    public String A0A;
    public boolean A0B;
    public boolean A0C;
    public final C8041GM A0D;
    public int A06 = -1;
    public int A07 = -1;
    public int A02 = -1;
    public int A05 = -1;
    public int A04 = -1;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0E = new byte[]{0, Ascii.f52492US, 33, 41, 37, 48, 45, 51, 44, 34, -34, 33, 45, 42, 45, 48, -34, 38, Ascii.f52492US, 49, -34, 44, 45, 50, -34, 32, 35, 35, 44, -34, 34, 35, 36, 39, 44, 35, 34, -20, -52, -11, -12, -6, -90, -23, -11, -14, -11, -8, -90, -18, -25, -7, -90, -12, -11, -6, -90, -24, -21, -21, -12, -90, -22, -21, -20, -17, -12, -21, -22, -76};
    }

    static {
        A02();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    private C8041GM A00(C8041GM c8041gm, boolean z2) {
        if (c8041gm != null) {
            if (!this.A0C && c8041gm.A0C) {
                A0B(c8041gm.A03);
            }
            if (this.A02 == -1) {
                this.A02 = c8041gm.A02;
            }
            if (this.A05 == -1) {
                this.A05 = c8041gm.A05;
            }
            String str = this.A09;
            if (A0F[1].length() != 7) {
                throw new RuntimeException();
            }
            A0F[1] = "BinrSMK";
            if (str == null) {
                this.A09 = c8041gm.A09;
            }
            if (this.A06 == -1) {
                this.A06 = c8041gm.A06;
            }
            if (this.A07 == -1) {
                this.A07 = c8041gm.A07;
            }
            if (this.A08 == null) {
                this.A08 = c8041gm.A08;
            }
            if (this.A04 == -1) {
                this.A04 = c8041gm.A04;
                String[] strArr = A0F;
                if (strArr[3].length() != strArr[6].length()) {
                    throw new RuntimeException();
                }
                A0F[4] = "";
                this.A00 = c8041gm.A00;
            }
            if (z2) {
                boolean z3 = this.A0B;
                if (A0F[7].length() != 4) {
                    A0F[1] = "rTyailN";
                    if (!z3) {
                        if (c8041gm.A0B) {
                            A0A(c8041gm.A01);
                        }
                    }
                } else {
                    A0F[4] = "s2sgnw7Sb4LAyN";
                    if (!z3) {
                        if (c8041gm.A0B) {
                            A0A(c8041gm.A01);
                        }
                    }
                }
            }
        }
        return this;
    }

    public final float A03() {
        return this.A00;
    }

    public final int A04() {
        if (this.A0B) {
            return this.A01;
        }
        throw new IllegalStateException(A01(0, 38, 91));
    }

    public final int A05() {
        if (this.A0C) {
            return this.A03;
        }
        throw new IllegalStateException(A01(38, 32, 35));
    }

    public final int A06() {
        return this.A04;
    }

    public final int A07() {
        if (this.A02 == -1 && this.A05 == -1) {
            return -1;
        }
        int i3 = (this.A02 == 1 ? 1 : 0) | (this.A05 == 1 ? 2 : 0);
        if (A0F[7].length() == 4) {
            throw new RuntimeException();
        }
        A0F[5] = "RqDPD18WM9MqMG";
        return i3;
    }

    public final Layout.Alignment A08() {
        return this.A08;
    }

    public final C8041GM A09(float f3) {
        this.A00 = f3;
        return this;
    }

    public final C8041GM A0A(int i3) {
        this.A01 = i3;
        this.A0B = true;
        return this;
    }

    public final C8041GM A0B(int i3) {
        AbstractC8120Hf.A04(this.A0D == null);
        this.A03 = i3;
        this.A0C = true;
        return this;
    }

    public final C8041GM A0C(int i3) {
        this.A04 = i3;
        return this;
    }

    public final C8041GM A0D(Layout.Alignment alignment) {
        this.A08 = alignment;
        return this;
    }

    public final C8041GM A0E(C8041GM c8041gm) {
        return A00(c8041gm, true);
    }

    public final C8041GM A0F(String str) {
        AbstractC8120Hf.A04(this.A0D == null);
        this.A09 = str;
        return this;
    }

    public final C8041GM A0G(String str) {
        this.A0A = str;
        return this;
    }

    public final C8041GM A0H(boolean z2) {
        AbstractC8120Hf.A04(this.A0D == null);
        this.A02 = z2 ? 1 : 0;
        return this;
    }

    public final C8041GM A0I(boolean z2) {
        AbstractC8120Hf.A04(this.A0D == null);
        this.A05 = z2 ? 1 : 0;
        return this;
    }

    public final C8041GM A0J(boolean z2) {
        AbstractC8120Hf.A04(this.A0D == null);
        this.A06 = z2 ? 1 : 0;
        return this;
    }

    public final C8041GM A0K(boolean z2) {
        AbstractC8120Hf.A04(this.A0D == null);
        this.A07 = z2 ? 1 : 0;
        return this;
    }

    public final String A0L() {
        return this.A09;
    }

    public final String A0M() {
        return this.A0A;
    }

    public final boolean A0N() {
        return this.A0B;
    }

    public final boolean A0O() {
        return this.A0C;
    }

    public final boolean A0P() {
        return this.A06 == 1;
    }

    public final boolean A0Q() {
        return this.A07 == 1;
    }
}
