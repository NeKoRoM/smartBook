package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ca */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7828Ca {
    public static String[] A0A = {"tKMEQyvluzQ1Nn3ykuVdzNZ8vb4kdT8m", "GeKfs2sJ6nbbQhem6v82VjejoG5jBsB7", "AfmYZYeI1Y00emk9wBvDzFPL2v9SQ7vS", "qVzzKcDVUoFZFts2UpxZp90t7lN0aiYH", "rWkFrnOBw96ebPrEG0IMfbHNXRTUH8t0", "U5tUtJMHZjXCJdFBhHSSQmrZPEv5F3Ni", "CMETZJr0lHowFtN3K41q19SzNF1CjRpv", "lrsJQP2RFV9f4UsQyKTnoj893IObLugA"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C7822CU A04;
    public C7837Cj A05;
    public final InterfaceC7801C9 A06;
    public final C7839Cl A07 = new C7839Cl();
    public final C8145I4 A09 = new C8145I4(1);
    public final C8145I4 A08 = new C8145I4();

    public C7828Ca(InterfaceC7801C9 interfaceC7801C9) {
        this.A06 = interfaceC7801C9;
    }

    private C7838Ck A00() {
        int i3 = this.A07.A07.A02;
        if (this.A07.A08 != null) {
            return this.A07.A08;
        }
        return this.A05.A00(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A01() {
        if (!this.A07.A0A) {
            return;
        }
        C8145I4 c8145i4 = this.A07.A09;
        C7838Ck encryptionBox = A00();
        if (encryptionBox.A00 != 0) {
            c8145i4.A0Z(encryptionBox.A00);
        }
        if (this.A07.A0H[this.A01]) {
            int iA0I = c8145i4.A0I() * 6;
            if (A0A[6].charAt(17) == 'S') {
                throw new RuntimeException();
            }
            A0A[0] = "Dkat9NH7bKSE7Rzb8B6OLbAVLJtjjf4Q";
            c8145i4.A0Z(iA0I);
        }
    }

    public final int A03() {
        C8145I4 c8145i4;
        int vectorSize;
        if (!this.A07.A0A) {
            return 0;
        }
        C7838Ck c7838CkA00 = A00();
        if (c7838CkA00.A00 != 0) {
            c8145i4 = this.A07.A09;
            vectorSize = c7838CkA00.A00;
        } else {
            byte[] initVectorData = c7838CkA00.A04;
            this.A08.A0b(initVectorData, initVectorData.length);
            c8145i4 = this.A08;
            vectorSize = initVectorData.length;
        }
        boolean z2 = this.A07.A0H[this.A01];
        this.A09.A00[0] = (byte) ((z2 ? 128 : 0) | vectorSize);
        this.A09.A0Y(0);
        InterfaceC7801C9 interfaceC7801C9 = this.A06;
        C8145I4 initializationVectorData = this.A09;
        interfaceC7801C9.AFv(initializationVectorData, 1);
        this.A06.AFv(c8145i4, vectorSize);
        if (!z2) {
            return vectorSize + 1;
        }
        C8145I4 c8145i5 = this.A07.A09;
        int iA0I = c8145i5.A0I();
        c8145i5.A0Z(-2);
        int i3 = (iA0I * 6) + 2;
        this.A06.AFv(c8145i5, i3);
        return vectorSize + 1 + i3;
    }

    public final void A04() {
        this.A07.A01();
        this.A01 = 0;
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
    }

    public final void A05(long j3) {
        long jA01 = AbstractC76469b.A01(j3);
        for (int i3 = this.A01; i3 < this.A07.A00 && this.A07.A00(i3) < jA01; i3++) {
            if (this.A07.A0I[i3]) {
                this.A03 = i3;
            }
        }
    }

    public final void A06(DrmInitData drmInitData) {
        C7838Ck encryptionBox = this.A05.A00(this.A07.A07.A02);
        String str = encryptionBox != null ? encryptionBox.A02 : null;
        InterfaceC7801C9 interfaceC7801C9 = this.A06;
        Format format = this.A05.A07;
        String[] strArr = A0A;
        String schemeType = strArr[5];
        if (schemeType.charAt(25) == strArr[2].charAt(25)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0A;
        strArr2[1] = "9VKvmNGI1pKEwb6BSF19djXm8kYtnzgK";
        strArr2[7] = "KanRAdK5lExnEnkfSh4wHj8L33fZCYqk";
        interfaceC7801C9.A69(format.A0I(drmInitData.A02(str)));
    }

    public final void A07(C7837Cj c7837Cj, C7822CU c7822cu) {
        this.A05 = (C7837Cj) AbstractC8120Hf.A01(c7837Cj);
        this.A04 = (C7822CU) AbstractC8120Hf.A01(c7822cu);
        this.A06.A69(c7837Cj.A07);
        A04();
    }

    public final boolean A08() {
        this.A01++;
        this.A00++;
        if (this.A00 != this.A07.A0E[this.A02]) {
            return true;
        }
        this.A02++;
        this.A00 = 0;
        return false;
    }
}
