package com.facebook.ads.redexgen.core;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.action.UserReturnTracker$UserReturnListener;
import com.facebook.ads.redexgen.core.C71190o;
import com.json.InterfaceC13347c3;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0o */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C71190o {
    public static byte[] A06;
    public static String[] A07 = {"jjDsG8QlYrxY", "", "TMhFK0S9G1", "6qW7u5SP6R0wlmhQUiBuXDFp8yf", "n7Dasyj9dq5sG0xOL43e0c5rVQV9l70l", "dOqhBdKnx9bW", "a7CXWDqETze4gqUmjqRBhcRjVGu0d2y8", "nE3PHSl6bqsIePbBJ"};
    public Application A01;
    public UserReturnTracker$UserReturnListener A03;
    public final InterfaceC8208J7 A05;
    public long A00 = 0;
    public String A04 = null;
    public EnumC71120g A02 = null;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A06 = new byte[]{95, 92, 94, 86, 98, 73, 84, 80, 88, Ascii.f52482FF, 5, 1, Ascii.SYN, 5, Utf8.REPLACEMENT_BYTE, Ascii.DC4, 9, Ascii.f52480CR, 5, 17, Ascii.f52493VT, 10, Ascii.f52484GS, 17, 19, Ascii.ESC};
    }

    static {
        A03();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.facebook.ads.internal.action.UserReturnTracker$UserReturnListener] */
    public C71190o(InterfaceC8208J7 interfaceC8208J7, final Activity activity, int i3) {
        this.A05 = interfaceC8208J7;
        this.A01 = activity.getApplication();
        this.A03 = new Application.ActivityLifecycleCallbacks(activity, this) { // from class: com.facebook.ads.internal.action.UserReturnTracker$UserReturnListener
            public C71190o A00;
            public final WeakReference<Activity> A01;

            {
                this.A01 = new WeakReference<>(activity);
                this.A00 = this;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity2, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity2) {
                if (this.A00 == null) {
                    return;
                }
                Activity trackedActivity = this.A01.get();
                if (trackedActivity == null || (trackedActivity != null && activity2.equals(trackedActivity))) {
                    this.A00.A05();
                    this.A00 = null;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity2, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity2) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity2) {
            }
        };
    }

    public static C71190o A00(InterfaceC8208J7 interfaceC8208J7, Activity activity) {
        return A01(interfaceC8208J7, activity, Build.VERSION.SDK_INT);
    }

    public static C71190o A01(InterfaceC8208J7 interfaceC8208J7, Activity activity, int i3) {
        if (activity != null && i3 >= 14) {
            return new C71190o(interfaceC8208J7, activity, i3);
        }
        return null;
    }

    private void A04(String str, long j3, long j4, EnumC71120g enumC71120g) {
        HashMap map = new HashMap();
        map.put(A02(9, 10, 113), Long.toString(j3));
        map.put(A02(0, 9, 44), Long.toString(j4));
        if (enumC71120g != null) {
            map.put(A02(19, 7, InterfaceC13347c3.d.b.f99518i), enumC71120g.name());
        }
        this.A05.AAZ(str, map);
    }

    public final void A05() {
        A04(this.A04, this.A00, System.currentTimeMillis(), this.A02);
        if (this.A01 != null && this.A03 != null) {
            this.A01.unregisterActivityLifecycleCallbacks(this.A03);
            if (A07[1].length() != 0) {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[5] = "Bj7dFfY1wcZx";
            strArr[0] = "MwUlwbTeTJkw";
            this.A03 = null;
            this.A01 = null;
        }
    }

    public final void A06(EnumC71120g enumC71120g) {
        this.A02 = enumC71120g;
    }

    public final void A07(String str) {
        this.A04 = str;
        if (this.A03 != null && this.A01 != null) {
            this.A00 = System.currentTimeMillis();
            this.A01.registerActivityLifecycleCallbacks(this.A03);
        } else {
            if (A07[2].length() != 10) {
                throw new RuntimeException();
            }
            A07[3] = "P2oyl0IhOniiU9jQCrFtNFHhnuy";
            A04(str, -1L, -1L, EnumC71120g.A05);
        }
    }
}
