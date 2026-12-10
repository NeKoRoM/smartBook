package com.apm.insight;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import com.apm.insight.runtime.C4014d;
import com.apm.insight.runtime.C4019i;
import com.apm.insight.runtime.C4030t;
import com.apm.insight.runtime.ConfigManager;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.apm.insight.i */
/* JADX INFO: loaded from: classes13.dex */
public final class C3944i {

    /* JADX INFO: renamed from: a */
    private static Context f52110a = null;

    /* JADX INFO: renamed from: b */
    private static Application f52111b = null;

    /* JADX INFO: renamed from: c */
    private static long f52112c = 0;

    /* JADX INFO: renamed from: d */
    private static String f52113d = "default";

    /* JADX INFO: renamed from: e */
    private static boolean f52114e;

    /* JADX INFO: renamed from: f */
    @SuppressLint({"StaticFieldLeak"})
    private static C4014d f52115f;

    /* JADX INFO: renamed from: i */
    private static volatile ConcurrentHashMap<Integer, String> f52118i;

    /* JADX INFO: renamed from: n */
    private static volatile String f52123n;

    /* JADX INFO: renamed from: g */
    private static ConfigManager f52116g = new ConfigManager();

    /* JADX INFO: renamed from: h */
    private static C3898a f52117h = new C3898a();

    /* JADX INFO: renamed from: j */
    private static C4030t f52119j = null;

    /* JADX INFO: renamed from: k */
    private static volatile String f52120k = null;

    /* JADX INFO: renamed from: l */
    private static Object f52121l = new Object();

    /* JADX INFO: renamed from: m */
    private static volatile int f52122m = 0;

    /* JADX INFO: renamed from: o */
    private static int f52124o = 0;

    /* JADX INFO: renamed from: p */
    private static boolean f52125p = true;

    /* JADX INFO: renamed from: q */
    private static boolean f52126q = true;

    /* JADX INFO: renamed from: r */
    private static boolean f52127r = false;

    /* JADX INFO: renamed from: s */
    private static boolean f52128s = true;

    /* JADX INFO: renamed from: a */
    public static C4014d m44736a() {
        if (f52115f == null) {
            f52115f = C4019i.m45345a(f52110a);
        }
        return f52115f;
    }

    /* JADX INFO: renamed from: a */
    public static String m44737a(long j3, CrashType crashType, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        sb.append(j3);
        sb.append("_");
        sb.append(crashType.getName());
        sb.append('_');
        sb.append(m44755f());
        sb.append('_');
        sb.append(z2 ? "oom_" : "normal_");
        sb.append(m44759j());
        sb.append('_');
        sb.append(z3 ? "ignore_" : "normal_");
        sb.append(Long.toHexString(new Random().nextLong()));
        sb.append(RequestConfiguration.MAX_AD_CONTENT_RATING_G);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m44738a(int i3) {
        f52124o = i3;
    }

    /* JADX INFO: renamed from: a */
    static void m44739a(int i3, String str) {
        if (f52118i == null) {
            synchronized (C3944i.class) {
                try {
                    if (f52118i == null) {
                        f52118i = new ConcurrentHashMap<>();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f52118i.put(Integer.valueOf(i3), str);
    }

    /* JADX INFO: renamed from: a */
    public static void m44740a(Application application) {
        if (application != null) {
            f52111b = application;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44741a(Application application, Context context) {
        if (f52111b == null) {
            f52112c = System.currentTimeMillis();
            f52110a = context;
            f52111b = application;
            f52120k = Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
        }
    }

    /* JADX INFO: renamed from: a */
    static void m44742a(Application application, Context context, ICommonParams iCommonParams) {
        m44741a(application, context);
        f52115f = new C4014d(f52110a, iCommonParams, m44736a());
    }

    /* JADX INFO: renamed from: a */
    public static void m44743a(C4014d c4014d) {
        f52115f = c4014d;
    }

    /* JADX INFO: renamed from: a */
    static void m44744a(String str) {
        f52113d = str;
    }

    /* JADX INFO: renamed from: a */
    static void m44745a(boolean z2) {
        f52114e = z2;
    }

    /* JADX INFO: renamed from: b */
    public static C3898a m44746b() {
        return f52117h;
    }

    /* JADX INFO: renamed from: b */
    static void m44747b(int i3, String str) {
        f52122m = i3;
        f52123n = str;
    }

    /* JADX INFO: renamed from: b */
    public static void m44748b(boolean z2) {
        f52125p = z2;
    }

    /* JADX INFO: renamed from: c */
    public static C4030t m44749c() {
        if (f52119j == null) {
            synchronized (C3944i.class) {
                f52119j = new C4030t(f52110a);
            }
        }
        return f52119j;
    }

    /* JADX INFO: renamed from: c */
    public static void m44750c(boolean z2) {
        f52126q = z2;
    }

    /* JADX INFO: renamed from: d */
    public static void m44751d(boolean z2) {
        f52127r = z2;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m44752d() {
        return m44758i().isDebugMode() && m44763n().contains("local_test");
    }

    /* JADX INFO: renamed from: e */
    public static String m44753e() {
        return m44755f() + '_' + Long.toHexString(new Random().nextLong()) + RequestConfiguration.MAX_AD_CONTENT_RATING_G;
    }

    /* JADX INFO: renamed from: e */
    public static void m44754e(boolean z2) {
        f52128s = z2;
    }

    /* JADX INFO: renamed from: f */
    public static String m44755f() {
        if (f52120k == null) {
            synchronized (f52121l) {
                try {
                    if (f52120k == null) {
                        f52120k = Long.toHexString(new Random().nextLong()) + "U";
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f52120k;
    }

    /* JADX INFO: renamed from: g */
    public static Context m44756g() {
        return f52110a;
    }

    /* JADX INFO: renamed from: h */
    public static Application m44757h() {
        return f52111b;
    }

    /* JADX INFO: renamed from: i */
    public static ConfigManager m44758i() {
        return f52116g;
    }

    /* JADX INFO: renamed from: j */
    public static long m44759j() {
        return f52112c;
    }

    /* JADX INFO: renamed from: k */
    public static String m44760k() {
        return f52113d;
    }

    /* JADX INFO: renamed from: l */
    public static int m44761l() {
        return f52124o;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m44762m() {
        return f52114e;
    }

    /* JADX INFO: renamed from: n */
    public static String m44763n() {
        Object obj = m44736a().m45317a().get("channel");
        return obj == null ? "unknown" : String.valueOf(obj);
    }

    /* JADX INFO: renamed from: o */
    public static ConcurrentHashMap<Integer, String> m44764o() {
        return f52118i;
    }

    /* JADX INFO: renamed from: p */
    public static int m44765p() {
        return f52122m;
    }

    /* JADX INFO: renamed from: q */
    public static String m44766q() {
        return f52123n;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m44767r() {
        return f52125p;
    }

    /* JADX INFO: renamed from: s */
    public static boolean m44768s() {
        return f52126q;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m44769t() {
        return f52127r;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m44770u() {
        return f52128s;
    }
}
