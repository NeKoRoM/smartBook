package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7929EQ {
    public static byte[] A05;
    public final InterfaceC8075Gw A00;
    public final InterfaceC8077Gy A01;
    public final InterfaceC8077Gy A02;
    public final InterfaceC8104HP A03;
    public final C8149I8 A04;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Ascii.DLE, Ascii.f52492US, Ascii.DC2, Ascii.f52490SO, 33, Ascii.DC2, -15, Ascii.f52490SO, 33, Ascii.f52490SO, 0, Ascii.SYN, Ascii.ESC, Ascii.CAN};
    }

    public C7929EQ(InterfaceC8104HP interfaceC8104HP, InterfaceC8077Gy interfaceC8077Gy) {
        this(interfaceC8104HP, interfaceC8077Gy, null, null, null);
    }

    public C7929EQ(InterfaceC8104HP interfaceC8104HP, InterfaceC8077Gy interfaceC8077Gy, InterfaceC8077Gy interfaceC8077Gy2, InterfaceC8075Gw interfaceC8075Gw, C8149I8 c8149i8) {
        AbstractC8120Hf.A01(interfaceC8077Gy);
        this.A03 = interfaceC8104HP;
        this.A02 = interfaceC8077Gy;
        this.A01 = interfaceC8077Gy2;
        this.A00 = interfaceC8075Gw;
        this.A04 = c8149i8;
    }

    public final InterfaceC8104HP A02() {
        return this.A03;
    }

    public final C9051Wp A03(boolean z2) {
        InterfaceC8078Gz c9063x1;
        if (this.A01 != null) {
            c9063x1 = this.A01.A4t();
        } else {
            c9063x1 = new C9063X1();
        }
        if (z2) {
            return new C9051Wp(this.A03, C9064X2.A02, c9063x1, null, 1, null);
        }
        if (0 != 0) {
            throw new NullPointerException(A00(0, 14, 113));
        }
        C9052Wq c9052Wq = new C9052Wq(this.A03, 2097152L);
        InterfaceC8078Gz interfaceC8078GzA4t = this.A02.A4t();
        if (this.A04 != null) {
            interfaceC8078GzA4t = new C9056Wu(interfaceC8078GzA4t, this.A04, -1000);
        }
        InterfaceC8078Gz upstream = c9063x1;
        return new C9051Wp(this.A03, interfaceC8078GzA4t, upstream, c9052Wq, 1, null);
    }

    public final C8149I8 A04() {
        return this.A04 != null ? this.A04 : new C8149I8();
    }
}
