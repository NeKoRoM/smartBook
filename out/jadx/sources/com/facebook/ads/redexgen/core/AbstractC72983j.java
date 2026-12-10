package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3j */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC72983j {
    public static byte[] A00;
    public static String[] A01 = {"ZL1anCMt3BLp6QH6mLG", "eYchmtpQAx9MOQATO8FYbbZn0Imopvp", "womqJE18VUE38xqqJT9WKISB68M5cIbo", "Ts37DulPc8QB3fV2ykqejrUSGmoT8jSS", "b7DBuf20fhmi4MvO4gTJDnUAFhtFn7QS", "riPo3ZmcE", "zdrgnlBB6epFGiAXytvDtgh2fpyUYHeQ", "pMT1BFzteNKtMElnfmBSO9c56WwnbBlh"};
    public static final C72973i A02;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[7].charAt(24) != strArr[2].charAt(24)) {
                throw new RuntimeException();
            }
            A01[1] = "rrZUd7Y7OcpInh9wY";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 74);
            i6++;
        }
    }

    public static void A01() {
        A00 = new byte[]{Ascii.f52480CR, Ascii.f52482FF, -20, 3, 17, Ascii.DC2, 3, 2, -18, Ascii.DLE, 3, -15, 1, Ascii.DLE, Ascii.f52480CR, 10, 10, -56, -57, -89, -66, -52, -51, -66, -67, -84, -68, -53, -56, -59, -59, 52, 51, 19, 42, 56, 57, 42, 41, Ascii.CAN, 40, 55, 52, 49, 49, 6, 40, 40, 42, 53, 57, 42, 41, -55, -56, -83, -50, -69, -52, -50, -88, -65, -51, -50, -65, -66, -83, -67, -52, -55, -58, -58, 41, 40, Ascii.f52480CR, 46, 41, 42, 8, Ascii.f52492US, 45, 46, Ascii.f52492US, Ascii.f52488RS, Ascii.f52480CR, Ascii.f52484GS, 44, 41, 38, 38};
    }

    static {
        A01();
        if (Build.VERSION.SDK_INT >= 21) {
            A02 = new C7992FZ();
        } else if (Build.VERSION.SDK_INT >= 19) {
            A02 = new C9308b2();
        } else {
            A02 = new C72973i();
        }
    }

    public static void A02(ViewParent viewParent, View view, int i3) {
        if (0 != 0) {
            throw new NullPointerException(A00(72, 18, InterfaceC13347c3.d.b.f99519j));
        }
        if (i3 == 0) {
            A02.A03(viewParent, view);
        }
    }

    public static void A03(ViewParent viewParent, View view, int i3, int i4, int i5, int i6, int i7) {
        if (0 != 0) {
            throw new NullPointerException(A00(17, 14, 15));
        }
        if (i7 == 0) {
            A02.A04(viewParent, view, i3, i4, i5, i6);
        }
    }

    public static void A04(ViewParent viewParent, View view, int i3, int i4, int[] iArr, int i5) {
        if (0 != 0) {
            throw new NullPointerException(A00(0, 17, 84));
        }
        if (i5 == 0) {
            A02.A05(viewParent, view, i3, i4, iArr);
        }
    }

    public static void A05(ViewParent viewParent, View view, View view2, int i3, int i4) {
        if (0 != 0) {
            throw new NullPointerException(A00(31, 22, 123));
        }
        if (i4 == 0) {
            C72973i c72973i = A02;
            if (A01[1].length() != 12) {
                A01[6] = "zGz2rBeihUtTfGY2pcVtSmEx1y47z9aS";
                c72973i.A06(viewParent, view, view2, i3);
                return;
            }
            throw new RuntimeException();
        }
    }

    public static boolean A06(ViewParent viewParent, View view, float f3, float f4) {
        return A02.A07(viewParent, view, f3, f4);
    }

    public static boolean A07(ViewParent viewParent, View view, float f3, float f4, boolean z2) {
        return A02.A08(viewParent, view, f3, f4, z2);
    }

    public static boolean A08(ViewParent viewParent, View view, View view2, int i3, int i4) {
        if (0 != 0) {
            throw new NullPointerException(A00(53, 19, 16));
        }
        if (i4 == 0) {
            boolean zA09 = A02.A09(viewParent, view, view2, i3);
            if (A01[1].length() == 12) {
                throw new RuntimeException();
            }
            A01[6] = "znJUBPw3pDumoyQGyqs8HDKa96hSudPo";
            return zA09;
        }
        return false;
    }
}
