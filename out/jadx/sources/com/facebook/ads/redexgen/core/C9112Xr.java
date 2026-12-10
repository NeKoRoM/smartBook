package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xr */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9112Xr implements InterfaceC7789Bx {
    public static byte[] A05;
    public static final InterfaceC7792C0 A06;
    public int A00;
    public int A01;
    public InterfaceC7791Bz A02;
    public InterfaceC7801C9 A03;
    public C9111Xq A04;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{-97, -72, -67, -65, -70, -70, -71, -68, -66, -81, -82, 106, -71, -68, 106, -65, -72, -68, -81, -83, -71, -79, -72, -77, -60, -81, -82, 106, -63, -85, -64, 106, -78, -81, -85, -82, -81, -68, 120, -33, -13, -30, -25, -19, -83, -16, -33, -11};
    }

    static {
        A01();
        A06 = new C9113Xs();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A02 = interfaceC7791Bz;
        this.A03 = interfaceC7791Bz.AHA(0, 1);
        this.A04 = null;
        interfaceC7791Bz.A5u();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        if (this.A04 == null) {
            this.A04 = AbstractC7874DK.A00(interfaceC7790By);
            if (this.A04 != null) {
                this.A03.A69(Format.A06(null, A00(39, 9, 62), null, this.A04.A00(), 32768, this.A04.A03(), this.A04.A04(), this.A04.A02(), null, null, 0, null));
                this.A00 = this.A04.A01();
            } else {
                throw new C7670A0(A00(0, 39, 10));
            }
        }
        if (!this.A04.A07()) {
            AbstractC7874DK.A03(interfaceC7790By, this.A04);
            this.A02.AG8(this.A04);
        }
        int iAFu = this.A03.AFu(interfaceC7790By, 32768 - this.A01, true);
        if (iAFu != -1) {
            this.A01 += iAFu;
        }
        int i3 = this.A01 / this.A00;
        if (i3 > 0) {
            long jA05 = this.A04.A05(interfaceC7790By.A86() - ((long) this.A01));
            int i4 = this.A00 * i3;
            this.A01 -= i4;
            this.A03.AFw(jA05, 1, i4, this.A01, null);
        }
        return iAFu == -1 ? -1 : 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        return AbstractC7874DK.A00(interfaceC7790By) != null;
    }
}
