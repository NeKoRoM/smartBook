package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ee */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7937Ee implements InterfaceC9193ZA, InterfaceC7685AF {
    public static byte[] A09;
    public static String[] A0A = {"TGIDFoCBYxIF6ABX8Bb3YhgSCE6qJKJw", "k8x7EORVgyJpniE3v7l1sl2ahbf", "4b9Q5nu1tg7UbAwdel0cO", "y7Iepw7clTjfA3BSQvCr3z0BBal2gVJQ", "BkJkflNpLqMAXbClsZu1Tgk", "7g28kXVMy8F22eANNiIr0umbfD8", "uCFoYTNMIzRreI1EZJcJh", ""};
    public int A00;
    public int A01;
    public long A02;
    public C7686AG A03;
    public InterfaceC7975FG A04;
    public boolean A05 = true;
    public boolean A06;
    public Format[] A07;
    public final int A08;

    public static String A0w(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0A;
            if (strArr[6].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0A[4] = "PtCLOxMd8VvSKNflPtLSreF";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 74);
            i6++;
        }
    }

    public static void A0x() {
        A09 = new byte[]{125, Ascii.DEL, 112, 95, 125, 111, 107, 119, 108, 123, 77, 123, 109, 109, 119, 113, 112};
    }

    public abstract void A15();

    public abstract void A16(long j3, boolean z2) throws C76529h;

    static {
        A0x();
    }

    public AbstractC7937Ee(int i3) {
        this.A08 = i3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bh != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<?> */
    public static boolean A0y(InterfaceC7773Bh<?> interfaceC7773Bh, DrmInitData drmInitData) {
        if (drmInitData == null) {
            return true;
        }
        if (interfaceC7773Bh != null) {
            throw new NullPointerException(A0w(0, 17, 84));
        }
        if (A0A[4].length() != 23) {
            throw new RuntimeException();
        }
        A0A[7] = "AgFTFeTwA";
        return false;
    }

    public final int A0z() {
        return this.A00;
    }

    public final int A10(long j3) {
        return this.A04.AGp(j3 - this.A02);
    }

    public final int A11(C76649u c76649u, C9179Yw c9179Yw, boolean z2) {
        int iAEn = this.A04.AEn(c76649u, c9179Yw, z2);
        if (iAEn == -4) {
            if (c9179Yw.A04()) {
                this.A05 = true;
                return this.A06 ? -4 : -3;
            }
            long j3 = c9179Yw.A00 + this.A02;
            String[] strArr = A0A;
            String str = strArr[5];
            String str2 = strArr[1];
            int length = str.length();
            int result = str2.length();
            if (length == result) {
                String[] strArr2 = A0A;
                strArr2[5] = "CzSSMfFdvLk6vI6nJvpBH5LM7Bz";
                strArr2[1] = "xvblbbOmPCw57hjiz1VSTisu9P6";
                c9179Yw.A00 = j3;
                return iAEn;
            }
            throw new RuntimeException();
        }
        if (iAEn == -5) {
            Format format = c76649u.A00;
            if (format.A0G != Long.MAX_VALUE) {
                long j4 = format.A0G + this.A02;
                String[] strArr3 = A0A;
                String str3 = strArr3[6];
                String str4 = strArr3[2];
                int length2 = str3.length();
                int result2 = str4.length();
                if (length2 == result2) {
                    A0A[4] = "tyRJUCaEOPSIcdTfNMFBVXS";
                    c76649u.A00 = format.A0H(j4);
                }
                throw new RuntimeException();
            }
        }
        return iAEn;
    }

    public final C7686AG A12() {
        return this.A03;
    }

    public void A13() throws C76529h {
    }

    public void A14() throws C76529h {
    }

    public void A17(boolean z2) throws C76529h {
    }

    public void A18(Format[] formatArr, long j3) throws C76529h {
    }

    public final boolean A19() {
        return this.A05 ? this.A06 : this.A04.A9b();
    }

    public final Format[] A1A() {
        return this.A07;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void A5U() {
        AbstractC8120Hf.A04(this.A01 == 1);
        this.A01 = 0;
        this.A04 = null;
        this.A07 = null;
        this.A06 = false;
        A15();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void A5r(C7686AG c7686ag, Format[] formatArr, InterfaceC7975FG interfaceC7975FG, long j3, boolean z2, long j4) throws C76529h {
        AbstractC8120Hf.A04(this.A01 == 0);
        this.A03 = c7686ag;
        this.A01 = 1;
        A17(z2);
        AFh(formatArr, interfaceC7975FG, j4);
        A16(j3, z2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final InterfaceC7685AF A6g() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public InterfaceC8136Hv A7l() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final int A8P() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final InterfaceC7975FG A8S() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA, com.facebook.ads.redexgen.core.InterfaceC7685AF
    public final int A8a() {
        return this.A08;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7682AC
    public void A8t(int i3, Object obj) throws C76529h {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final boolean A8z() {
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final boolean A9N() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void AAp() throws IOException {
        this.A04.AAm();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void AFh(Format[] formatArr, InterfaceC7975FG interfaceC7975FG, long j3) throws C76529h {
        AbstractC8120Hf.A04(!this.A06);
        this.A04 = interfaceC7975FG;
        this.A05 = false;
        this.A07 = formatArr;
        this.A02 = j3;
        A18(formatArr, j3);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void AFr(long j3) throws C76529h {
        this.A06 = false;
        this.A05 = false;
        A16(j3, false);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void AGO() {
        this.A06 = true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void AGS(int i3) {
        this.A00 = i3;
    }

    public int AH8() throws C76529h {
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void start() throws C76529h {
        AbstractC8120Hf.A04(this.A01 == 1);
        this.A01 = 2;
        A13();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final void stop() throws C76529h {
        AbstractC8120Hf.A04(this.A01 == 2);
        String[] strArr = A0A;
        if (strArr[6].length() != strArr[2].length()) {
            throw new RuntimeException();
        }
        A0A[4] = "rU4Km09Vru4RjUp4PpcuDly";
        this.A01 = 1;
        A14();
    }
}
