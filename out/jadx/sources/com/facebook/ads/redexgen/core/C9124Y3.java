package com.facebook.ads.redexgen.core;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Y3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9124Y3 implements InterfaceC7857D3 {
    public static byte[] A0K;
    public static String[] A0L = {"RqyisEW22tOH5WIwpLcKL6eizzPfHptP", "aWbVucXqEzF", "iKxD8M8y5MAaz8b2SAMSWT159g8OHUH3", "TuH5CDb2qjsE", "s34nIKvdrq7ET7tKswDGusZjyAaLjuPm", "K7N8ZxdsX0GfOkkhmxhFBcRrwBWcLVUE", "iYQWeW8FTV17FBUAK78FPjV3djOG5RRO", "5krJNILA4E2Buk7AxVT98maipICXfTro"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public long A09;
    public long A0A;
    public long A0B;
    public Format A0C;
    public InterfaceC7801C9 A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;
    public final String A0J;
    public final C8145I4 A0I = new C8145I4(1024);
    public final C8144I3 A0H = new C8144I3(this.A0I.A00);

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0K, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0K = new byte[]{-49, -29, -46, -41, -35, -99, -37, -34, -94, -49, -101, -38, -49, -30, -37};
    }

    static {
        A04();
    }

    public C9124Y3(String str) {
        this.A0J = str;
    }

    private int A00(C8144I3 c8144i3) throws C7670A0 {
        int iA01 = c8144i3.A01();
        Pair<Integer, Integer> config = AbstractC8124Hj.A02(c8144i3, true);
        int bitsLeft = ((Integer) config.first).intValue();
        this.A05 = bitsLeft;
        int bitsLeft2 = ((Integer) config.second).intValue();
        this.A02 = bitsLeft2;
        int bitsLeft3 = c8144i3.A01();
        return iA01 - bitsLeft3;
    }

    private int A01(C8144I3 c8144i3) throws C7670A0 {
        int tmp;
        int i3 = 0;
        int muxSlotLengthBytes = this.A03;
        if (muxSlotLengthBytes == 0) {
            do {
                tmp = c8144i3.A04(8);
                i3 += tmp;
            } while (tmp == 255);
            return i3;
        }
        throw new C7670A0();
    }

    public static long A02(C8144I3 c8144i3) {
        int bytesForValue = c8144i3.A04(2);
        return c8144i3.A04((bytesForValue + 1) * 8);
    }

    private void A05(int i3) {
        this.A0I.A0W(i3);
        this.A0H.A0B(this.A0I.A00);
    }

    private void A06(C8144I3 c8144i3) throws C7670A0 {
        boolean useSameStreamMux = c8144i3.A0F();
        if (!useSameStreamMux) {
            this.A0G = true;
            A08(c8144i3);
        } else {
            boolean useSameStreamMux2 = this.A0G;
            if (!useSameStreamMux2) {
                return;
            }
        }
        if (this.A00 == 0) {
            int i3 = this.A04;
            String[] strArr = A0L;
            if (strArr[0].charAt(28) != strArr[2].charAt(28)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0L;
            strArr2[7] = "5agqEDFlcrjfgZa47a0m768slUOnSwnc";
            strArr2[4] = "HPz04SumpQj2HPS1bXRSXZkhjq4PVell";
            if (i3 == 0) {
                A09(c8144i3, A01(c8144i3));
                boolean useSameStreamMux3 = this.A0F;
                if (useSameStreamMux3) {
                    c8144i3.A08((int) this.A09);
                    return;
                }
                return;
            }
            throw new C7670A0();
        }
        throw new C7670A0();
    }

    private void A07(C8144I3 c8144i3) {
        this.A03 = c8144i3.A04(3);
        switch (this.A03) {
            case 0:
                c8144i3.A08(8);
                return;
            case 1:
                String[] strArr = A0L;
                if (strArr[0].charAt(28) != strArr[2].charAt(28)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0L;
                strArr2[7] = "9sfVtz2FpDydaHWrlogrDKKIrHPvjr2l";
                strArr2[4] = "X5kEpJqi8JZRJu1shaH14KWcrCapjbop";
                c8144i3.A08(9);
                return;
            case 2:
            default:
                return;
            case 3:
            case 4:
            case 5:
                c8144i3.A08(6);
                return;
            case 6:
            case 7:
                c8144i3.A08(1);
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x010b  */
    private void A08(C8144I3 c8144i3) throws C7670A0 {
        boolean zA0F;
        Format formatA07;
        int iA04 = c8144i3.A04(1);
        this.A00 = iA04 == 1 ? c8144i3.A04(1) : 0;
        if (this.A00 == 0) {
            if (iA04 == 1) {
                A02(c8144i3);
            }
            boolean zA0F2 = c8144i3.A0F();
            String[] strArr = A0L;
            if (strArr[3].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0L;
            strArr2[5] = "YM9tMTEAABKLgCh00OZxAOOXLNMUsZbW";
            strArr2[6] = "rVxwbgtiZyL8ee8TQ5F6E3K07P5G4M5u";
            if (zA0F2) {
                this.A04 = c8144i3.A04(6);
                int iA05 = c8144i3.A04(4);
                int iA06 = c8144i3.A04(3);
                if (iA05 == 0 && iA06 == 0) {
                    String[] strArr3 = A0L;
                    if (strArr3[0].charAt(28) != strArr3[2].charAt(28)) {
                        String[] strArr4 = A0L;
                        strArr4[0] = "9pOSu5Z9F6ZPH8juPAYW8YgmjA02H8Ho";
                        strArr4[2] = "9sgz8F0VXKS0fqcGD1XDXpqO5HcLHP29";
                        if (iA04 == 0) {
                            int iA03 = c8144i3.A03();
                            int iA00 = A00(c8144i3);
                            c8144i3.A07(iA03);
                            byte[] bArr = new byte[(iA00 + 7) / 8];
                            c8144i3.A0D(bArr, 0, iA00);
                            formatA07 = Format.A07(this.A0E, A03(0, 15, 87), null, -1, -1, this.A02, this.A05, Collections.singletonList(bArr), null, 0, this.A0J);
                            if (!formatA07.equals(this.A0C)) {
                                this.A0C = formatA07;
                                this.A0A = 1024000000 / ((long) formatA07.A0C);
                                this.A0D.A69(formatA07);
                            }
                        } else {
                            c8144i3.A08(((int) A02(c8144i3)) - A00(c8144i3));
                        }
                    } else {
                        String[] strArr5 = A0L;
                        strArr5[3] = "TcDnSfmQhmz9";
                        strArr5[1] = "EmneVC4uyez";
                        if (iA04 == 0) {
                            int iA07 = c8144i3.A03();
                            int iA01 = A00(c8144i3);
                            c8144i3.A07(iA07);
                            byte[] bArr2 = new byte[(iA01 + 7) / 8];
                            c8144i3.A0D(bArr2, 0, iA01);
                            formatA07 = Format.A07(this.A0E, A03(0, 15, 87), null, -1, -1, this.A02, this.A05, Collections.singletonList(bArr2), null, 0, this.A0J);
                            if (!formatA07.equals(this.A0C)) {
                                this.A0C = formatA07;
                                this.A0A = 1024000000 / ((long) formatA07.A0C);
                                this.A0D.A69(formatA07);
                            }
                        } else {
                            c8144i3.A08(((int) A02(c8144i3)) - A00(c8144i3));
                        }
                    }
                    A07(c8144i3);
                    this.A0F = c8144i3.A0F();
                    this.A09 = 0L;
                    if (this.A0F) {
                        if (iA04 == 1) {
                            this.A09 = A02(c8144i3);
                        } else {
                            do {
                                zA0F = c8144i3.A0F();
                                this.A09 = (this.A09 << 8) + ((long) c8144i3.A04(8));
                            } while (zA0F);
                        }
                    }
                    if (c8144i3.A0F()) {
                        c8144i3.A08(8);
                        return;
                    }
                    return;
                }
                throw new C7670A0();
            }
            throw new C7670A0();
        }
        throw new C7670A0();
    }

    private void A09(C8144I3 c8144i3, int i3) {
        int iA03 = c8144i3.A03();
        int bitPosition = iA03 & 7;
        if (bitPosition == 0) {
            int bitPosition2 = iA03 >> 3;
            this.A0I.A0Y(bitPosition2);
        } else {
            int bitPosition3 = i3 * 8;
            c8144i3.A0D(this.A0I.A00, 0, bitPosition3);
            this.A0I.A0Y(0);
        }
        this.A0D.AFv(this.A0I, i3);
        this.A0D.AFw(this.A0B, 1, i3, 0, null);
        this.A0B += this.A0A;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A4n(C8145I4 c8145i4) throws C7670A0 {
        while (c8145i4.A04() > 0) {
            switch (this.A08) {
                case 0:
                    int secondByte = c8145i4.A0E();
                    if (secondByte == 86) {
                        this.A08 = 1;
                    }
                    break;
                case 1:
                    int iA0E = c8145i4.A0E();
                    String[] strArr = A0L;
                    if (strArr[7].charAt(1) != strArr[4].charAt(1)) {
                        String[] strArr2 = A0L;
                        strArr2[0] = "J0S9aENUsBhGT6TWdEBcSEOx1TOmHbNB";
                        strArr2[2] = "4xwluMQF6ZjkgEcs6bHTORxMqrw3HBm1";
                        if ((iA0E & 224) == 224) {
                            this.A07 = iA0E;
                            this.A08 = 2;
                        } else if (iA0E != 86) {
                            this.A08 = 0;
                        }
                    } else {
                        throw new RuntimeException();
                    }
                    break;
                case 2:
                    int bytesToRead = this.A07;
                    this.A06 = ((bytesToRead & (-225)) << 8) | c8145i4.A0E();
                    if (this.A06 > this.A0I.A00.length) {
                        A05(this.A06);
                    }
                    this.A01 = 0;
                    this.A08 = 3;
                    break;
                case 3:
                    int iMin = Math.min(c8145i4.A04(), this.A06 - this.A01);
                    byte[] bArr = this.A0H.A00;
                    int bytesToRead2 = this.A01;
                    c8145i4.A0c(bArr, bytesToRead2, iMin);
                    int bytesToRead3 = this.A01;
                    this.A01 = bytesToRead3 + iMin;
                    int i3 = this.A01;
                    int bytesToRead4 = this.A06;
                    if (i3 == bytesToRead4) {
                        this.A0H.A07(0);
                        A06(this.A0H);
                        this.A08 = 0;
                    }
                    break;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A5B(InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        c7871dh.A05();
        this.A0D = interfaceC7791Bz.AHA(c7871dh.A03(), 1);
        this.A0E = c7871dh.A04();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEL() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEM(long j3, boolean z2) {
        this.A0B = j3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AG6() {
        this.A08 = 0;
        this.A0G = false;
    }
}
