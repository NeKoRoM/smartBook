package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9091XT implements InterfaceC7801C9 {
    public static String[] A0F = {"3qzXOmg4s2331UA7hG", "9bk", "VVdoXs4tz6DPKYHGOZRt6RiMCyELY1A5", "g7JlN9bgbBs41PAJ4JuNA0qeFJ1c1UUN", "LKvHqs3IZORZ6jeOQe1pAUwl2aVi1yge", "34f97P4Qb7PfWYgeR24LPv7AajWY1fA6", "GiS2v9udXUeFFnoeEASPbMACNgmzJ", "g0nN8wixzNmLcgKoJI"};
    public long A00;
    public long A01;
    public Format A02;
    public Format A03;
    public C7973FE A04;
    public C7973FE A05;
    public C7973FE A06;
    public InterfaceC7974FF A07;
    public boolean A08;
    public boolean A09;
    public final int A0A;
    public final InterfaceC8070Gr A0D;
    public final C7972FD A0C = new C7972FD();
    public final C7971FC A0B = new C7971FC();
    public final C8145I4 A0E = new C8145I4(32);

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A07(C9179Yw c9179Yw, C7971FC c7971fc) {
        int iA0I;
        long j3 = c7971fc.A01;
        this.A0E.A0W(1);
        A06(j3, this.A0E.A00, 1);
        long j4 = j3 + 1;
        byte b3 = this.A0E.A00[0];
        boolean z2 = (b3 & 128) != 0;
        int i3 = b3 & Ascii.DEL;
        C7747BF c7747bf = c9179Yw.A02;
        String[] strArr = A0F;
        if (strArr[7].length() != strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[7] = "6HdF621ULlaMIov5Sn";
        strArr2[0] = "aYQM3gHOLvWB46aIdh";
        if (c7747bf.A04 == null) {
            c9179Yw.A02.A04 = new byte[16];
        }
        A06(j4, c9179Yw.A02.A04, i3);
        long j5 = j4 + ((long) i3);
        if (z2) {
            this.A0E.A0W(2);
            A06(j5, this.A0E.A00, 2);
            j5 += 2;
            iA0I = this.A0E.A0I();
        } else {
            iA0I = 1;
        }
        int[] iArr = c9179Yw.A02.A06;
        if (iArr == null || iArr.length < iA0I) {
            iArr = new int[iA0I];
        }
        int[] iArr2 = c9179Yw.A02.A07;
        if (iArr2 == null || iArr2.length < iA0I) {
            iArr2 = new int[iA0I];
        }
        if (z2) {
            int i4 = iA0I * 6;
            this.A0E.A0W(i4);
            A06(j5, this.A0E.A00, i4);
            j5 += (long) i4;
            this.A0E.A0Y(0);
            for (int i5 = 0; i5 < iA0I; i5++) {
                iArr[i5] = this.A0E.A0I();
                iArr2[i5] = this.A0E.A0H();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = c7971fc.A00 - ((int) (j5 - c7971fc.A01));
        }
        C7800C8 c7800c8 = c7971fc.A02;
        c9179Yw.A02.A03(iA0I, iArr, iArr2, c7800c8.A03, c9179Yw.A02.A04, c7800c8.A01, c7800c8.A02, c7800c8.A00);
        int i6 = (int) (j5 - c7971fc.A01);
        c7971fc.A01 += (long) i6;
        c7971fc.A00 -= i6;
    }

    public C9091XT(InterfaceC8070Gr interfaceC8070Gr) {
        this.A0D = interfaceC8070Gr;
        this.A0A = interfaceC8070Gr.A7b();
        this.A04 = new C7973FE(0L, this.A0A);
        this.A05 = this.A04;
        this.A06 = this.A04;
    }

    private int A00(int i3) {
        if (!this.A06.A02) {
            this.A06.A02(this.A0D.A3t(), new C7973FE(this.A06.A03, this.A0A));
        }
        return Math.min(i3, (int) (this.A06.A03 - this.A01));
    }

    public static Format A01(Format format, long j3) {
        if (format == null) {
            return null;
        }
        if (j3 == 0) {
            return format;
        }
        long j4 = format.A0G;
        String[] strArr = A0F;
        if (strArr[5].charAt(28) != strArr[4].charAt(28)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0F;
        strArr2[5] = "iKt3Y1BQ3CJXTdnfarGB4lWbdbXT1axy";
        strArr2[4] = "iefBNEa9mmKDxjNV7WvFRyBB3S0z1vzT";
        if (j4 != Long.MAX_VALUE) {
            return format.A0H(format.A0G + j3);
        }
        return format;
    }

    private void A02(int i3) {
        this.A01 += (long) i3;
        if (this.A01 == this.A06.A03) {
            this.A06 = this.A06.A00;
        }
    }

    private void A03(long j3) {
        while (j3 >= this.A05.A03) {
            this.A05 = this.A05.A00;
        }
    }

    private void A04(long j3) {
        if (j3 == -1) {
            return;
        }
        while (j3 >= this.A04.A03) {
            this.A0D.AEz(this.A04.A01);
            this.A04 = this.A04.A01();
        }
        if (this.A05.A04 < this.A04.A04) {
            this.A05 = this.A04;
        }
    }

    private void A05(long j3, ByteBuffer byteBuffer, int i3) {
        A03(j3);
        while (i3 > 0) {
            int remaining = (int) (this.A05.A03 - j3);
            int iMin = Math.min(i3, remaining);
            byte[] bArr = this.A05.A01.A01;
            int remaining2 = this.A05.A00(j3);
            byteBuffer.put(bArr, remaining2, iMin);
            i3 -= iMin;
            j3 += (long) iMin;
            if (j3 == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A06(long j3, byte[] bArr, int i3) {
        A03(j3);
        int i4 = i3;
        while (i4 > 0) {
            int iMin = Math.min(i4, (int) (this.A05.A03 - j3));
            byte[] bArr2 = this.A05.A01.A01;
            int toCopy = this.A05.A00(j3);
            int remaining = i3 - i4;
            System.arraycopy(bArr2, toCopy, bArr, remaining, iMin);
            i4 -= iMin;
            j3 += (long) iMin;
            if (j3 == this.A05.A03) {
                this.A05 = this.A05.A00;
            }
        }
    }

    private void A08(C7973FE c7973fe) {
        if (!c7973fe.A02) {
            return;
        }
        boolean z2 = this.A06.A02;
        C8069Gq[] c8069GqArr = new C8069Gq[(z2 ? 1 : 0) + (((int) (this.A06.A04 - c7973fe.A04)) / this.A0A)];
        for (int i3 = 0; i3 < c8069GqArr.length; i3++) {
            c8069GqArr[i3] = c7973fe.A01;
            c7973fe = c7973fe.A01();
        }
        this.A0D.AF0(c8069GqArr);
    }

    private final void A09(boolean z2) {
        this.A0C.A0H(z2);
        A08(this.A04);
        this.A04 = new C7973FE(0L, this.A0A);
        this.A05 = this.A04;
        this.A06 = this.A04;
        this.A01 = 0L;
        this.A0D.AHB();
    }

    public final int A0A() {
        return this.A0C.A07();
    }

    public final int A0B() {
        return this.A0C.A05();
    }

    public final int A0C() {
        return this.A0C.A06();
    }

    public final int A0D(long j3, boolean z2, boolean z3) {
        return this.A0C.A08(j3, z2, z3);
    }

    public final int A0E(C76649u c76649u, C9179Yw c9179Yw, boolean z2, boolean z3, long j3) {
        int result = this.A0C.A09(c76649u, c9179Yw, z2, z3, this.A02, this.A0B);
        switch (result) {
            case C16907C.RESULT_FORMAT_READ /* -5 */:
                this.A02 = c76649u.A00;
                return -5;
            case C16907C.RESULT_BUFFER_READ /* -4 */:
                if (!c9179Yw.A04()) {
                    if (c9179Yw.A00 < j3) {
                        c9179Yw.A00(Integer.MIN_VALUE);
                    }
                    boolean zA0A = c9179Yw.A0A();
                    String[] strArr = A0F;
                    String str = strArr[3];
                    String str2 = strArr[2];
                    int iCharAt = str.charAt(7);
                    int result2 = str2.charAt(7);
                    if (iCharAt == result2) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0F;
                    strArr2[7] = "nHnyKFMdmGIlRqyLio";
                    strArr2[0] = "5Se0YnkMdMNTcGBGkq";
                    if (zA0A) {
                        A07(c9179Yw, this.A0B);
                    }
                    int result3 = this.A0B.A00;
                    c9179Yw.A09(result3);
                    long j4 = this.A0B.A01;
                    ByteBuffer byteBuffer = c9179Yw.A01;
                    int result4 = this.A0B.A00;
                    A05(j4, byteBuffer, result4);
                    return -4;
                }
                return -4;
            case -3:
                return -3;
            default:
                throw new IllegalStateException();
        }
    }

    public final long A0F() {
        return this.A0C.A0B();
    }

    public final Format A0G() {
        return this.A0C.A0E();
    }

    public final void A0H() {
        A04(this.A0C.A0A());
    }

    public final void A0I() {
        A09(false);
    }

    public final void A0J() {
        this.A0C.A0F();
        this.A05 = this.A04;
    }

    public final void A0K(long j3, boolean z2, boolean z3) {
        A04(this.A0C.A0D(j3, z2, z3));
    }

    public final void A0L(InterfaceC7974FF interfaceC7974FF) {
        this.A07 = interfaceC7974FF;
    }

    public final boolean A0M() {
        return this.A0C.A0I();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7801C9
    public final void A69(Format format) {
        Format formatA01 = A01(format, this.A00);
        boolean formatChanged = this.A0C.A0K(formatA01);
        this.A03 = format;
        this.A08 = false;
        if (this.A07 != null && formatChanged) {
            this.A07.ADv(formatA01);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7801C9
    public final int AFu(InterfaceC7790By interfaceC7790By, int i3, boolean z2) throws InterruptedException, IOException {
        int i4 = interfaceC7790By.read(this.A06.A01.A01, this.A06.A00(this.A01), A00(i3));
        if (i4 == -1) {
            if (z2) {
                return -1;
            }
            throw new EOFException();
        }
        A02(i4);
        return i4;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7801C9
    public final void AFv(C8145I4 c8145i4, int i3) {
        while (i3 > 0) {
            int iA00 = A00(i3);
            byte[] bArr = this.A06.A01.A01;
            int bytesAppended = this.A06.A00(this.A01);
            c8145i4.A0c(bArr, bytesAppended, iA00);
            i3 -= iA00;
            A02(iA00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7801C9
    public final void AFw(long j3, int i3, int i4, int i5, C7800C8 c7800c8) {
        if (this.A08) {
            A69(this.A03);
        }
        if (this.A09) {
            if ((i3 & 1) == 0 || !this.A0C.A0J(j3)) {
                return;
            }
            String[] strArr = A0F;
            if (strArr[3].charAt(7) == strArr[2].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0F;
            strArr2[7] = "0U0U2SqxFsdc1RAk3H";
            strArr2[0] = "sNqMg87rvgY5P5a5aa";
            this.A09 = false;
        }
        this.A0C.A0G(j3 + this.A00, i3, (this.A01 - ((long) i4)) - ((long) i5), i4, c7800c8);
    }
}
