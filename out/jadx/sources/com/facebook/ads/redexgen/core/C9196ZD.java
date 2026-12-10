package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9196ZD implements InterfaceC8136Hv {
    public static byte[] A04;
    public static String[] A05 = {"y11dLyPunqUC2SNmL", "uVADpA68M0Cfsn3", "aBlYZw3oCoScJFQ4w", "r0ynqY3CAk0tRf6oRkSRXMHPPhoSUYte", "5IdS6oQ5FkjdCe25TD", "axyuAqOl38qaB", "nwjC1v9mDHKhrzym", "tyB4AmDpHjXl7StHIAOspd43HtyDxVTF"};
    public InterfaceC9193ZA A00;
    public InterfaceC8136Hv A01;
    public final InterfaceC76499e A02;
    public final C9045Wj A03;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{Ascii.DC4, 60, 51, 59, 48, 55, 51, 44, -25, 57, 44, 53, 43, 44, 57, 44, 57, -25, 52, 44, 43, 48, 40, -25, 42, 51, 54, 42, 50, 58, -25, 44, 53, 40, 41, 51, 44, 43, -11};
    }

    static {
        A02();
    }

    public C9196ZD(InterfaceC76499e interfaceC76499e, InterfaceC8123Hi interfaceC8123Hi) {
        this.A02 = interfaceC76499e;
        this.A03 = new C9045Wj(interfaceC8123Hi);
    }

    private void A01() {
        this.A03.A02(this.A01.A88());
        C7672A2 c7672a2A85 = this.A01.A85();
        if (!c7672a2A85.equals(this.A03.A85())) {
            this.A03.AGa(c7672a2A85);
            this.A02.AD4(c7672a2A85);
        }
    }

    private boolean A03() {
        if (this.A00 != null && !this.A00.A9Q()) {
            InterfaceC9193ZA interfaceC9193ZA = this.A00;
            if (A05[3].charAt(15) != 'o') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[6] = "9hoxEIkxVF2NPrHo";
            strArr[1] = "wbudfck4dY7yDqE";
            if (interfaceC9193ZA.A9b() || !this.A00.A8z()) {
                return true;
            }
        }
        return false;
    }

    public final long A04() {
        if (A03()) {
            A01();
            return this.A01.A88();
        }
        return this.A03.A88();
    }

    public final void A05() {
        this.A03.A00();
    }

    public final void A06() {
        this.A03.A01();
    }

    public final void A07(long j3) {
        this.A03.A02(j3);
    }

    public final void A08(InterfaceC9193ZA interfaceC9193ZA) {
        if (interfaceC9193ZA == this.A00) {
            if (A05[3].charAt(15) != 'o') {
                throw new RuntimeException();
            }
            A05[4] = "7XXmXHxAZf2MfmaOXy";
            this.A01 = null;
            this.A00 = null;
        }
    }

    public final void A09(InterfaceC9193ZA interfaceC9193ZA) throws C76529h {
        InterfaceC8136Hv interfaceC8136HvA7l = interfaceC9193ZA.A7l();
        if (interfaceC8136HvA7l != null) {
            InterfaceC8136Hv rendererMediaClock = this.A01;
            if (interfaceC8136HvA7l != rendererMediaClock) {
                InterfaceC8136Hv rendererMediaClock2 = this.A01;
                if (rendererMediaClock2 == null) {
                    this.A01 = interfaceC8136HvA7l;
                    this.A00 = interfaceC9193ZA;
                    InterfaceC8136Hv interfaceC8136Hv = this.A01;
                    InterfaceC8136Hv rendererMediaClock3 = this.A03;
                    interfaceC8136Hv.AGa(rendererMediaClock3.A85());
                    A01();
                    return;
                }
                throw C76529h.A02(new IllegalStateException(A00(0, 39, 85)));
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8136Hv
    public final C7672A2 A85() {
        if (this.A01 != null) {
            return this.A01.A85();
        }
        return this.A03.A85();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8136Hv
    public final long A88() {
        if (A03()) {
            return this.A01.A88();
        }
        return this.A03.A88();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8136Hv
    public final C7672A2 AGa(C7672A2 c7672a2) {
        if (this.A01 != null) {
            c7672a2 = this.A01.AGa(c7672a2);
        }
        this.A03.AGa(c7672a2);
        this.A02.AD4(c7672a2);
        return c7672a2;
    }
}
