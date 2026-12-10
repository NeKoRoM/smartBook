package com.facebook.ads.internal.util.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.common.ANActivityLifecycleCallbacksListener;
import com.facebook.ads.redexgen.core.AbstractC75628E;
import com.facebook.ads.redexgen.core.AbstractC8311Kp;
import com.facebook.ads.redexgen.core.C75638F;
import com.facebook.ads.redexgen.core.C8187Im;
import com.facebook.ads.redexgen.core.C8316Kw;
import com.facebook.ads.redexgen.core.C9236Zr;
import com.facebook.ads.redexgen.core.C9237Zs;
import com.facebook.ads.redexgen.core.ExecutorC8379Lx;
import com.facebook.ads.redexgen.core.InterfaceC8314Ks;
import com.facebook.ads.redexgen.core.RunnableC8313Kr;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ActivityUtils implements Application.ActivityLifecycleCallbacks {
    public static Context A01;
    public static C9236Zr A02;
    public static byte[] A03;
    public static String[] A04 = {"92eOfmmmV4HUmtBKNwX5jODUm9snbisL", "83A6RHTc3uHHgwZu0l", "xT8NDmJO40EcDZzCFYpPknxtJdrIGRIs", "yd9OYuKBF31VEKohInrUKVptjNnIlgtF", "ffDhLNnwXMIpP", "gJJ", "YtTChd0N7kYfN", "CHt0mr4gyt"};
    public static final C8316Kw A05;
    public static final List<InterfaceC8314Ks> A06;
    public static final List<Runnable> A07;
    public static final Map<Activity, Integer> A08;
    public final Class<? extends Activity> A00;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 121);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        byte[] bArr = {Ascii.f52490SO, 2, 35, 69, 86, 75, 88, 75, 86, 91, Ascii.f52483FS, 2, -90, -102, -20, -33, -32, -76, -102, 6, 40, 57, 46, 59, 46, 57, 62, -27, 41, 46, 56, 40, 55, 42, 53, 38, 51, 40, 46, 42, 56, -13, 56, 103, 103, 58, 102, 101, 107, 92, 111, 107, Ascii.ETB, 96, 106, Ascii.ETB, 101, 102, 107, Ascii.ETB, 56, 103, 103, 99, 96, 90, 88, 107, 96, 102, 101, 37, -3, 41, 40, Ascii.f52484GS, 47, 44, 44, Ascii.f52492US, 40, 46, -38, 39, 41, Ascii.f52488RS, 35, 32, 35, Ascii.f52484GS, Ascii.ESC, 46, 35, 41, 40, -38, Ascii.f52492US, 50, Ascii.f52484GS, Ascii.f52492US, 42, 46, 35, 41, 40, -38, 46, 34, 44, 41, 49, 40, Ascii.f52488RS, 47, 44, 35, 40, 33, -38, 44, Ascii.f52492US, 33, 35, 45, 46, Ascii.f52492US, 44, -5, Ascii.f52484GS, 46, 35, 48, 35, 46, 51, -3, Ascii.ESC, 38, 38, Ascii.f52483FS, Ascii.ESC, Ascii.f52484GS, 37, 45, 6, 35, 45, 46, Ascii.f52492US, 40, Ascii.f52492US, 44, 45, 74, 66, -2, Utf8.REPLACEMENT_BYTE, 65, 82, 71, 84, 71, 82, 87, -2, 81, 82, Utf8.REPLACEMENT_BYTE, 82, 67, Ascii.CAN, -2, Ascii.CAN, 41, 61, 59, 45, 44, -24, 41, 43, 60, 49, 62, 49, 60, 65, -24, 49, 59, -24, 54, 55, 60, -24, 58, 45, 59, 61, 53, 45, 44, -10, 44, Utf8.REPLACEMENT_BYTE, 77, Ascii.DC4, -6, Ascii.ETB, Ascii.f52481EM, 42, Ascii.NAK, 43, 42, Ascii.f52492US, 34, -35, -20, -27, 58, 57, Ascii.f52482FF, 46, Utf8.REPLACEMENT_BYTE, 52, 65, 52, Utf8.REPLACEMENT_BYTE, 68, Ascii.f52490SO, 61, 48, 44, Utf8.REPLACEMENT_BYTE, 48, 47};
        if (A04[0].charAt(5) != 'm') {
            throw new RuntimeException();
        }
        A04[7] = "OT1BI2x3SK";
        A03 = bArr;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static synchronized void A04(C9236Zr c9236Zr, Class<? extends Activity> cls) {
        A02 = c9236Zr;
        A01 = c9236Zr.getApplicationContext();
        if (A01 instanceof Application) {
            ANActivityLifecycleCallbacksListener aNActivityLifecycleCallbacksListener = ANActivityLifecycleCallbacksListener.getANActivityLifecycleCallbacksListener();
            if (aNActivityLifecycleCallbacksListener != null) {
                Map<Activity, Integer> activityStateMap = aNActivityLifecycleCallbacksListener.getActivityStateMap();
                synchronized (activityStateMap) {
                    try {
                        A08.putAll(activityStateMap);
                    } catch (ConcurrentModificationException unused) {
                        c9236Zr.A07().AA0(A01(208, 8, 61), AbstractC75628E.A02, new C75638F(A01(72, 80, 65)));
                    }
                }
                ANActivityLifecycleCallbacksListener.unregisterActivityCallbacks(c9236Zr);
            }
            ((Application) A01).registerActivityLifecycleCallbacks(new ActivityUtils(cls));
        } else {
            c9236Zr.A07().AA0(A01(216, 3, 3), AbstractC75628E.A0d, new C75638F(A01(42, 30, WebSocketProtocol.PAYLOAD_SHORT)));
        }
    }

    static {
        A02();
        A08 = Collections.synchronizedMap(new WeakHashMap());
        A06 = Collections.synchronizedList(new ArrayList());
        A07 = new ArrayList();
        A05 = C8316Kw.A00();
    }

    public ActivityUtils(Class<? extends Activity> adsActivityClass) {
        this.A00 = adsActivityClass;
    }

    public static synchronized Activity A00() {
        Activity key = null;
        for (Map.Entry<Activity, Integer> entry : A08.entrySet()) {
            if (entry.getValue().intValue() == 3) {
                key = entry.getKey();
                break;
            }
        }
        Activity activityA00 = null;
        boolean z2 = key == null || Build.VERSION.SDK_INT < 28;
        if (z2) {
            activityA00 = AbstractC8311Kp.A00();
        }
        if (A02 != null && z2 && key != activityA00) {
            C75638F c75638f = new C75638F(A01(19, 23, 76), A01(InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED, 5, 97) + key + A01(12, 7, 1) + activityA00);
            c75638f.A05(1);
            A02.A07().AA0(A01(208, 8, 61), AbstractC75628E.A03, c75638f);
        }
        return key != null ? key : activityA00;
    }

    public static void A03(C9237Zs c9237Zs) {
        if (!C8187Im.A1f(c9237Zs) || Build.VERSION.SDK_INT >= 29) {
            return;
        }
        RunnableC8313Kr runnableC8313Kr = new RunnableC8313Kr(c9237Zs);
        synchronized (A07) {
            A07.add(runnableC8313Kr);
        }
        ExecutorC8379Lx.A01.A01().postDelayed(runnableC8313Kr, 2000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        A08.put(activity, 1);
        Iterator<InterfaceC8314Ks> it = A06.iterator();
        boolean zHasNext = it.hasNext();
        String[] strArr = A04;
        if (strArr[4].length() != strArr[6].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[3] = "6ucg7ZQRC52PgbYLp0IlsO8L9UBIqtAr";
        strArr2[2] = "XfsAw5zLn3vJHYKMay1aCQiNLVOIwPXI";
        if (zHasNext) {
            it.next();
            throw new NullPointerException(A01(219, 17, 82));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        A08.put(activity, 6);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ArrayList arrayList;
        Integer num = A08.get(activity);
        if (num == null || num.intValue() != 3) {
            C75638F c75638f = new C75638F(A01(172, 31, 79), A01(152, 20, 101) + num + A01(0, 12, 105) + activity);
            c75638f.A05(0);
            A02.A07().AA0(A01(208, 8, 61), AbstractC75628E.A03, c75638f);
        }
        A08.put(activity, 4);
        if (activity.getClass() != this.A00) {
            synchronized (A07) {
                arrayList = new ArrayList(A07);
                A07.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ExecutorC8379Lx.A01.A01().removeCallbacks((Runnable) it.next());
            }
        }
        A05.A01();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        A08.put(activity, 3);
        A05.A02();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        A08.put(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        A08.put(activity, 5);
    }
}
