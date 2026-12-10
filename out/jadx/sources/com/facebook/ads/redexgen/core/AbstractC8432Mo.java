package com.facebook.ads.redexgen.core;

import android.util.Log;
import android.view.View;
import com.json.InterfaceC13347c3;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8432Mo {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{-112, -116, -117, -65, -82, -77, -81, -72, -83, -81, -104, -81, -66, -63, -71, -68, -75, -123, -96, -88, -85, 95, -77, -82, 95, -79, -92, -83, -93, -92, -79, 95, -115, -96, -77, -88, -75, -92, 95, -77, -92, -84, -81, -85, -96, -77, -92, 109, 95, -124, -84, -81, -77, -72, 95, -128, -83, -93, -79, -82, -88, -93, 95, -107, -88, -92, -74, 95, -74, -88, -85, -85, 95, -95, -92, 95, -79, -92, -77, -76, -79, -83, -92, -93, 109, -1, -14, 5, -6, 7, -10, -16, 5, -10, -2, 1, -3, -14, 5, -10};
    }

    public static View A00(C9237Zs c9237Zs, Throwable th) {
        A03(c9237Zs, th);
        return new View(c9237Zs);
    }

    public static void A03(C9237Zs c9237Zs, Throwable th) {
        c9237Zs.A07().AA0(A01(85, 15, InterfaceC13347c3.d.b.f99513d), AbstractC75628E.A1w, new C75638F(th));
        Log.e(A01(0, 17, 32), A01(17, 68, 21), th);
    }
}
