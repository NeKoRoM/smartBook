package com.group_ib.sdk;

import android.content.pm.PackageManager;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.safetynet.SafetyNet;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.group_ib.sdk.x */
/* JADX INFO: loaded from: classes11.dex */
public final class C12610x {

    /* JADX INFO: renamed from: a */
    public static volatile String f94479a = null;

    /* JADX INFO: renamed from: b */
    public static volatile URL f94480b = null;

    /* JADX INFO: renamed from: c */
    public static final HashMap f94481c = new HashMap();

    /* JADX INFO: renamed from: d */
    public static volatile String f94482d = null;

    /* JADX INFO: renamed from: e */
    public static volatile InterfaceC12537g f94483e = null;

    /* JADX INFO: renamed from: f */
    public static volatile C12543h0 f94484f = null;

    /* JADX INFO: renamed from: g */
    public static volatile String f94485g = null;

    /* JADX INFO: renamed from: h */
    public static volatile String f94486h = null;

    /* JADX INFO: renamed from: i */
    public static volatile long f94487i = -1;

    /* JADX INFO: renamed from: j */
    public static volatile long f94488j = 0;

    /* JADX INFO: renamed from: k */
    public static boolean f94489k = false;

    /* JADX INFO: renamed from: l */
    public static boolean f94490l = false;

    /* JADX INFO: renamed from: m */
    public static boolean f94491m = false;

    /* JADX INFO: renamed from: n */
    public static boolean f94492n = false;

    /* JADX INFO: renamed from: o */
    public static boolean f94493o = false;

    /* JADX INFO: renamed from: p */
    public static boolean f94494p = false;

    /* JADX INFO: renamed from: q */
    public static volatile boolean f94495q = false;

    /* JADX INFO: renamed from: r */
    public static volatile int f94496r = 1;

    /* JADX INFO: renamed from: s */
    public static volatile URL f94497s = null;

    /* JADX INFO: renamed from: t */
    public static final HashSet f94498t = new HashSet();

    /* JADX INFO: renamed from: u */
    public static Set f94499u = null;

    /* JADX INFO: renamed from: v */
    public static final Object f94500v = new Object();

    /* JADX INFO: renamed from: w */
    public static volatile C12614y f94501w = null;

    /* JADX INFO: renamed from: x */
    public static Method f94502x = null;

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ boolean f94503y = true;

    /* JADX INFO: renamed from: a */
    public static synchronized int m89173a(String str) {
        Integer num;
        try {
            if (!f94503y && f94481c == null) {
                throw new AssertionError();
            }
            num = (Integer) f94481c.get(str);
        } catch (Throwable th) {
            throw th;
        }
        return num != null ? num.intValue() : 1;
    }

    /* JADX INFO: renamed from: b */
    public static Set m89174b(MobileSdkService mobileSdkService) {
        Set setM89114b;
        synchronized (f94500v) {
            try {
                setM89114b = f94499u;
                if (setM89114b == null) {
                    setM89114b = HandlerC12579p0.m89114b(mobileSdkService);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return setM89114b;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized void m89175c(C12517c.b bVar) {
        f94498t.add(bVar);
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m89176d(String str, int i3) {
        f94481c.put(str, Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: e */
    public static synchronized boolean m89177e() {
        Class<GoogleApiAvailability> cls;
        if (!f94489k) {
            try {
                Api<Api.ApiOptions.NoOptions> api = SafetyNet.API;
                cls = GoogleApiAvailability.class;
                int i3 = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
            } catch (ClassNotFoundException unused) {
                cls = null;
            }
            f94490l = cls != null;
            f94489k = true;
        }
        return f94490l;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m89178f(boolean z2) {
        return z2 && f94495q;
    }

    /* JADX INFO: renamed from: g */
    public static void m89179g() {
        synchronized (f94500v) {
            f94499u = null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static synchronized void m89180h(MobileSdkService mobileSdkService) {
        try {
            if (mobileSdkService.getApplicationContext() != null) {
                String packageName = mobileSdkService.getApplicationContext().getPackageName();
                C12543h0 c12543h0 = null;
                try {
                    PackageManager packageManager = mobileSdkService.getPackageManager();
                    if (packageManager != null) {
                        int i3 = HandlerC12579p0.f94370j;
                        PackageManager packageManager2 = mobileSdkService.getPackageManager();
                        c12543h0 = new C12543h0(packageManager2 != null ? packageManager2.getPackageInfo(packageName, 4290) : null, packageManager);
                    }
                } catch (Exception unused) {
                    C12572n1.m89094h("Package", "Failed to get package info for " + packageName);
                }
                f94484f = c12543h0;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public static synchronized boolean m89181i(C12517c.b bVar) {
        return f94498t.contains(bVar);
    }

    /* JADX INFO: renamed from: j */
    public static int m89182j() {
        return f94496r;
    }

    /* JADX INFO: renamed from: k */
    public static synchronized C12543h0 m89183k() {
        return f94484f;
    }

    /* JADX INFO: renamed from: l */
    public static synchronized String m89184l() {
        return f94485g;
    }

    /* JADX INFO: renamed from: m */
    public static synchronized String m89185m() {
        return f94484f != null ? f94484f.f94272b : null;
    }

    /* JADX INFO: renamed from: n */
    public static String m89186n() {
        return f94479a;
    }

    /* JADX INFO: renamed from: o */
    public static String m89187o() {
        String str;
        URL url = f94480b;
        if (url == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(url.getProtocol());
        sb.append("://");
        sb.append(url.getHost());
        if (url.getPort() != -1) {
            str = StringUtils.PROCESS_POSTFIX_DELIMITER + url.getPort();
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        return sb.toString();
    }

    /* JADX INFO: renamed from: p */
    public static String m89188p() {
        return f94486h;
    }
}
