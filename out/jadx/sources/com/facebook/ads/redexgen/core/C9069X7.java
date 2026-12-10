package com.facebook.ads.redexgen.core;

import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.X7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9069X7 implements InterfaceC8070Gr {
    public static byte[] A08;
    public static String[] A09 = {"uCIHf2uPFSpN7s394GB", "bw9U9dL", "AAvtM4z7IZvGS3xiAGY", "RwMjBWFP3sqBY", "V8vFz2NVX1z2e3auyeYyWjFvf7xuik3z", "MjYG2pSQFtH7G", "DfS2nPoTWNflTHew7ejwtivrUd6Et1b1", "Z7pxnQFdOkAG9OVyKKW5ogdy9zcWk7rj"};
    public int A00;
    public int A01;
    public int A02;
    public C8069Gq[] A03;
    public final int A04;
    public final boolean A05;
    public final byte[] A06;
    public final C8069Gq[] A07;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A09[5].length() != 13) {
                throw new RuntimeException();
            }
            String[] strArr = A09;
            strArr[0] = "UrFOZG2CNzDWALsIN7J";
            strArr[2] = "hMYy47mgqrPq4T1YTM5";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 42);
            i6++;
        }
    }

    public static void A01() {
        A08 = new byte[]{-60, -72, -61, -36, -45, -26, -34, -45, -47, -30, -45, -46, -114, -49, -38, -38, -35, -47, -49, -30, -41, -35, -36, -88, -114};
    }

    static {
        A01();
    }

    public C9069X7(boolean z2, int i3) {
        this(z2, i3, 0);
    }

    public C9069X7(boolean z2, int i3, int i4) {
        AbstractC8120Hf.A03(i3 > 0);
        AbstractC8120Hf.A03(i4 >= 0);
        this.A05 = z2;
        this.A04 = i3;
        this.A01 = i4;
        this.A03 = new C8069Gq[i4 + 100];
        if (i4 > 0) {
            this.A06 = new byte[i4 * i3];
            for (int i5 = 0; i5 < i4; i5++) {
                this.A03[i5] = new C8069Gq(this.A06, i5 * i3);
            }
        } else {
            this.A06 = null;
        }
        this.A07 = new C8069Gq[1];
    }

    public final synchronized int A02() {
        return this.A00 * this.A04;
    }

    public final synchronized void A03() {
        if (this.A05) {
            A04(0);
        }
    }

    public final synchronized void A04(int i3) {
        boolean targetBufferSizeReduced = i3 < this.A02;
        this.A02 = i3;
        if (targetBufferSizeReduced) {
            AHB();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8070Gr
    public final synchronized C8069Gq A3t() {
        C8069Gq c8069Gq;
        this.A00++;
        if (this.A01 > 0) {
            C8069Gq[] c8069GqArr = this.A03;
            int i3 = this.A01 - 1;
            this.A01 = i3;
            c8069Gq = c8069GqArr[i3];
            this.A03[this.A01] = null;
        } else {
            c8069Gq = new C8069Gq(new byte[this.A04], 0);
        }
        return c8069Gq;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8070Gr
    public final int A7b() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8070Gr
    public final synchronized void AEz(C8069Gq c8069Gq) {
        this.A07[0] = c8069Gq;
        AF0(this.A07);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8070Gr
    public final synchronized void AF0(C8069Gq[] c8069GqArr) {
        if (this.A01 + c8069GqArr.length >= this.A03.length) {
            this.A03 = (C8069Gq[]) Arrays.copyOf(this.A03, Math.max(this.A03.length * 2, this.A01 + c8069GqArr.length));
        }
        for (C8069Gq c8069Gq : c8069GqArr) {
            if (c8069Gq.A01 == this.A06 || c8069Gq.A01.length == this.A04) {
                C8069Gq[] c8069GqArr2 = this.A03;
                int i3 = this.A01;
                this.A01 = i3 + 1;
                c8069GqArr2[i3] = c8069Gq;
            } else {
                throw new IllegalArgumentException(A00(2, 23, 68) + System.identityHashCode(c8069Gq.A01) + A00(0, 2, InterfaceC13347c3.d.b.f99517h) + System.identityHashCode(this.A06) + A00(0, 2, InterfaceC13347c3.d.b.f99517h) + c8069Gq.A01.length + A00(0, 2, InterfaceC13347c3.d.b.f99517h) + this.A04);
            }
        }
        this.A00 -= c8069GqArr.length;
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8070Gr
    public final synchronized void AHB() {
        int iA04 = AbstractC8161IK.A04(this.A02, this.A04);
        int targetAllocationCount = this.A00;
        int iMax = Math.max(0, iA04 - targetAllocationCount);
        int targetAllocationCount2 = this.A01;
        if (iMax >= targetAllocationCount2) {
            return;
        }
        if (this.A06 != null) {
            int lowIndex = 0;
            int targetAllocationCount3 = this.A01;
            int highIndex = targetAllocationCount3 - 1;
            while (lowIndex <= highIndex) {
                C8069Gq highAllocation = this.A03[lowIndex];
                if (highAllocation.A01 == this.A06) {
                    lowIndex++;
                } else {
                    C8069Gq lowAllocation = this.A03[highIndex];
                    if (lowAllocation.A01 != this.A06) {
                        highIndex--;
                    } else {
                        this.A03[lowIndex] = lowAllocation;
                        int targetAllocationCount4 = highIndex - 1;
                        this.A03[highIndex] = highAllocation;
                        highIndex = targetAllocationCount4;
                        lowIndex++;
                    }
                }
            }
            iMax = Math.max(iMax, lowIndex);
            int targetAllocationCount5 = this.A01;
            if (iMax >= targetAllocationCount5) {
                return;
            }
        }
        C8069Gq[] c8069GqArr = this.A03;
        int targetAvailableCount = this.A01;
        Arrays.fill(c8069GqArr, iMax, targetAvailableCount, (Object) null);
        this.A01 = iMax;
    }
}
