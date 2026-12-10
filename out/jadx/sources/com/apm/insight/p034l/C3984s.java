package com.apm.insight.p034l;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;

/* JADX INFO: renamed from: com.apm.insight.l.s */
/* JADX INFO: loaded from: classes13.dex */
public class C3984s {

    /* JADX INFO: renamed from: a */
    private static final CharSequence f52267a = "sony";

    /* JADX INFO: renamed from: b */
    private static final CharSequence f52268b = "amigo";

    /* JADX INFO: renamed from: c */
    private static final CharSequence f52269c = "funtouch";

    /* JADX INFO: renamed from: a */
    public static String m45057a() {
        if (C3969d.m44919c()) {
            return m45067j();
        }
        if (C3969d.m44921d()) {
            return m45069l();
        }
        if (m45070m()) {
            return m45071n();
        }
        String strM45068k = m45068k();
        if (!TextUtils.isEmpty(strM45068k)) {
            return strM45068k;
        }
        if (m45062e()) {
            return m45061d();
        }
        if (m45063f()) {
            return m45064g();
        }
        if (m45060c()) {
            return m45059b();
        }
        String strM45065h = m45065h();
        return !TextUtils.isEmpty(strM45065h) ? strM45065h : Build.DISPLAY;
    }

    /* JADX INFO: renamed from: a */
    private static String m45058a(String str) {
        String line = "";
        BufferedReader bufferedReader = null;
        try {
            Process processExec = Runtime.getRuntime().exec("getprop " + str);
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
            try {
                line = bufferedReader2.readLine();
                processExec.destroy();
                C3975j.m44967a(bufferedReader2);
                return line;
            } catch (Throwable unused) {
                bufferedReader = bufferedReader2;
                C3975j.m44967a(bufferedReader);
                return line;
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m45059b() {
        return m45058a("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m45060c() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    /* JADX INFO: renamed from: d */
    public static String m45061d() {
        return m45058a("ro.vivo.os.build.display.id") + "_" + m45058a("ro.vivo.product.version");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m45062e() {
        String strM45058a = m45058a("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(strM45058a) && strM45058a.toLowerCase(Locale.getDefault()).contains(f52269c);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m45063f() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase(Locale.getDefault()).contains(f52268b);
    }

    /* JADX INFO: renamed from: g */
    public static String m45064g() {
        return Build.DISPLAY + "_" + m45058a("ro.gn.sv.version");
    }

    /* JADX INFO: renamed from: h */
    public static String m45065h() {
        if (!m45066i()) {
            return "";
        }
        return "eui_" + m45058a("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m45066i() {
        return !TextUtils.isEmpty(m45058a("ro.letv.release.version"));
    }

    /* JADX INFO: renamed from: j */
    public static String m45067j() {
        if (!C3969d.m44919c()) {
            return "";
        }
        return "miui_" + m45058a("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    /* JADX INFO: renamed from: k */
    public static String m45068k() {
        String strM44914a = C3969d.m44914a();
        if (strM44914a == null || !strM44914a.toLowerCase(Locale.getDefault()).contains("emotionui")) {
            return "";
        }
        return strM44914a + "_" + Build.DISPLAY;
    }

    /* JADX INFO: renamed from: l */
    public static String m45069l() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase(Locale.getDefault()).contains("flyme")) ? "" : str;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m45070m() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase(Locale.getDefault()).contains("oppo");
    }

    /* JADX INFO: renamed from: n */
    public static String m45071n() {
        if (!m45070m()) {
            return "";
        }
        return "coloros_" + m45058a("ro.build.version.opporom") + "_" + Build.DISPLAY;
    }
}
