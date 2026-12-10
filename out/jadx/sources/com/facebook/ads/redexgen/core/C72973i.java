package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewParent;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3i */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C72973i {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 114);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{81, 80, 48, 71, 85, 86, 71, 70, 40, 78, 75, 80, 73, Ascii.f52492US, Ascii.f52488RS, -2, Ascii.NAK, 35, 36, Ascii.NAK, Ascii.DC4, 0, 34, Ascii.NAK, -10, Ascii.f52483FS, Ascii.f52481EM, Ascii.f52488RS, Ascii.ETB, 2, 1, -31, -8, 6, 7, -8, -9, -29, 5, -8, -26, -10, 5, 2, -1, -1, Ascii.DLE, Ascii.f52489SI, -17, 6, Ascii.DC4, Ascii.NAK, 6, 5, -12, 4, 19, Ascii.DLE, Ascii.f52480CR, Ascii.f52480CR, 36, 35, 3, Ascii.SUB, 40, 41, Ascii.SUB, Ascii.f52481EM, 8, Ascii.CAN, 39, 36, 33, 33, -10, Ascii.CAN, Ascii.CAN, Ascii.SUB, 37, 41, Ascii.SUB, Ascii.f52481EM, Ascii.f52488RS, Ascii.f52484GS, 2, 35, Ascii.DLE, 33, 35, -3, Ascii.DC4, 34, 35, Ascii.DC4, 19, 2, Ascii.DC2, 33, Ascii.f52488RS, Ascii.ESC, Ascii.ESC, 9, 8, -19, Ascii.f52490SO, 9, 10, -24, -1, Ascii.f52480CR, Ascii.f52490SO, -1, -2, -19, -3, Ascii.f52482FF, 9, 6, 6};
    }

    public void A03(ViewParent viewParent, View view) {
        if (0 != 0) {
            throw new NullPointerException(A00(101, 18, 40));
        }
    }

    public void A04(ViewParent viewParent, View view, int i3, int i4, int i5, int i6) {
        if (0 != 0) {
            throw new NullPointerException(A00(46, 14, 47));
        }
    }

    public void A05(ViewParent viewParent, View view, int i3, int i4, int[] iArr) {
        if (0 != 0) {
            throw new NullPointerException(A00(29, 17, 33));
        }
    }

    public void A06(ViewParent viewParent, View view, View view2, int i3) {
        if (0 != 0) {
            throw new NullPointerException(A00(60, 22, 67));
        }
    }

    public boolean A07(ViewParent viewParent, View view, float f3, float f4) {
        if (0 != 0) {
            throw new NullPointerException(A00(13, 16, 62));
        }
        return false;
    }

    public boolean A08(ViewParent viewParent, View view, float f3, float f4, boolean z2) {
        if (0 != 0) {
            throw new NullPointerException(A00(0, 13, InterfaceC13347c3.d.b.f99519j));
        }
        return false;
    }

    public boolean A09(ViewParent viewParent, View view, View view2, int i3) {
        if (0 != 0) {
            throw new NullPointerException(A00(82, 19, 61));
        }
        return false;
    }
}
