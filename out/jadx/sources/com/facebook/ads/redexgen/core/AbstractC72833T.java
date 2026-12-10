package com.facebook.ads.redexgen.core;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Display;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3T */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC72833T {
    public static final C72823S A00;

    static {
        if (Build.VERSION.SDK_INT >= 26) {
            A00 = new C71090d() { // from class: com.facebook.ads.redexgen.X.0U
            };
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            A00 = new C71090d();
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            A00 = new C71441D();
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            A00 = new C71781l();
            return;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            A00 = new C72292a();
            return;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            A00 = new C72723I();
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            A00 = new C74876o();
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            A00 = new C7993Fa();
        } else if (Build.VERSION.SDK_INT >= 15) {
            A00 = new C9311b6();
        } else {
            A00 = new C72823S();
        }
    }

    public static int A00(View view) {
        return A00.A03(view);
    }

    public static int A01(View view) {
        return A00.A04(view);
    }

    public static int A02(View view) {
        return A00.A05(view);
    }

    public static int A03(View view) {
        return A00.A06(view);
    }

    public static Display A04(View view) {
        return A00.A07(view);
    }

    public static C72993k A05(View view, C72993k c72993k) {
        return A00.A08(view, c72993k);
    }

    public static C72993k A06(View view, C72993k c72993k) {
        return A00.A09(view, c72993k);
    }

    public static void A07(View view) {
        A00.A0A(view);
    }

    public static void A08(View view) {
        A00.A0B(view);
    }

    public static void A09(View view, int i3) {
        A00.A0C(view, i3);
    }

    public static void A0A(View view, Drawable drawable) {
        A00.A0D(view, drawable);
    }

    public static void A0B(View view, AbstractC726137 abstractC726137) {
        A00.A0E(view, abstractC726137);
    }

    public static void A0C(View view, InterfaceC72673D interfaceC72673D) {
        A00.A0F(view, interfaceC72673D);
    }

    public static void A0D(View view, Runnable runnable) {
        A00.A0G(view, runnable);
    }

    public static void A0E(View view, Runnable runnable, long j3) {
        A00.A0H(view, runnable, j3);
    }

    public static boolean A0F(View view) {
        return A00.A0K(view);
    }

    public static boolean A0G(View view) {
        return A00.A0I(view);
    }

    public static boolean A0H(View view) {
        return A00.A0J(view);
    }
}
