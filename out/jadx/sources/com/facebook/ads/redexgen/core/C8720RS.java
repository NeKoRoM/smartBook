package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.view.Surface;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.RS */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8720RS {
    public static byte[] A02;
    public final C7934Eb A00;
    public final C9068X6 A01 = new C9068X6();

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-64, -54, -66, -64, 1, -1, 19, 17, 3, -64, -66, -40, -66, -64, -74, -64, -76, -74, 6, -7, 2, -8, -7, 6, -7, 6, -35, 2, -8, -7, Ascii.f52482FF, -74, -76, -50, -76, -74, -54, 37, -9, -6, 9, Ascii.DLE, -73, 9, Ascii.f52490SO, 5, -6, -73, -75, -49, -75, -73};
    }

    public C8720RS(C9237Zs c9237Zs) {
        InterfaceC8063Gk trackSelectionFactory = new C9075XD(this.A01);
        this.A00 = AbstractC76549j.A00(new C9195ZC(c9237Zs), new C7855D1(trackSelectionFactory), new C9197ZE());
    }

    public static String A01(C76529h c76529h) {
        return A00(41, 11, 99) + c76529h.A01 + A00(14, 22, 98) + c76529h.A00 + A00(0, 14, 108) + c76529h.getCause() + A00(36, 2, 118);
    }

    public static boolean A03() {
        return true;
    }

    public final int A04() {
        return this.A00.A0J();
    }

    public final int A05() {
        return this.A00.A6Z();
    }

    public final long A06() {
        return this.A00.A71();
    }

    public final long A07() {
        return this.A00.A7E();
    }

    public final C8718RQ A08() {
        Format vf = this.A00.A0L();
        if (vf == null) {
            return null;
        }
        return new C8718RQ(vf.A0F, vf.A08);
    }

    public final void A09() {
        this.A00.AEy();
    }

    public final void A0A() {
        this.A00.AGA();
    }

    public final void A0B() {
        this.A00.A0M();
    }

    public final void A0C(float f3) {
        this.A00.A0N(f3);
    }

    public final void A0D(long j3) {
        this.A00.AG9(j3);
    }

    public final void A0E(Surface surface) {
        this.A00.A0O(surface);
    }

    public final void A0F(C9236Zr c9236Zr, Uri uri) {
        if (C8187Im.A2m(c9236Zr, A03())) {
            C8724RW cacheManager = C8724RW.A05(c9236Zr);
            C9094XW c9094xw = new C9094XW(cacheManager.A0F(c9236Zr));
            String strA08 = C8724RW.A08(c9236Zr, uri);
            if (strA08 != null) {
                c9094xw.A00(strA08);
            }
            this.A00.A0P(c9094xw.A01(uri));
            return;
        }
        InterfaceC7954Ev mediaSource = new C9094XW(new C9066X4(c9236Zr, AbstractC8161IK.A0K(c9236Zr, A00(38, 3, 100)), this.A01)).A01(uri);
        this.A00.A0P(mediaSource);
    }

    public final void A0G(InterfaceC8717RP interfaceC8717RP) {
        this.A00.A3m(new C8378Lw(this, interfaceC8717RP));
    }

    public final void A0H(InterfaceC8719RR interfaceC8719RR) {
        this.A00.A0Q(new C8383M1(this, interfaceC8719RR));
    }

    public final void A0I(boolean z2) {
        this.A00.AGZ(z2);
    }

    public final boolean A0J() {
        return this.A00.A84();
    }

    public final boolean A0K() {
        return this.A00.A0K() != null;
    }
}
