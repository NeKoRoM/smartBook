package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.YK */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9141YK implements InterfaceC7789Bx {
    public static byte[] A03;
    public static String[] A04 = {"U7C58G8YSmV9vlVhCcgTL8gvWtK2nUh7", "rchD6g8gaCdJrKaT6cY", "XSKvYVg8u7cslMcARjuzdYWWNQWy1OI3", "RniILupZEOVdpheiJaCIVa", "W6VJBDMDl8t52bAYcLBFhi9ZJeZzY86g", "3lPq75HsPjCWcJf7cN2seevogiCFywP7", "CoUyLte", "KsfhoqpqLoVK0Wmt0M"};
    public static final InterfaceC7792C0 A05;
    public InterfaceC7791Bz A00;
    public AbstractC7847Ct A01;
    public boolean A02;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 38);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{Ascii.f52493VT, 44, 36, 33, 40, 41, 109, 57, 34, 109, 41, 40, 57, 40, Utf8.REPLACEMENT_BYTE, 32, 36, 35, 40, 109, 47, 36, 57, 62, 57, Utf8.REPLACEMENT_BYTE, 40, 44, 32, 109, 57, 52, 61, 40};
    }

    static {
        A02();
        A05 = new C9142YL();
    }

    public static C8145I4 A00(C8145I4 c8145i4) {
        c8145i4.A0Y(0);
        return c8145i4;
    }

    private boolean A03(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        C7843Cp c7843Cp = new C7843Cp();
        if (!c7843Cp.A03(interfaceC7790By, true) || (c7843Cp.A04 & 2) != 2) {
            return false;
        }
        int length = Math.min(c7843Cp.A00, 8);
        C8145I4 c8145i4 = new C8145I4(length);
        interfaceC7790By.AEO(c8145i4.A00, 0, length);
        if (C9143YM.A04(A00(c8145i4))) {
            this.A01 = new C9143YM();
        } else if (C9138YH.A06(A00(c8145i4))) {
            this.A01 = new C9138YH();
        } else {
            if (!C9140YJ.A04(A00(c8145i4))) {
                return false;
            }
            this.A01 = new C9140YJ();
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A00 = interfaceC7791Bz;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        if (this.A01 == null) {
            boolean zA03 = A03(interfaceC7790By);
            if (A04[3].length() == 2) {
                throw new RuntimeException();
            }
            A04[7] = "Jcv8zuJPcQsh";
            if (zA03) {
                interfaceC7790By.AFq();
            } else {
                throw new C7670A0(A01(0, 34, 107));
            }
        }
        if (!this.A02) {
            InterfaceC7801C9 interfaceC7801C9AHA = this.A00.AHA(0, 1);
            this.A00.A5u();
            this.A01.A06(this.A00, interfaceC7801C9AHA);
            this.A02 = true;
        }
        return this.A01.A02(interfaceC7790By, c7796c4);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        if (this.A01 != null) {
            AbstractC7847Ct abstractC7847Ct = this.A01;
            if (A04[6].length() == 29) {
                throw new RuntimeException();
            }
            A04[3] = "HMcRS9JjfDSABRlFypQFz8UIf";
            abstractC7847Ct.A05(j3, j4);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        try {
            return A03(interfaceC7790By);
        } catch (C7670A0 unused) {
            if (A04[6].length() == 29) {
                throw new RuntimeException();
            }
            A04[7] = "Et";
            return false;
        }
    }
}
