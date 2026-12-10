package com.pgl.ssdk;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.pgl.ssdk.ces.C18316a;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.pgl.ssdk.s */
/* JADX INFO: loaded from: classes13.dex */
public class C18337s {

    /* JADX INFO: renamed from: a */
    private static String f130538a;

    /* JADX INFO: renamed from: b */
    private static long[][] f130539b;

    /* JADX INFO: renamed from: c */
    private static String f130540c;

    /* JADX INFO: renamed from: com.pgl.ssdk.s$a */
    /* JADX INFO: loaded from: classes3.dex */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(C18337s.f130540c)) {
                String unused = C18337s.f130540c = C18337s.m119316b();
                C18301L.m119231b(C18340v.m119335b(), "romtype", C18337s.f130540c);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m119314a(Context context) {
        String str = f130538a;
        if (str != null) {
            return str;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            f130538a = Settings.Global.getString(context.getContentResolver(), "boot_count");
        } else {
            f130538a = "lowapi";
        }
        return f130538a;
    }

    /* JADX INFO: renamed from: b */
    static String m119316b() {
        if (m119317b("com.samsung.android.knox.SemPersonaManager") || m119317b("com.samsung.android.knoxguard.KnoxGuardManager")) {
            return "samsung";
        }
        if (m119317b("androidhnext.Manifest") || m119317b("androidhnext.R")) {
            return "honor";
        }
        if (m119317b("androidhwext.Manifest") || m119317b("androidhwext.R")) {
            return "huawei";
        }
        if (m119317b("oppo.Manifest") || m119317b("oppo.R") || m119317b("oplus.Manifest") || m119317b("oplus.R") || m119317b("com.oneplus.Manifest") || m119317b("com.oneplus.R")) {
            return "oppo";
        }
        if (m119317b("vivo.Manifest") || m119317b("vivo.R")) {
            return "vivo";
        }
        if (m119317b("miui.Manifest") || m119317b("miui.R") || m119317b("miui.os.Build")) {
            return "xiaomi";
        }
        if (m119317b("lineageos.platform.Manifest") || m119317b("lineageos.platform.R")) {
            return "lineage";
        }
        if (m119320c("/system/framework/com.motorola.motosignature.jar")) {
            return "moto";
        }
        return (m119320c("/system/framework/transsion-framework.jar") || m119320c("/system/framework/transsion-services.jar")) ? "transsion" : "other";
    }

    /* JADX INFO: renamed from: b */
    private static boolean m119317b(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONArray[] m119318b(Context context) {
        if (f130539b == null) {
            f130539b = (long[][]) C18316a.meta(157, context, null);
        }
        long[][] jArr = f130539b;
        if (jArr == null || jArr.length != 2) {
            f130539b = null;
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long[][] jArr2 = f130539b;
        long[] jArr3 = jArr2[0];
        long[] jArr4 = jArr2[1];
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (int i3 = 0; i3 < jArr3.length; i3++) {
            try {
                jSONArray.put(i3, jCurrentTimeMillis - jArr3[i3]);
                jSONArray2.put(i3, jCurrentTimeMillis - jArr4[i3]);
            } catch (JSONException unused) {
            }
        }
        return new JSONArray[]{jSONArray, jSONArray2};
    }

    /* JADX INFO: renamed from: c */
    public static String m119319c() {
        if (!TextUtils.isEmpty(f130540c)) {
            return f130540c;
        }
        String strM119230a = C18301L.m119230a(C18340v.m119335b(), "romtype", null);
        f130540c = strM119230a;
        if (!TextUtils.isEmpty(strM119230a)) {
            return f130540c;
        }
        AbstractC18315c.m119253a(new a());
        return "";
    }

    /* JADX INFO: renamed from: c */
    private static boolean m119320c(String str) {
        try {
            return new File(str).exists();
        } catch (Throwable unused) {
            return false;
        }
    }
}
