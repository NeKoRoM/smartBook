package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ym */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9169Ym implements InterfaceC7789Bx {
    public static byte[] A07;
    public static final InterfaceC7792C0 A08;
    public static final int A09;
    public static final byte[] A0A;
    public static final byte[] A0B;
    public static final int[] A0C;
    public static final int[] A0D;
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC7801C9 A03;
    public boolean A04;
    public boolean A05;
    public final byte[] A06 = new byte[1];

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 48);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A07 = new byte[]{-64, 6, Ascii.DC2, 1, Ascii.f52480CR, 5, -64, Ascii.DC4, Ascii.f52481EM, Ascii.DLE, 5, -64, -60, -62, -30, -18, -13, -85, -117, -119, -87, -75, -70, -107, -65, -86, 114, 121, -91, -85, -94, -102, 86, -92, -91, -86, 86, -100, -97, -92, -102, 86, 119, -125, -120, 86, -98, -101, -105, -102, -101, -88, 100, -51, -16, -16, -23, -21, -27, -16, -92, -59, -47, -42, -92, -113, -76, -68, -89, -78, -81, -86, 102, -74, -89, -86, -86, -81, -76, -83, 102, -88, -81, -70, -71, 102, -84, -75, -72, 102, -84, -72, -89, -77, -85, 102, -82, -85, -89, -86, -85, -72, 102, -127, 117, -17, -38, -109, -89, -106, -101, -95, 97, 101, -103, -94, -94, -39, -19, -36, -31, -25, -89, -39, -27, -22, -91, -17, -38};
    }

    static {
        A05();
        A08 = new C9170Yn();
        A0C = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
        A0D = new int[]{18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        A0A = AbstractC8161IK.A0i(A03(12, 6, 113));
        A0B = AbstractC8161IK.A0i(A03(18, 9, 56));
        A09 = A0D[8];
    }

    private int A00(int i3) throws C7670A0 {
        if (A07(i3)) {
            return this.A05 ? A0D[i3] : A0C[i3];
        }
        throw new C7670A0(A03(53, 12, 84) + (this.A05 ? A03(105, 2, 104) : A03(InterfaceC13347c3.d.b.f99513d, 2, 3)) + A03(0, 12, InterfaceC13347c3.d.b.f99519j) + i3);
    }

    private int A01(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        interfaceC7790By.AFq();
        interfaceC7790By.AEO(this.A06, 0, 1);
        byte b3 = this.A06[0];
        if ((b3 & 131) <= 0) {
            return A00((b3 >> 3) & 15);
        }
        throw new C7670A0(A03(65, 38, 22) + ((int) b3));
    }

    private int A02(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            try {
                this.A01 = A01(interfaceC7790By);
                this.A00 = this.A01;
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iAFu = this.A03.AFu(interfaceC7790By, this.A00, true);
        if (iAFu == -1) {
            return -1;
        }
        int bytesAppended = this.A00;
        this.A00 = bytesAppended - iAFu;
        int bytesAppended2 = this.A00;
        if (bytesAppended2 > 0) {
            return 0;
        }
        this.A03.AFw(this.A02, 1, this.A01, 0, null);
        this.A02 += 20000;
        return 0;
    }

    private void A04() {
        if (!this.A04) {
            this.A04 = true;
            this.A03.A69(Format.A06(null, this.A05 ? A03(117, 12, 72) : A03(107, 10, 2), null, -1, A09, 1, this.A05 ? 16000 : 8000, -1, null, null, 0, null));
        }
    }

    private boolean A06(int i3) {
        return !this.A05 && (i3 < 12 || i3 > 14);
    }

    private boolean A07(int i3) {
        return i3 >= 0 && i3 <= 15 && (A08(i3) || A06(i3));
    }

    private boolean A08(int i3) {
        return this.A05 && (i3 < 10 || i3 > 13);
    }

    private boolean A09(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        if (A0A(interfaceC7790By, A0A)) {
            this.A05 = false;
            interfaceC7790By.AGq(A0A.length);
            return true;
        }
        if (!A0A(interfaceC7790By, A0B)) {
            return false;
        }
        this.A05 = true;
        interfaceC7790By.AGq(A0B.length);
        return true;
    }

    private boolean A0A(InterfaceC7790By interfaceC7790By, byte[] bArr) throws InterruptedException, IOException {
        interfaceC7790By.AFq();
        byte[] bArr2 = new byte[bArr.length];
        interfaceC7790By.AEO(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        interfaceC7791Bz.AG8(new C9171Yo(C16907C.TIME_UNSET));
        this.A03 = interfaceC7791Bz.AHA(0, 1);
        interfaceC7791Bz.A5u();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        if (interfaceC7790By.A86() != 0 || A09(interfaceC7790By)) {
            A04();
            return A02(interfaceC7790By);
        }
        throw new C7670A0(A03(27, 26, 6));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        this.A02 = 0L;
        this.A01 = 0;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        return A09(interfaceC7790By);
    }
}
