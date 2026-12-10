package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.metadata.C13781a;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9145YO implements InterfaceC7844Cq {
    public static byte[] A0C;
    public static String[] A0D = {"M6vrv0lPEulBwKqIn2oLppwSAAexYQcr", "X6z94pEoRYhvrmzLz15NCZNPiV1DGayg", "F6R2l19lbUGnqlkRAWY8nlBn3LzcSNMm", "JqMGE07PKcarQTYJfMVlvgbSgBzQwdvf", "cRwG0", "Hdv6CWBxyQva7HVZ3vsBwW", "jFaf4HwpniU", "dgl0k2wZZNfglCqQP4SbAA"};
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public final long A08;
    public final long A09;
    public final C7843Cp A0A = new C7843Cp();
    public final AbstractC7847Ct A0B;

    public static String A09(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0D[2].charAt(29) == 'C') {
                throw new RuntimeException();
            }
            A0D[6] = "9Sh3q5vdw8d";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 103);
            i6++;
        }
    }

    public static void A0A() {
        A0C = new byte[]{-10, Ascii.ETB, -56, Ascii.ETB, Ascii.f52489SI, Ascii.f52489SI, -56, Ascii.CAN, 9, Ascii.f52489SI, Ascii.f52480CR, -56, Ascii.f52493VT, 9, Ascii.SYN, -56, 10, Ascii.f52480CR, -56, Ascii.f52490SO, Ascii.ETB, Ascii.f52484GS, Ascii.SYN, Ascii.f52482FF, -42};
    }

    static {
        A0A();
    }

    public C9145YO(long j3, long j4, AbstractC7847Ct abstractC7847Ct, int i3, long j5) {
        AbstractC8120Hf.A03(j3 >= 0 && j4 > j3);
        this.A0B = abstractC7847Ct;
        this.A09 = j3;
        this.A08 = j4;
        if (i3 == j4 - j3) {
            this.A07 = j5;
            this.A00 = 3;
        } else {
            this.A00 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A00(long j3, long j4, long j5) {
        long j6 = j3 + ((((this.A08 - this.A09) * j4) / this.A07) - j5);
        if (j6 < this.A09) {
            j6 = this.A09;
        }
        if (j6 >= this.A08) {
            return this.A08 - 1;
        }
        return j6;
    }

    private final long A01(long j3, InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (this.A04 == this.A01) {
            return -(this.A05 + 2);
        }
        long jA86 = interfaceC7790By.A86();
        if (!A0D(interfaceC7790By, this.A01)) {
            if (this.A04 != jA86) {
                return this.A04;
            }
            throw new IOException(A09(0, 25, 65));
        }
        this.A0A.A03(interfaceC7790By, false);
        interfaceC7790By.AFq();
        long j4 = j3 - this.A0A.A05;
        int i3 = this.A0A.A01 + this.A0A.A00;
        if (j4 >= 0 && j4 <= 72000) {
            interfaceC7790By.AGq(i3);
            return -(this.A0A.A05 + 2);
        }
        if (j4 >= 0) {
            this.A04 = interfaceC7790By.A86() + ((long) i3);
            this.A05 = this.A0A.A05;
            if ((this.A01 - this.A04) + ((long) i3) < 100000) {
                interfaceC7790By.AGq(i3);
                long initialPosition = this.A05;
                return -(initialPosition + 2);
            }
        } else {
            this.A01 = jA86;
            String[] strArr = A0D;
            if (strArr[7].length() != strArr[5].length()) {
                throw new RuntimeException();
            }
            A0D[2] = "ATYd0uYOxaasgtMR93yDbR3KTZDZgUML";
            this.A02 = this.A0A.A05;
        }
        if (this.A01 - this.A04 < 100000) {
            this.A01 = this.A04;
            return this.A04;
        }
        long j5 = i3;
        long j6 = j4 > 0 ? 1L : 2L;
        long granuleDistance = interfaceC7790By.A86();
        return Math.min(Math.max((granuleDistance - (j5 * j6)) + (((this.A01 - this.A04) * j4) / (this.A02 - this.A05)), this.A04), this.A01 - 1);
    }

    private final long A02(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        A0C(interfaceC7790By);
        this.A0A.A02();
        while ((this.A0A.A04 & 4) != 4 && interfaceC7790By.A86() < this.A08) {
            this.A0A.A03(interfaceC7790By, false);
            interfaceC7790By.AGq(this.A0A.A01 + this.A0A.A00);
        }
        return this.A0A.A05;
    }

    private final long A03(InterfaceC7790By interfaceC7790By, long j3, long j4) throws InterruptedException, IOException {
        this.A0A.A03(interfaceC7790By, false);
        while (true) {
            long j5 = this.A0A.A05;
            String[] strArr = A0D;
            if (strArr[3].charAt(10) == strArr[1].charAt(10)) {
                throw new RuntimeException();
            }
            A0D[2] = "U3Kz5F0VQIVI1IcDcrvJUmEEvpKOlzXJ";
            if (j5 < j3) {
                interfaceC7790By.AGq(this.A0A.A01 + this.A0A.A00);
                j4 = this.A0A.A05;
                this.A0A.A03(interfaceC7790By, false);
            } else {
                interfaceC7790By.AFq();
                return j4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7844Cq
    /* JADX INFO: renamed from: A07, reason: merged with bridge method [inline-methods] */
    public final C9146YP A58() {
        C7841Cn c7841Cn = null;
        if (this.A07 != 0) {
            return new C9146YP(this);
        }
        return null;
    }

    private final void A0B() {
        this.A04 = this.A09;
        this.A01 = this.A08;
        this.A05 = 0L;
        this.A02 = this.A07;
    }

    private final void A0C(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (A0D(interfaceC7790By, this.A08)) {
        } else {
            throw new EOFException();
        }
    }

    private final boolean A0D(InterfaceC7790By interfaceC7790By, long j3) throws InterruptedException, IOException {
        long jMin = Math.min(3 + j3, this.A08);
        byte[] bArr = new byte[C13781a.f101803n];
        int i3 = bArr.length;
        while (true) {
            if (interfaceC7790By.A86() + ((long) i3) > jMin && (i3 = (int) (jMin - interfaceC7790By.A86())) < 4) {
                return false;
            }
            interfaceC7790By.AEP(bArr, 0, i3, false);
            for (int i4 = 0; i4 < i3 - 3; i4++) {
                int peekLength = bArr[i4];
                if (peekLength == 79 && bArr[i4 + 1] == 103 && bArr[i4 + 2] == 103) {
                    int peekLength2 = bArr[i4 + 3];
                    if (peekLength2 == 83) {
                        interfaceC7790By.AGq(i4);
                        return true;
                    }
                }
            }
            interfaceC7790By.AGq(i3 - 3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7844Cq
    public final long AEl(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        long jA03;
        switch (this.A00) {
            case 0:
                this.A03 = interfaceC7790By.A86();
                this.A00 = 1;
                long j3 = this.A08 - 65307;
                if (j3 > this.A03) {
                    return j3;
                }
                break;
            case 1:
                break;
            case 2:
                if (this.A06 == 0) {
                    jA03 = 0;
                } else {
                    long jA01 = A01(this.A06, interfaceC7790By);
                    if (jA01 >= 0) {
                        return jA01;
                    }
                    jA03 = A03(interfaceC7790By, this.A06, -(jA01 + 2));
                }
                this.A00 = 3;
                long currentGranule = 2 + jA03;
                return -currentGranule;
            case 3:
                return -1L;
            default:
                throw new IllegalStateException();
        }
        this.A07 = A02(interfaceC7790By);
        this.A00 = 3;
        return this.A03;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7844Cq
    public final long AGy(long j3) {
        boolean z2;
        if (this.A00 != 3) {
            int i3 = this.A00;
            if (A0D[4].length() == 16) {
                throw new RuntimeException();
            }
            A0D[4] = "RpDPvXNkHrQ5YzzwgtOUV1eKAXch";
            if (i3 == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        AbstractC8120Hf.A03(z2);
        long jA04 = 0;
        if (j3 != 0) {
            jA04 = this.A0B.A04(j3);
        }
        this.A06 = jA04;
        this.A00 = 2;
        A0B();
        return this.A06;
    }
}
