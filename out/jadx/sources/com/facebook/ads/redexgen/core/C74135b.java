package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5b */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74135b {
    public static String[] A00 = {"9O", "28H1kjICyCSP", "QKFmg3qmSW84YfLR5DXewrEtWZ47Hzy", "P", "Em", "YyES7HR0UsWs", "rGxFrAuyTsOha0QpVFZkpdTTHXBTZM0k", "CeAnScf1I32vhT13KQ6XZJy"};

    public static InterfaceC70980S A00(Context context, InterfaceC75337l interfaceC75337l) {
        return A01(context, interfaceC75337l, null);
    }

    public static InterfaceC70980S A01(Context context, InterfaceC75337l interfaceC75337l, String str) {
        C9236Zr sdkContext = A09(context);
        InterfaceC71020W interfaceC71020WA7V = interfaceC75337l.A7V(sdkContext);
        if (interfaceC71020WA7V != null) {
            return str != null ? interfaceC71020WA7V.AAj(str) : interfaceC71020WA7V.AAi();
        }
        return new C9416co();
    }

    public static C9237Zs A02(Activity activity) {
        return new C9237Zs(activity, (InterfaceC75337l) A0A(), A00(activity, A0A()));
    }

    public static C9237Zs A03(Context context) {
        return new C9237Zs(context, A0A(), new C9416co());
    }

    public static C9237Zs A04(Context context) {
        if (C8187Im.A0t(context)) {
            return new C9237Zs(context, A0A(), A00(context, A0A()));
        }
        C9237Zs c9237ZsA03 = A03(context);
        if (A00[2].length() == 11) {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[3] = "B";
        strArr[7] = "J1bgC2YpAkuTguvKBul5HQJ";
        return c9237ZsA03;
    }

    public static C9237Zs A05(Context context, String str) {
        return new C9237Zs(context, A0A(), A01(context, A0A(), str));
    }

    public static C9237Zs A06(Context context, String str) {
        return new C9237Zs(context, A0A(), A01(context, A0A(), str));
    }

    public static C9237Zs A07(Context context, String str) {
        return new C9237Zs(context, A0A(), A01(context, A0A(), str));
    }

    public static C7941Ei A08(Context context) {
        return new C7941Ei(context, A0A(), A0A().A7V(A09(context)));
    }

    public static C9236Zr A09(Context context) {
        return new C9236Zr(context, A0A());
    }

    public static synchronized C9209ZQ A0A() {
        return C9209ZQ.A02();
    }
}
