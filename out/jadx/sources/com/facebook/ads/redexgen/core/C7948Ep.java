package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ep */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7948Ep {
    public static byte[] A03;
    public InterfaceC7789Bx A00;
    public final InterfaceC7791Bz A01;
    public final InterfaceC7789Bx[] A02;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{67, 74, 9, 5, Ascii.f52492US, 6, Ascii.f52490SO, 74, Ascii.CAN, Ascii.f52489SI, Ascii.f52493VT, Ascii.f52490SO, 74, Ascii.f52488RS, 2, Ascii.f52489SI, 74, Ascii.f52481EM, Ascii.f52488RS, Ascii.CAN, Ascii.f52489SI, Ascii.f52493VT, 7, 68, Ascii.f52482FF, 45, 44, 39, 98, 45, 36, 98, 54, 42, 39, 98, 35, 52, 35, 43, 46, 35, 32, 46, 39, 98, 39, 58, 54, 48, 35, 33, 54, 45, 48, 49, 98, 106};
    }

    public C7948Ep(InterfaceC7789Bx[] interfaceC7789BxArr, InterfaceC7791Bz interfaceC7791Bz) {
        this.A02 = interfaceC7789BxArr;
        this.A01 = interfaceC7791Bz;
    }

    public final InterfaceC7789Bx A02(InterfaceC7790By interfaceC7790By, Uri uri) throws InterruptedException, IOException {
        if (this.A00 != null) {
            return this.A00;
        }
        for (InterfaceC7789Bx interfaceC7789Bx : this.A02) {
            try {
                if (interfaceC7789Bx.AGs(interfaceC7790By)) {
                    this.A00 = interfaceC7789Bx;
                    interfaceC7790By.AFq();
                    break;
                }
                continue;
            } catch (EOFException unused) {
            } catch (Throwable th) {
                interfaceC7790By.AFq();
                throw th;
            }
            interfaceC7790By.AFq();
        }
        if (this.A00 != null) {
            this.A00.A9D(this.A01);
            return this.A00;
        }
        throw new C9089XR(A00(24, 34, 107) + AbstractC8161IK.A0S(this.A02) + A00(0, 24, 67), uri);
    }

    public final void A03() {
        if (this.A00 != null) {
            this.A00 = null;
        }
    }
}
