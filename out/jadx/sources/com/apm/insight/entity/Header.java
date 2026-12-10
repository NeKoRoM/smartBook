package com.apm.insight.entity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3969d;
import com.apm.insight.p034l.C3980o;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.p034l.C3984s;
import com.apm.insight.runtime.C4029s;
import com.json.C12918ad;
import com.json.C14107tj;
import com.json.C14170v8;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public final class Header {

    /* JADX INFO: renamed from: a */
    private static final String[] f52031a = {"version_code", "manifest_version_code", C14107tj.SESSION_HISTORY_KEY_AD_ID, "update_version_code"};

    /* JADX INFO: renamed from: d */
    private static String f52032d = null;

    /* JADX INFO: renamed from: e */
    private static int f52033e = -1;

    /* JADX INFO: renamed from: f */
    private static int f52034f = -1;

    /* JADX INFO: renamed from: b */
    private Context f52035b;

    /* JADX INFO: renamed from: c */
    private JSONObject f52036c = new JSONObject();

    public Header(Context context) {
        this.f52035b = context;
    }

    /* JADX INFO: renamed from: a */
    public static Header m44555a(Context context) {
        Header header = new Header(context);
        header.m44565e(header.m44578f());
        return header;
    }

    /* JADX INFO: renamed from: a */
    public static Header m44556a(Context context, long j3) {
        Header headerM44555a;
        C4029s c4029sM45427a = C4029s.m45427a();
        if (j3 == 0) {
            j3 = System.currentTimeMillis();
        }
        JSONObject jSONObjectM45437a = c4029sM45427a.m45437a(j3);
        if (jSONObjectM45437a == null || jSONObjectM45437a.length() == 0) {
            headerM44555a = m44555a(C3944i.m44756g());
            headerM44555a.m44575c();
            try {
                headerM44555a.m44578f().put("errHeader", 1);
            } catch (Throwable unused) {
            }
        } else {
            headerM44555a = new Header(C3944i.m44756g());
        }
        m44560b(headerM44555a);
        headerM44555a.m44574a(jSONObjectM45437a);
        return headerM44555a;
    }

    /* JADX INFO: renamed from: a */
    public static Header m44557a(Header header) {
        addRuntimeHeader(header.m44578f());
        return header;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44558a() {
        if (f52033e == -1) {
            f52033e = m44567g().contains("64") ? 1 : 0;
        }
        return f52033e == 1;
    }

    @Keep
    public static void addOtherHeader(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        m44570h(jSONObject);
        m44566f(jSONObject);
        m44568g(jSONObject);
        try {
            jSONObject.put(C12918ad.f95495y, C14170v8.f103965d);
            jSONObject.put("device_id", C3944i.m44749c().m45455a());
            jSONObject.put(CommonUrlParts.OS_VERSION, m44569h());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            String str = Build.MODEL;
            String str2 = Build.BRAND;
            if (str == null) {
                str = str2;
            } else if (str2 != null && !str.contains(str2)) {
                str = str2 + ' ' + str;
            }
            jSONObject.put("device_model", str);
            jSONObject.put("device_brand", str2);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("cpu_abi", m44567g());
            Context contextM44756g = C3944i.m44756g();
            String packageName = contextM44756g.getPackageName();
            jSONObject.put("package", packageName);
            PackageInfo packageInfo = contextM44756g.getPackageManager().getPackageInfo(packageName, 0);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null) {
                int i3 = applicationInfo.labelRes;
                jSONObject.put("display_name", i3 > 0 ? contextM44756g.getString(i3) : contextM44756g.getPackageManager().getApplicationLabel(packageInfo.applicationInfo));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        C3929d.m44631a(jSONObject);
    }

    public static void addRuntimeHeader(JSONObject jSONObject) {
        m44571i(jSONObject);
        m44572j(jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public static Header m44559b(Context context) {
        Header headerM44555a = m44555a(context);
        m44557a(headerM44555a);
        m44560b(headerM44555a);
        headerM44555a.m44575c();
        headerM44555a.m44576d();
        headerM44555a.m44577e();
        return headerM44555a;
    }

    /* JADX INFO: renamed from: b */
    public static void m44560b(Header header) {
        if (header == null) {
            return;
        }
        addOtherHeader(header.m44578f());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m44561b() {
        if (f52034f == -1) {
            f52034f = m44567g().contains("86") ? 1 : 0;
        }
        return f52034f == 1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m44562b(JSONObject jSONObject) {
        return jSONObject.optInt("unauthentic_version", 0) == 1;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m44563c(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0 || (jSONObject.opt("app_version") == null && jSONObject.opt("version_name") == null) || jSONObject.opt("version_code") == null || jSONObject.opt("update_version_code") == null;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m44564d(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            String strOptString = jSONObject.optString(C14107tj.SESSION_HISTORY_KEY_AD_ID);
            if (TextUtils.isEmpty(strOptString)) {
                return true;
            }
            try {
                return Integer.parseInt(strOptString) <= 0;
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: e */
    private void m44565e(JSONObject jSONObject) {
        try {
            jSONObject.put("sdk_version", 1030842);
            jSONObject.put("sdk_version_name", "1.3.8.nourl-alpha.22");
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m44566f(JSONObject jSONObject) {
        String str;
        try {
            DisplayMetrics displayMetrics = C3944i.m44756g().getResources().getDisplayMetrics();
            int i3 = displayMetrics.densityDpi;
            if (i3 == 120) {
                str = "ldpi";
            } else if (i3 != 240) {
                str = i3 != 320 ? "mdpi" : "xhdpi";
            } else {
                str = "hdpi";
            }
            jSONObject.put("density_dpi", i3);
            jSONObject.put("display_density", str);
            jSONObject.put("resolution", displayMetrics.heightPixels + "x" + displayMetrics.widthPixels);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    private static String m44567g() {
        if (f52032d == null) {
            try {
                StringBuilder sb = new StringBuilder();
                if (Build.SUPPORTED_ABIS.length > 0) {
                    int i3 = 0;
                    while (true) {
                        String[] strArr = Build.SUPPORTED_ABIS;
                        if (i3 >= strArr.length) {
                            break;
                        }
                        sb.append(strArr[i3]);
                        if (i3 != strArr.length - 1) {
                            sb.append(", ");
                        }
                        i3++;
                    }
                } else {
                    sb = new StringBuilder(Build.CPU_ABI);
                }
                if (TextUtils.isEmpty(sb.toString())) {
                    f52032d = "unknown";
                }
                f52032d = sb.toString();
            } catch (Exception e3) {
                C3981p.m45048b((Throwable) e3);
                f52032d = "unknown";
            }
        }
        return f52032d;
    }

    /* JADX INFO: renamed from: g */
    private static void m44568g(JSONObject jSONObject) {
        try {
            String language = C3944i.m44756g().getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put("language", language);
            }
            int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
            if (rawOffset < -12) {
                rawOffset = -12;
            }
            if (rawOffset > 12) {
                rawOffset = 12;
            }
            jSONObject.put("timezone", rawOffset);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    private static String m44569h() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(".")) {
            return str;
        }
        return str + ".0";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:3:0x0005, B:6:0x000d, B:16:0x0035, B:18:0x0040, B:19:0x0049, B:7:0x0011, B:10:0x001a, B:12:0x0024, B:13:0x0029, B:15:0x002f), top: B:22:0x0005 }] */
    /* JADX INFO: renamed from: h */
    private static void m44570h(JSONObject jSONObject) {
        String str;
        StringBuilder sb = new StringBuilder();
        try {
            if (C3969d.m44919c()) {
                str = "MIUI-";
            } else {
                if (!C3969d.m44921d()) {
                    String strM44914a = C3969d.m44914a();
                    if (C3969d.m44915a(strM44914a)) {
                        sb.append("EMUI-");
                    }
                    if (!TextUtils.isEmpty(strM44914a)) {
                        sb.append(strM44914a);
                        str = "-";
                    }
                    sb.append(Build.VERSION.INCREMENTAL);
                    if (sb.length() > 0) {
                        jSONObject.put("rom", sb.toString());
                    }
                    jSONObject.put("rom_version", C3984s.m45057a());
                }
                str = "FLYME-";
            }
            sb.append(str);
            sb.append(Build.VERSION.INCREMENTAL);
            if (sb.length() > 0) {
                jSONObject.put("rom", sb.toString());
            }
            jSONObject.put("rom_version", C3984s.m45057a());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m44571i(JSONObject jSONObject) {
        try {
            jSONObject.put("access", C3980o.m45037a(C3944i.m44756g()));
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    private static void m44572j(JSONObject jSONObject) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) C3944i.m44756g().getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!TextUtils.isEmpty(networkOperatorName)) {
                    jSONObject.put(C12918ad.f95496y0, networkOperatorName);
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator)) {
                    return;
                }
                jSONObject.put("mcc_mnc", networkOperator);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m44573a(@Nullable Map<String, Object> map) {
        try {
            if (map == null) {
                return this.f52036c;
            }
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (!this.f52036c.has(entry.getKey())) {
                    this.f52036c.put(entry.getKey(), entry.getValue());
                }
            }
            for (String str : f52031a) {
                if (map.containsKey(str)) {
                    try {
                        this.f52036c.put(str, Integer.parseInt(String.valueOf(map.get(str))));
                    } catch (Throwable unused) {
                        this.f52036c.put(str, map.get(str));
                    }
                }
            }
            if (map.containsKey("version_code") && !map.containsKey("manifest_version_code")) {
                try {
                    this.f52036c.put("manifest_version_code", Integer.parseInt(String.valueOf(map.get("version_code"))));
                } catch (Throwable unused2) {
                }
            }
            if (map.containsKey("iid")) {
                this.f52036c.put("udid", map.get("iid"));
                this.f52036c.remove("iid");
            }
            if (map.containsKey("version_name")) {
                this.f52036c.put("app_version", map.get("version_name"));
                this.f52036c.remove("version_name");
            }
        } catch (Throwable unused3) {
        }
        return this.f52036c;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m44574a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return this.f52036c;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                this.f52036c.put(next, jSONObject.opt(next));
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        return this.f52036c;
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m44575c() {
        return m44573a(C3944i.m44736a().m45317a());
    }

    /* JADX INFO: renamed from: d */
    public JSONObject m44576d() {
        try {
            this.f52036c.put("device_id", C3944i.m44749c().m45455a());
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return this.f52036c;
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m44577e() {
        try {
            long jM45322f = C3944i.m44736a().m45322f();
            if (jM45322f > 0) {
                this.f52036c.put("user_id", jM45322f);
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return this.f52036c;
    }

    /* JADX INFO: renamed from: f */
    public JSONObject m44578f() {
        return this.f52036c;
    }
}
