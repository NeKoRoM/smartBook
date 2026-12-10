package com.mbridge.msdk.foundation.tools;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.p244e.C16300c;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridge;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import okio.Segment;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ab */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"NewApi"})
public final class C16485ab extends C16513k {

    /* JADX INFO: renamed from: A */
    private static String f123478A = "";

    /* JADX INFO: renamed from: B */
    private static Object f123479B = null;

    /* JADX INFO: renamed from: C */
    private static int f123480C = 0;

    /* JADX INFO: renamed from: D */
    private static int f123481D = 0;

    /* JADX INFO: renamed from: E */
    private static String f123482E = "";

    /* JADX INFO: renamed from: e */
    private static String f123483e = "";

    /* JADX INFO: renamed from: f */
    private static String f123484f = "";

    /* JADX INFO: renamed from: g */
    private static int f123485g = -1;

    /* JADX INFO: renamed from: h */
    private static String f123486h = "";

    /* JADX INFO: renamed from: i */
    private static int f123487i = -1;

    /* JADX INFO: renamed from: j */
    private static int f123488j = 0;

    /* JADX INFO: renamed from: k */
    private static String f123489k = "";

    /* JADX INFO: renamed from: l */
    private static int f123490l = -1;

    /* JADX INFO: renamed from: m */
    private static String f123491m = "";

    /* JADX INFO: renamed from: n */
    private static String f123492n = "";

    /* JADX INFO: renamed from: o */
    private static volatile int f123493o = -1;

    /* JADX INFO: renamed from: p */
    private static String f123494p = "";

    /* JADX INFO: renamed from: q */
    private static String f123495q = "";

    /* JADX INFO: renamed from: r */
    private static int f123496r = -1;

    /* JADX INFO: renamed from: s */
    private static int f123497s = -1;

    /* JADX INFO: renamed from: t */
    private static int f123498t = 0;

    /* JADX INFO: renamed from: u */
    private static String f123499u = "";

    /* JADX INFO: renamed from: v */
    private static String f123500v = null;

    /* JADX INFO: renamed from: w */
    private static int f123501w = 0;

    /* JADX INFO: renamed from: x */
    private static String f123502x = "";

    /* JADX INFO: renamed from: y */
    private static int f123503y = -1;

    /* JADX INFO: renamed from: z */
    private static int f123504z;

    /* JADX INFO: renamed from: A */
    private static String m112886A(Context context) {
        try {
            if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                f123484f = "";
            } else if (TextUtils.isEmpty(f123484f)) {
                f123484f = ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            f123484f = "";
        }
        return f123484f;
    }

    /* JADX INFO: renamed from: B */
    private static void m112887B() {
        String str = Build.VERSION.RELEASE;
        String strM112905h = m112905h();
        String str2 = Build.DISPLAY;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strM112905h)) {
            f123502x = "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Mozilla/5.0 (Linux; Android ");
        sb.append(str);
        sb.append("; ");
        sb.append(strM112905h);
        sb.append(" Build/");
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        sb.append(str2);
        sb.append(") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
        f123502x = sb.toString();
    }

    /* JADX INFO: renamed from: C */
    private static long m112888C() {
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (contextM111984c == null) {
            return 0L;
        }
        ActivityManager activityManager = (ActivityManager) contextM111984c.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* JADX INFO: renamed from: D */
    private static String m112889D() {
        String str;
        if (!TextUtils.isEmpty(f123486h)) {
            return f123486h;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            str = (String) cls.getMethod("getOsBrand", null).invoke(cls, null);
        } catch (Throwable th) {
            C16489af.m112967b("SameDiTool", th.getMessage());
            str = null;
        }
        try {
            if (TextUtils.isEmpty(str) || !str.equals("harmony")) {
                f123486h = "android";
            } else {
                jSONObject.put("osType", str);
                try {
                    Class<?> cls2 = Class.forName("ohos.system.version.SystemVersion");
                    jSONObject.put("version", (String) cls2.getMethod(MobileAdsBridge.versionMethodName, null).invoke(cls2, null));
                } catch (Throwable th2) {
                    C16489af.m112967b("SameDiTool", th2.getMessage());
                }
                try {
                    jSONObject.put("pure_state", Settings.Secure.getInt(C16315c.m112030m().m111984c().getContentResolver(), "pure_mode_state", -1));
                } catch (Throwable th3) {
                    C16489af.m112967b("SameDiTool", th3.getMessage());
                }
                String string = jSONObject.toString();
                if (!TextUtils.isEmpty(string)) {
                    string = C16528z.m113185b(string);
                }
                f123486h = string;
            }
        } catch (Throwable th4) {
            C16489af.m112967b("SameDiTool", th4.getMessage());
        }
        return f123486h;
    }

    /* JADX INFO: renamed from: a */
    public static String m112890a(Context context, int i3) {
        TelephonyManager telephonyManager;
        if (i3 == 0 || i3 == 9) {
            return "";
        }
        try {
            return (!C16393a.f123102z || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : String.valueOf(telephonyManager.getNetworkType());
        } catch (Throwable th) {
            C16489af.m112968b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m112891a(String str, Context context) {
        try {
            if (!TextUtils.isEmpty(f123483e)) {
                return f123483e;
            }
            if (!TextUtils.isEmpty(str) && context != null) {
                f123483e = context.getPackageManager().getInstallerPackageName(str);
                C16489af.m112964a("SameDiTool", "PKGSource:" + f123483e);
            }
            return f123483e;
        } catch (Exception e3) {
            C16489af.m112968b("SameDiTool", e3.getMessage(), e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m112892b(int i3) {
        switch (i3) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return 3;
            case 13:
            case 18:
            case 19:
                return 4;
            case 20:
                return 5;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m112893b(String str) {
        if (f123479B == null) {
            f123479B = C16494ak.m113070g(str);
        }
        return f123479B;
    }

    /* JADX INFO: renamed from: c */
    public static int m112894c(String str) {
        if (f123481D == 0) {
            f123481D = C16494ak.m113067f(str);
        }
        return f123481D;
    }

    /* JADX INFO: renamed from: c */
    public static void m112895c(int i3) {
        f123490l = i3;
    }

    /* JADX INFO: renamed from: e */
    public static void m112899e(final Context context) {
        if (context == null) {
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                C16508f.m113134b(context);
            } else {
                new Handler(context.getMainLooper()).post(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.ab.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C16508f.m113134b(context);
                    }
                });
            }
        } catch (Exception e3) {
            C16489af.m112968b("SameDiTool", "", e3);
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m112900f() {
        try {
            if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                return 0;
            }
            Context contextM111984c = C16315c.m112030m().m111984c();
            long j3 = 0;
            long jLongValue = ((Long) C16497an.m113093a(contextM111984c, "FreeRamSize", 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jLongValue > 1800000 || f123496r == -1) {
                Context contextM111984c2 = C16315c.m112030m().m111984c();
                if (contextM111984c2 != null) {
                    ActivityManager activityManager = (ActivityManager) contextM111984c2.getSystemService("activity");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    j3 = memoryInfo.availMem;
                }
                f123496r = Long.valueOf((j3 / 1000) / 1000).intValue();
                C16497an.m113094b(contextM111984c, "FreeRamSize", Long.valueOf(jCurrentTimeMillis));
            }
        } catch (Throwable th) {
            C16489af.m112968b("SameDiTool", th.getMessage(), th);
        }
        return f123496r;
    }

    /* JADX INFO: renamed from: f */
    public static String m112901f(Context context) {
        if (context == null) {
            return f123495q;
        }
        try {
            if (!TextUtils.isEmpty(f123495q)) {
                return f123495q;
            }
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            f123495q = str;
            return str;
        } catch (Exception e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m112902g() {
        if (TextUtils.isEmpty(f123502x)) {
            m112903g(C16315c.m112030m().m111984c());
        }
        return f123502x;
    }

    /* JADX INFO: renamed from: g */
    public static String m112903g(Context context) {
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return null;
        }
        if (TextUtils.isEmpty(f123502x)) {
            try {
                f123502x = C16497an.m113093a(context, "mbridge_ua", "").toString();
            } catch (Throwable th) {
                C16489af.m112968b("SameDiTool", th.getMessage(), th);
            }
        }
        try {
            if (Looper.myLooper() != Looper.getMainLooper() || MBridgeConstans.DNT_GUA_ON_UI) {
                if (TextUtils.isEmpty(f123502x)) {
                    m112887B();
                }
                m112939y(context);
            } else if (TextUtils.isEmpty(f123502x)) {
                try {
                    f123502x = WebSettings.getDefaultUserAgent(context);
                } catch (Throwable unused) {
                }
                if (TextUtils.isEmpty(f123502x)) {
                    try {
                        Constructor declaredConstructor = WebSettings.class.getDeclaredConstructor(Context.class, WebView.class);
                        declaredConstructor.setAccessible(true);
                        f123502x = ((WebSettings) declaredConstructor.newInstance(context, null)).getUserAgentString();
                        declaredConstructor.setAccessible(false);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    if (TextUtils.isEmpty(f123502x)) {
                        try {
                            f123502x = new WebView(context).getSettings().getUserAgentString();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                    if (TextUtils.isEmpty(f123502x)) {
                        m112887B();
                    }
                }
            } else {
                m112939y(context);
            }
        } catch (Throwable th4) {
            C16489af.m112968b("SameDiTool", th4.getMessage(), th4);
        }
        m112941z(context);
        return f123502x;
    }

    /* JADX INFO: renamed from: h */
    public static int m112904h(Context context) {
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap mapM112907i = m112907i(context);
            return mapM112907i.get("height") == null ? displayMetrics.heightPixels : ((Integer) mapM112907i.get("height")).intValue();
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m112905h() {
        return !C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MODEL;
    }

    /* JADX INFO: renamed from: i */
    public static String m112906i() {
        C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA);
        return "";
    }

    /* JADX INFO: renamed from: i */
    public static HashMap m112907i(Context context) {
        HashMap map = new HashMap();
        if (context == null) {
            return map;
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            map.put("height", Integer.valueOf(displayMetrics.heightPixels));
            map.put("width", Integer.valueOf(displayMetrics.widthPixels));
        } catch (Exception e3) {
            C16489af.m112968b("SameDiTool", e3.getMessage(), e3);
        }
        return map;
    }

    /* JADX INFO: renamed from: j */
    public static int m112908j(Context context) {
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return 0;
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            HashMap mapM112907i = m112907i(context);
            return mapM112907i.get("width") == null ? displayMetrics.widthPixels : ((Integer) mapM112907i.get("width")).intValue();
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m112909j() {
        try {
            Object objM113093a = C16497an.m113093a(C16315c.m112030m().m111984c(), MBridgeConstans.SP_GA_ID, "");
            Object objM113093a2 = C16497an.m113093a(C16315c.m112030m().m111984c(), MBridgeConstans.SP_GA_ID_LIMIT, 0);
            if (objM113093a instanceof String) {
                String str = (String) objM113093a;
                if (!TextUtils.isEmpty(str)) {
                    C16508f.m113132a(str);
                }
                if (objM113093a2 instanceof Integer) {
                    C16508f.f123607d = ((Integer) objM113093a2).intValue();
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("SameDiTool", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m112910k() {
        if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return Build.VERSION.SDK_INT;
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public static String m112911k(Context context) {
        try {
            if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                f123491m = "";
            } else if (TextUtils.isEmpty(f123491m)) {
                if (context == null) {
                    f123491m = "";
                    return "";
                }
                String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                if (C16494ak.m113080j(simOperator)) {
                    f123491m = simOperator.substring(0, Math.min(3, simOperator.length()));
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            f123491m = "";
        }
        return f123491m;
    }

    /* JADX INFO: renamed from: l */
    public static String m112912l() {
        return !C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.MANUFACTURER;
    }

    /* JADX INFO: renamed from: l */
    public static String m112913l(Context context) {
        try {
            if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                f123492n = "";
            } else if (TextUtils.isEmpty(f123492n)) {
                if (context == null) {
                    f123492n = "";
                    return f123491m;
                }
                String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
                if (C16494ak.m113080j(simOperator)) {
                    f123492n = simOperator.substring(Math.min(3, simOperator.length()));
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            f123492n = "";
        }
        return f123492n;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: m */
    public static int m112914m(Context context) {
        try {
            final Context contextM111984c = C16315c.m112030m().m111984c();
            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA) && contextM111984c != null) {
                if (f123493o == -1) {
                    f123493o = 0;
                    return f123493o;
                }
                try {
                    Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.tools.ab.3
                        @Override // java.lang.Runnable
                        @SuppressLint({"MissingPermission"})
                        public final void run() {
                            try {
                                ConnectivityManager connectivityManager = (ConnectivityManager) contextM111984c.getSystemService("connectivity");
                                if (connectivityManager != null && C16393a.f123102z) {
                                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                                    if (activeNetworkInfo == null) {
                                        int unused = C16485ab.f123493o = 0;
                                        return;
                                    }
                                    if (activeNetworkInfo.getType() == 1) {
                                        int unused2 = C16485ab.f123493o = 9;
                                        return;
                                    }
                                    TelephonyManager telephonyManager = (TelephonyManager) contextM111984c.getSystemService("phone");
                                    if (telephonyManager == null) {
                                        int unused3 = C16485ab.f123493o = 0;
                                    } else {
                                        int unused4 = C16485ab.f123493o = C16485ab.m112892b(telephonyManager.getNetworkType());
                                    }
                                }
                            } catch (Exception e3) {
                                C16489af.m112968b("SameDiTool", e3.getMessage(), e3);
                                int unused5 = C16485ab.f123493o = 0;
                            }
                        }
                    };
                    if (C16416a.m112555d().getActiveCount() < 1) {
                        C16416a.m112555d().execute(runnable);
                    }
                } catch (Throwable th) {
                    C16489af.m112967b("SameDiTool", th.getMessage());
                }
                return f123493o;
            }
            return f123493o;
        } catch (Exception e3) {
            C16489af.m112968b("SameDiTool", e3.getMessage(), e3);
            f123493o = 0;
            return f123493o;
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m112915m() {
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    /* JADX INFO: renamed from: n */
    public static String m112916n() {
        String strM112882a = "";
        try {
            Context contextM111984c = C16315c.m112030m().m111984c();
            long jM112884a = C16484aa.m112884a();
            long jM112888C = m112888C();
            String strM112886A = m112886A(contextM111984c);
            String str = "app_tki_" + jM112884a + "_" + jM112888C + "_" + strM112886A;
            String str2 = (String) C16497an.m113093a(contextM111984c, str, "");
            try {
                if (!TextUtils.isEmpty(str2)) {
                    return str2;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("1", strM112886A);
                    jSONObject.put("2", String.valueOf(jM112888C));
                    jSONObject.put("3", String.valueOf(jM112884a));
                    jSONObject.put("4", "");
                    jSONObject.put(CampaignEx.CLICKMODE_ON, "");
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                strM112882a = C16483a.m112882a(jSONObject.toString());
                C16497an.m113094b(contextM111984c, str, strM112882a);
            } catch (Exception e4) {
                e = e4;
                strM112882a = str2;
                e.printStackTrace();
            }
        } catch (Exception e5) {
            e = e5;
        }
        return strM112882a;
    }

    /* JADX INFO: renamed from: n */
    public static String m112917n(Context context) {
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return "";
        }
        try {
            return Settings.System.getString(context.getContentResolver(), "time_12_24");
        } catch (Exception e3) {
            C16489af.m112968b("SameDiTool", e3.getMessage(), e3);
            return "";
        } catch (Throwable th) {
            C16489af.m112968b("SameDiTool", th.getMessage(), th);
            return "";
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m112918o() {
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return 0;
        }
        if (f123497s < 1) {
            try {
                Context contextM111984c = C16315c.m112030m().m111984c();
                long jLongValue = ((Long) C16497an.m113093a(contextM111984c, "TotalRamSize", 0L)).longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - jLongValue > 1800000 || f123497s == -1) {
                    f123497s = Long.valueOf((m112888C() / 1000) / 1000).intValue();
                    C16497an.m113094b(contextM111984c, "TotalRamSize", Long.valueOf(jCurrentTimeMillis));
                }
            } catch (Throwable th) {
                C16489af.m112968b("SameDiTool", th.getMessage(), th);
            }
        }
        return f123497s;
    }

    /* JADX INFO: renamed from: o */
    public static String m112919o(Context context) {
        FileReader fileReader;
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA) || context == null) {
            return "";
        }
        if (!TextUtils.isEmpty(f123500v)) {
            return f123500v;
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    fileReader = new FileReader(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO);
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader, Segment.SIZE);
                        try {
                            String fileSize = Formatter.formatFileSize(context, Long.valueOf(bufferedReader2.readLine().split("\\s+")[1]).longValue() * 1024);
                            f123500v = fileSize;
                            try {
                                bufferedReader2.close();
                            } catch (IOException e3) {
                                C16489af.m112968b("SameDiTool", e3.getMessage(), e3);
                            }
                            try {
                                fileReader.close();
                            } catch (IOException e4) {
                                C16489af.m112968b("SameDiTool", e4.getMessage(), e4);
                            }
                            return fileSize;
                        } catch (IOException e5) {
                            e = e5;
                            bufferedReader = bufferedReader2;
                            C16489af.m112968b("SameDiTool", e.getMessage(), e);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e6) {
                                    C16489af.m112968b("SameDiTool", e6.getMessage(), e6);
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            return "";
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            C16489af.m112968b("SameDiTool", th.getMessage(), th);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e7) {
                                    C16489af.m112968b("SameDiTool", e7.getMessage(), e7);
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            return "";
                        }
                    } catch (IOException e8) {
                        e = e8;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e9) {
                    C16489af.m112968b("SameDiTool", e9.getMessage(), e9);
                    return "";
                }
            } catch (IOException e10) {
                e = e10;
                fileReader = null;
            } catch (Throwable th3) {
                th = th3;
                fileReader = null;
            }
        } catch (Throwable th4) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e11) {
                    C16489af.m112968b("SameDiTool", e11.getMessage(), e11);
                }
            }
            if (fileReader == null) {
                throw th4;
            }
            try {
                fileReader.close();
                throw th4;
            } catch (IOException e12) {
                C16489af.m112968b("SameDiTool", e12.getMessage(), e12);
                throw th4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.BufferedReader] */
    /* JADX INFO: renamed from: p */
    public static String m112920p() {
        FileReader fileReader;
        Throwable th;
        Exception e3;
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (f123501w > 0) {
            return f123501w + "GB";
        }
        ?? bufferedReader = AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO;
        f123501w = 0;
        try {
            try {
                try {
                    fileReader = new FileReader(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO);
                    try {
                        bufferedReader = new BufferedReader(fileReader, Segment.SIZE);
                        try {
                            String str = bufferedReader.readLine().split("\\s+")[1];
                            bufferedReader.close();
                            if (str != null) {
                                f123501w = (int) Math.ceil(new Float(Float.valueOf(str).floatValue() / 1048576.0f).doubleValue());
                            }
                            try {
                                fileReader.close();
                            } catch (IOException unused) {
                            }
                            bufferedReader.close();
                        } catch (Exception e4) {
                            e3 = e4;
                            C16489af.m112968b("SameDiTool", e3.getMessage(), e3);
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (bufferedReader != 0) {
                                bufferedReader.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            C16489af.m112968b("SameDiTool", th.getMessage(), th);
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (bufferedReader != 0) {
                                bufferedReader.close();
                            }
                        }
                    } catch (Exception e5) {
                        e3 = e5;
                        bufferedReader = 0;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = 0;
                    }
                } catch (Throwable th4) {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (bufferedReader == 0) {
                        throw th4;
                    }
                    try {
                        bufferedReader.close();
                        throw th4;
                    } catch (IOException e6) {
                        e6.printStackTrace();
                        throw th4;
                    }
                }
            } catch (Exception e7) {
                fileReader = null;
                e3 = e7;
                bufferedReader = 0;
            } catch (Throwable th5) {
                fileReader = null;
                th = th5;
                bufferedReader = 0;
            }
        } catch (IOException e8) {
            e8.printStackTrace();
        }
        return f123501w + "GB";
    }

    /* JADX INFO: renamed from: p */
    public static void m112921p(Context context) {
        try {
            C16508f.m113130a(context);
            m112934w();
            m112901f(context);
            m112923q(context);
            m112925r(context);
            m112927s(context);
            m112905h();
            m112936x();
            m112929t(context);
            m112938y();
            C16393a.f123054B = false;
            C16393a.f123102z = C16494ak.m113038a("android.permission.ACCESS_NETWORK_STATE", context);
            m112931u(context);
            m112889D();
            C16508f.m113138e();
            try {
                C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.ab.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C16300c.m111874a();
                        } catch (Exception e3) {
                            C16489af.m112967b("SameDiTool", e3.getMessage());
                        }
                    }
                });
            } catch (Throwable th) {
                C16489af.m112967b("SameDiTool", th.getMessage());
            }
        } catch (Throwable th2) {
            C16489af.m112967b("SameDiTool", th2.getMessage());
        }
    }

    /* JADX INFO: renamed from: q */
    public static int m112922q() {
        try {
            if (!C16491ah.a.f123532a.m112988a("v_a_d_p", false)) {
                return 0;
            }
            if (C16494ak.m113073h()) {
                f123488j = 1;
            } else if (C16494ak.m113076i()) {
                f123488j = 2;
            } else {
                f123488j = 0;
            }
        } catch (Exception e3) {
            f123488j = 0;
            C16489af.m112967b("SameDiTool", e3.getMessage());
        }
        return f123488j;
    }

    /* JADX INFO: renamed from: q */
    public static String m112923q(Context context) {
        if (context == null) {
            return f123478A;
        }
        try {
            if (!TextUtils.isEmpty(f123478A)) {
                return f123478A;
            }
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            f123478A = str;
            return str;
        } catch (Exception e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m112924r() {
        try {
            if (C16494ak.m113073h()) {
                return 1;
            }
            return C16494ak.m113076i() ? 2 : 0;
        } catch (Exception e3) {
            C16489af.m112967b("SameDiTool", e3.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: r */
    public static int m112925r(Context context) {
        if (context == null) {
            return f123504z;
        }
        int i3 = f123504z;
        if (i3 != 0) {
            return i3;
        }
        try {
            int i4 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            f123504z = i4;
            return i4;
        } catch (Exception e3) {
            e3.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: s */
    public static int m112926s() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: s */
    public static int m112927s(Context context) {
        Configuration configuration;
        return (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null || configuration.orientation != 2) ? 1 : 2;
    }

    /* JADX INFO: renamed from: t */
    public static int m112928t() {
        return f123503y;
    }

    /* JADX INFO: renamed from: t */
    public static String m112929t(Context context) {
        Locale locale;
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(f123489k)) {
            if (context == null) {
                return "en-US";
            }
            try {
                if (context.getResources() == null || context.getResources().getConfiguration() == null || (locale = context.getResources().getConfiguration().locale) == null) {
                    return "en-US";
                }
                String languageTag = locale.toLanguageTag();
                f123489k = languageTag;
                return languageTag;
            } catch (Throwable th) {
                C16489af.m112964a("SameDiTool", th.getMessage());
                f123489k = "en-US";
            }
        }
        return f123489k;
    }

    /* JADX INFO: renamed from: u */
    public static int m112930u() {
        if (f123480C == 0) {
            f123480C = C16494ak.m113063e();
        }
        return f123480C;
    }

    /* JADX INFO: renamed from: u */
    public static int m112931u(Context context) {
        if (context == null) {
            return f123498t;
        }
        if (f123498t == 0) {
            try {
                f123498t = context.getApplicationInfo().targetSdkVersion;
            } catch (Exception e3) {
                C16489af.m112967b("SameDiTool", e3.getMessage());
            }
        }
        return f123498t;
    }

    /* JADX INFO: renamed from: v */
    public static int m112932v() {
        return f123490l;
    }

    /* JADX INFO: renamed from: v */
    public static int m112933v(Context context) {
        if (f123485g == -1) {
            f123485g = C16494ak.m113056c(context, "com.tencent.mm") ? 1 : 0;
        }
        return f123485g;
    }

    /* JADX INFO: renamed from: w */
    public static String m112934w() {
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return "";
        }
        if (TextUtils.isEmpty(f123494p)) {
            f123494p = m112926s() + "";
        }
        return f123494p;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m112935w(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    /* JADX INFO: renamed from: x */
    public static String m112936x() {
        return !C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA) ? "" : Build.BRAND;
    }

    /* JADX INFO: renamed from: y */
    public static String m112938y() {
        try {
            if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_OTHER)) {
                return "";
            }
            if (TextUtils.isEmpty(f123499u)) {
                new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.ab.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            String unused = C16485ab.f123499u = TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }).start();
                return f123499u;
            }
        } catch (Throwable th) {
            C16489af.m112968b("SameDiTool", th.getMessage(), th);
        }
        return f123499u;
    }

    /* JADX INFO: renamed from: y */
    private static void m112939y(final Context context) {
        try {
            new Thread(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.ab.2
                @Override // java.lang.Runnable
                public final void run() {
                    String defaultUserAgent;
                    try {
                        defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                    } catch (Throwable unused) {
                        defaultUserAgent = null;
                    }
                    try {
                        if (TextUtils.isEmpty(defaultUserAgent) || defaultUserAgent.equals(C16485ab.f123502x)) {
                            return;
                        }
                        String unused2 = C16485ab.f123502x = defaultUserAgent;
                        C16485ab.m112941z(context);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }).start();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: z */
    public static int m112940z() {
        if (f123487i == -1) {
            f123487i = C16494ak.m113068f() ? 1 : 0;
        }
        return f123487i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static void m112941z(Context context) {
        try {
            C16497an.m113094b(context, "mbridge_ua", f123502x);
        } catch (Throwable th) {
            C16489af.m112968b("SameDiTool", th.getMessage(), th);
        }
    }
}
