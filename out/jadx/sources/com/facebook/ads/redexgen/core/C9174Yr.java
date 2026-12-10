package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yr */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9174Yr implements InterfaceC7792C0 {
    public static byte[] A06;
    public static final Constructor<? extends InterfaceC7789Bx> A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05 = 1;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{93, 106, 106, 119, 106, 56, 113, 118, 107, 108, 121, 118, 108, 113, 121, 108, 113, 118, Ascii.DEL, 56, 94, 84, 89, 91, 56, 125, 96, 108, 125, 118, 107, 113, 119, 118, 74, 113, 122, 103, 111, 122, 124, 107, 122, 123, Utf8.REPLACEMENT_BYTE, 122, 109, 109, 112, 109, Utf8.REPLACEMENT_BYTE, 124, 109, 122, 126, 107, 118, 113, 120, Utf8.REPLACEMENT_BYTE, 89, 83, 94, 92, Utf8.REPLACEMENT_BYTE, 122, 103, 107, 109, 126, 124, 107, 112, 109, 89, 85, 87, Ascii.DC4, 92, 91, 89, 95, 88, 85, 85, 81, Ascii.DC4, 91, 94, 73, Ascii.DC4, 83, 84, 78, 95, 72, 84, 91, 86, Ascii.DC4, 95, 66, 85, 74, 86, 91, 67, 95, 72, 8, Ascii.DC4, 95, 66, 78, Ascii.DC4, 92, 86, 91, 89, Ascii.DC4, 124, 86, 91, 89, Ascii.DEL, 66, 78, 72, 91, 89, 78, 85, 72};
    }

    static {
        A01();
        Constructor<? extends InterfaceC7789Bx> constructor = null;
        try {
            constructor = Class.forName(A00(74, 59, 113)).asSubclass(InterfaceC7789Bx.class).getConstructor(new Class[0]);
        } catch (ClassNotFoundException unused) {
        } catch (Exception e3) {
            throw new RuntimeException(A00(0, 34, 83), e3);
        }
        A07 = constructor;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7792C0
    public final synchronized InterfaceC7789Bx[] A4x() {
        InterfaceC7789Bx[] interfaceC7789BxArr;
        interfaceC7789BxArr = new InterfaceC7789Bx[A07 == null ? 12 : 13];
        interfaceC7789BxArr[0] = new C9159Yc(this.A01);
        interfaceC7789BxArr[1] = new C9149YS(this.A00);
        interfaceC7789BxArr[2] = new C9147YQ(this.A03);
        interfaceC7789BxArr[3] = new C9156YZ(this.A02);
        interfaceC7789BxArr[4] = new C9133YC();
        interfaceC7789BxArr[5] = new C9136YF();
        interfaceC7789BxArr[6] = new C9114Xt(this.A05, this.A04);
        interfaceC7789BxArr[7] = new C9166Yj();
        interfaceC7789BxArr[8] = new C9141YK();
        interfaceC7789BxArr[9] = new C9120Xz();
        interfaceC7789BxArr[10] = new C9112Xr();
        interfaceC7789BxArr[11] = new C9169Ym();
        if (A07 != null) {
            try {
                interfaceC7789BxArr[12] = A07.newInstance(new Object[0]);
            } catch (Exception e3) {
                throw new IllegalStateException(A00(34, 40, 84), e3);
            }
        }
        return interfaceC7789BxArr;
    }
}
