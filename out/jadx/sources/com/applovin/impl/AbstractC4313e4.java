package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.json.C13977r8;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.e4 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4313e4 {

    /* JADX INFO: renamed from: a */
    private static final int[] f54098a = {7, 4, 2, 1, 11};

    /* JADX INFO: renamed from: b */
    private static final int[] f54099b = {5, 6, 12, 10, 3, 9, 8, 14};

    /* JADX INFO: renamed from: c */
    private static final int[] f54100c = {15, 13};

    /* JADX INFO: renamed from: d */
    private static final int[] f54101d = {20};

    /* JADX INFO: renamed from: a */
    public static String m47456a(C5018j c5018j) {
        return m47458a((String) c5018j.m52027a(C5097sj.f59047s0), ((Boolean) c5018j.m52027a(C5097sj.f58978j3)).booleanValue() ? "5.0/ad" : "4.0/ad", c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static String m47457a(String str, C5018j c5018j) {
        return m47458a((String) c5018j.m52027a(C5097sj.f59063u0), str, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static String m47458a(String str, String str2, C5018j c5018j) {
        if (str == null || str.length() < 4) {
            throw new IllegalArgumentException("Invalid domain specified");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("No endpoint specified");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        return str + str2;
    }

    /* JADX INFO: renamed from: a */
    public static void m47459a(int i3, C5018j c5018j) {
        if (i3 == 401) {
            C5030n.m52223h("AppLovinSdk", "SDK key \"" + c5018j.m52043a0() + "\" is rejected by AppLovin. Please make sure the SDK key is correct.");
            return;
        }
        if (i3 == 418) {
            c5018j.m52061g0().m52658a(C5097sj.f58942f, Boolean.TRUE);
            c5018j.m52061g0().m52664e();
        } else if (i3 >= 400 && i3 < 500) {
            if (((Boolean) c5018j.m52027a(C5097sj.f58958h)).booleanValue()) {
                c5018j.m52013Q0();
            }
        } else if (i3 == -1 && ((Boolean) c5018j.m52027a(C5097sj.f58958h)).booleanValue()) {
            c5018j.m52013Q0();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47460a(JSONObject jSONObject, C5018j c5018j) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "filesystem_values", (JSONObject) null);
        if (jSONObject2 != null) {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(C5018j.m51984m()).edit();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object object = JsonUtils.getObject(jSONObject2, next, null);
                if (object != null) {
                    C5208vj.m53200a(next, object, (SharedPreferences) null, editorEdit);
                }
            }
            editorEdit.apply();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47461a(JSONObject jSONObject, boolean z2, C5018j c5018j) {
        c5018j.m52079q().m51925a(jSONObject, z2);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m47462a(int i3, int[] iArr) {
        for (int i4 : iArr) {
            if (i4 == i3) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m47463a(Context context) {
        if (context.getSystemService("connectivity") == null) {
            return true;
        }
        NetworkInfo networkInfoM47465b = m47465b(context);
        if (networkInfoM47465b != null) {
            return networkInfoM47465b.isConnected();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m47464a(InputStream inputStream, C5018j c5018j) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[((Integer) c5018j.m52027a(C5097sj.f58923c3)).intValue()];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static NetworkInfo m47465b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m47466b(C5018j c5018j) {
        return m47458a((String) c5018j.m52027a(C5097sj.f59039r0), ((Boolean) c5018j.m52027a(C5097sj.f58978j3)).booleanValue() ? "5.0/ad" : "4.0/ad", c5018j);
    }

    /* JADX INFO: renamed from: b */
    public static String m47467b(String str, C5018j c5018j) {
        return m47458a((String) c5018j.m52027a(C5097sj.f59055t0), str, c5018j);
    }

    /* JADX INFO: renamed from: b */
    public static void m47468b(JSONObject jSONObject, C5018j c5018j) {
        String string = JsonUtils.getString(jSONObject, "persisted_data", null);
        if (StringUtils.isValidString(string)) {
            c5018j.m52047b(C5171uj.f59639H, string);
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52231d("ConnectionUtils", "Updated persisted data");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static Map m47469c(C5018j c5018j) {
        HashMap map = new HashMap();
        String str = (String) c5018j.m52027a(C5097sj.f58982k);
        if (StringUtils.isValidString(str)) {
            map.put("device_token", str);
        } else if (!((Boolean) c5018j.m52027a(C5097sj.f58910a5)).booleanValue()) {
            map.put("api_key", c5018j.m52043a0());
        }
        map.putAll(AbstractC5325yp.m54216a(c5018j.m52092x().m52151e()));
        return map;
    }

    /* JADX INFO: renamed from: c */
    public static void m47470c(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        try {
            if (jSONObject.has("settings")) {
                C5134tj c5134tjM52061g0 = c5018j.m52061g0();
                if (jSONObject.isNull("settings")) {
                    return;
                }
                c5134tjM52061g0.m52659a(jSONObject.getJSONObject("settings"));
                c5134tjM52061g0.m52664e();
            }
        } catch (JSONException e3) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("ConnectionUtils", "Unable to parse settings out of API response", e3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m47471d(C5018j c5018j) {
        return m47458a((String) c5018j.m52027a(C5097sj.f59047s0), "4.0/ad", c5018j);
    }

    /* JADX INFO: renamed from: e */
    public static String m47472e(C5018j c5018j) {
        return m47458a((String) c5018j.m52027a(C5097sj.f59039r0), "4.0/ad", c5018j);
    }

    /* JADX INFO: renamed from: f */
    public static Long m47473f(C5018j c5018j) {
        C4276d4.d dVarM47074a = c5018j.m52085t().m47074a();
        if (dVarM47074a == null) {
            return null;
        }
        double dM54256c = AbstractC5325yp.m54256c(dVarM47074a.m47085b());
        double dM54264d = AbstractC5325yp.m54264d(dVarM47074a.m47083a());
        if (dM54264d == 0.0d) {
            return null;
        }
        return Long.valueOf((long) (dM54256c / dM54264d));
    }

    /* JADX INFO: renamed from: g */
    public static String m47474g(C5018j c5018j) {
        NetworkInfo networkInfoM47465b = m47465b(C5018j.m51984m());
        if (networkInfoM47465b == null) {
            return "unknown";
        }
        int type = networkInfoM47465b.getType();
        int subtype = networkInfoM47465b.getSubtype();
        if (type == 1) {
            return C13977r8.f102826b;
        }
        if (type != 0) {
            return "unknown";
        }
        if (m47462a(subtype, f54098a)) {
            return "2g";
        }
        if (m47462a(subtype, f54099b)) {
            return C13977r8.f102825a;
        }
        if (m47462a(subtype, f54100c)) {
            return "4g";
        }
        return m47462a(subtype, f54101d) ? "5g" : "mobile";
    }
}
