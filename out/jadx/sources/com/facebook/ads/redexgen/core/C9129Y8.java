package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Y8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9129Y8 implements InterfaceC7857D3 {
    public static byte[] A06;
    public static String[] A07 = {"zUGrZ70EHgg4g8jXzpavLDW1HDXUjcvk", "XSRjUF9sTEDdiXUxwO45u1DbSW314W2J", "nLsxxxsHKOcuDjVroXgLpQGJx0KxE44c", "bndBw", "3JgXmgjTjEsbQfCoCUHiRi58jKtnVEg9", "AlsRl", "ykJWFh5Q95Nl6YL21erwEseKjv08tJJZ", "ViwjESz0dBuyLmVYZ7snsHdQwrDUg30e"};
    public int A00;
    public int A01;
    public long A02;
    public boolean A03;
    public final List<C7868DE> A04;
    public final InterfaceC7801C9[] A05;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 18);
            if (A07[7].charAt(14) != 'V') {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[5] = "dfNOx";
            strArr[3] = "k4245";
            bArrCopyOfRange[i6] = b3;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{105, 120, 120, 100, 97, 107, 105, 124, 97, 103, 102, 39, 108, 126, 106, 123, 125, 106, 123};
    }

    static {
        A01();
    }

    public C9129Y8(List<C7868DE> list) {
        this.A04 = list;
        this.A05 = new InterfaceC7801C9[list.size()];
    }

    private boolean A02(C8145I4 c8145i4, int i3) {
        if (c8145i4.A04() == 0) {
            return false;
        }
        int iA0E = c8145i4.A0E();
        if (A07[2].charAt(4) == 'H') {
            throw new RuntimeException();
        }
        String[] strArr = A07;
        strArr[5] = "AT2i3";
        strArr[3] = "4HMu9";
        if (iA0E != i3) {
            this.A03 = false;
        }
        int i4 = this.A00 - 1;
        if (A07[1].charAt(2) != 'R') {
            throw new RuntimeException();
        }
        String[] strArr2 = A07;
        strArr2[5] = "zNNuT";
        strArr2[3] = "DYhQD";
        this.A00 = i4;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A4n(C8145I4 c8145i4) {
        if (this.A03) {
            if (this.A00 == 2 && !A02(c8145i4, 32)) {
                return;
            }
            if (this.A00 == 1 && !A02(c8145i4, 0)) {
                return;
            }
            int iA06 = c8145i4.A06();
            int iA04 = c8145i4.A04();
            for (InterfaceC7801C9 interfaceC7801C9 : this.A05) {
                c8145i4.A0Y(iA06);
                interfaceC7801C9.AFv(c8145i4, iA04);
            }
            int dataPosition = this.A01;
            this.A01 = dataPosition + iA04;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void A5B(InterfaceC7791Bz interfaceC7791Bz, C7871DH c7871dh) {
        for (int i3 = 0; i3 < i; i3++) {
            C7868DE c7868de = this.A04.get(i3);
            c7871dh.A05();
            InterfaceC7801C9 output = interfaceC7791Bz.AHA(c7871dh.A03(), 3);
            output.A69(Format.A0A(c7871dh.A04(), A00(0, 19, 26), null, -1, 0, Collections.singletonList(c7868de.A02), c7868de.A01, null));
            this.A05[i3] = output;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEL() {
        if (this.A03) {
            for (InterfaceC7801C9 interfaceC7801C9 : this.A05) {
                String[] strArr = A07;
                if (strArr[5].length() != strArr[3].length()) {
                    throw new RuntimeException();
                }
                A07[1] = "w2RvpoOeyIRfzKBrI6Jaemc95yLcCgR9";
                interfaceC7801C9.AFw(this.A02, 1, this.A01, 0, null);
            }
            this.A03 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AEM(long j3, boolean z2) {
        if (!z2) {
            return;
        }
        this.A03 = true;
        this.A02 = j3;
        this.A01 = 0;
        this.A00 = 2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7857D3
    public final void AG6() {
        this.A03 = false;
    }
}
