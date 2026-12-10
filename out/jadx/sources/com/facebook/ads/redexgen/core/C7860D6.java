package com.facebook.ads.redexgen.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.D6 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7860D6 {
    public static String[] A0G = {"rO0OZJw6z6", "aaZ1PuqlEnLnLH0uh8kye4H6vupShwsu", "5d2n1ynsTscs64Ie1ZijKw8edeUX", "XdYDAAdfzTXMLa7AW4crlcJNhIryq833", "hHVLoZdNuWeEAEugaul4BO4ImQQR7t2p", "4twoC8d7INBRsRXpAg06MCBSmEgkqQ0x", "xsd05V2KW0Qtu4gWH7wQnZjvefOmt", "hPU0XcOuH3hqUbmwT7ddYXSmCiMt"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public C8140Hz A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public C7860D6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean A00(C7860D6 c7860d6) {
        if (this.A0F) {
            if (!c7860d6.A0F || this.A03 != c7860d6.A03 || this.A07 != c7860d6.A07 || this.A0C != c7860d6.A0C) {
                return true;
            }
            if (this.A0B && c7860d6.A0B && this.A0A != c7860d6.A0A) {
                return true;
            }
            if (this.A05 != c7860d6.A05 && (this.A05 == 0 || c7860d6.A05 == 0)) {
                return true;
            }
            if (this.A09.A04 == 0 && c7860d6.A09.A04 == 0 && (this.A06 != c7860d6.A06 || this.A02 != c7860d6.A02)) {
                return true;
            }
            if ((this.A09.A04 == 1 && c7860d6.A09.A04 == 1 && (this.A00 != c7860d6.A00 || this.A01 != c7860d6.A01)) || this.A0E != c7860d6.A0E) {
                return true;
            }
            if (this.A0E && c7860d6.A0E && this.A04 != c7860d6.A04) {
                return true;
            }
        }
        return false;
    }

    public final void A02() {
        this.A0D = false;
        this.A0F = false;
    }

    public final void A03(int i3) {
        this.A08 = i3;
        this.A0D = true;
    }

    public final void A04(C8140Hz c8140Hz, int i3, int i4, int i5, int i6, boolean z2, boolean z3, boolean z4, boolean z5, int i7, int i8, int i9, int i10, int i11) {
        this.A09 = c8140Hz;
        this.A05 = i3;
        this.A08 = i4;
        this.A03 = i5;
        this.A07 = i6;
        this.A0C = z2;
        this.A0B = z3;
        this.A0A = z4;
        this.A0E = z5;
        this.A04 = i7;
        this.A06 = i8;
        this.A02 = i9;
        this.A00 = i10;
        this.A01 = i11;
        this.A0F = true;
        this.A0D = true;
    }

    public final boolean A05() {
        if (this.A0D) {
            int i3 = this.A08;
            if (A0G[0].length() == 9) {
                throw new RuntimeException();
            }
            String[] strArr = A0G;
            strArr[6] = "pPTeXoiLCEtvkN2q3qoF43bpwUDrc";
            strArr[5] = "VbLm6dZxTDBAJEz4a5qL5XAV7QNWTJHt";
            if (i3 == 7 || this.A08 == 2) {
                return true;
            }
        }
        return false;
    }
}
