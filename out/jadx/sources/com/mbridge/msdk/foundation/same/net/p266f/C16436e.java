package com.mbridge.msdk.foundation.same.net.p266f;

import android.text.TextUtils;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.same.net.p263c.C16424a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.f.e */
/* JADX INFO: loaded from: classes10.dex */
public final class C16436e {

    /* JADX INFO: renamed from: a */
    public static String f123296a = "h";

    /* JADX INFO: renamed from: b */
    public static String f123297b = "i";

    /* JADX INFO: renamed from: c */
    public static String f123298c = "coppa";

    /* JADX INFO: renamed from: d */
    public static String f123299d = "d";

    /* JADX INFO: renamed from: e */
    public static String f123300e = "e";

    /* JADX INFO: renamed from: f */
    public static String f123301f = "a";

    /* JADX INFO: renamed from: g */
    public static String f123302g = "f";

    /* JADX INFO: renamed from: h */
    public static String f123303h = "g";

    /* JADX INFO: renamed from: i */
    private static final String f123304i = "e";

    /* JADX INFO: renamed from: j */
    private Map<String, C16424a> f123305j = new LinkedHashMap();

    /* JADX INFO: renamed from: k */
    private Map<String, String> f123306k = new LinkedHashMap();

    public C16436e() {
    }

    public C16436e(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m112603a(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m112601a() {
        return this.f123306k;
    }

    /* JADX INFO: renamed from: a */
    public final void m112602a(String str) {
        this.f123306k.remove(str);
        this.f123305j.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m112603a(String str, String str2) {
        if (str2 == null) {
            C16489af.m112967b(f123304i, "add() value is null!");
        }
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        this.f123306k.put(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public final String m112604b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : this.f123306k.entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode(entry.getKey(), C16907C.UTF8_NAME));
                sb.append(C14170v8.i.f104242b);
                sb.append(URLEncoder.encode(entry.getValue(), C16907C.UTF8_NAME));
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m112605c() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : this.f123306k.entrySet()) {
                jSONObject.put(URLEncoder.encode(entry.getKey(), C16907C.UTF8_NAME), URLEncoder.encode(entry.getValue(), C16907C.UTF8_NAME));
            }
            for (Map.Entry<String, C16424a> entry2 : this.f123305j.entrySet()) {
                jSONObject.put(URLEncoder.encode(entry2.getKey(), C16907C.UTF8_NAME), URLEncoder.encode("FILE_NAME_" + entry2.getValue().m112567a().getName(), C16907C.UTF8_NAME));
            }
        } catch (UnsupportedEncodingException unused) {
        } catch (JSONException e3) {
            C16489af.m112967b(f123304i, e3.getMessage());
        }
        return jSONObject;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(28);
        try {
            for (Map.Entry<String, String> entry : this.f123306k.entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode(entry.getKey(), C16907C.UTF8_NAME));
                sb.append(C13832nb.f102278T);
                sb.append(URLEncoder.encode(entry.getValue(), C16907C.UTF8_NAME));
            }
            for (Map.Entry<String, C16424a> entry2 : this.f123305j.entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode(entry2.getKey(), C16907C.UTF8_NAME));
                sb.append(C13832nb.f102278T);
                sb.append(URLEncoder.encode("FILE_NAME_" + entry2.getValue().m112567a().getName(), C16907C.UTF8_NAME));
            }
        } catch (UnsupportedEncodingException e3) {
            C16489af.m112967b(f123304i, e3.getMessage());
        }
        return sb.toString();
    }
}
