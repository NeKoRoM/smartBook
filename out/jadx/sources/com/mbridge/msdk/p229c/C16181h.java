package com.mbridge.msdk.p229c;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.foundation.tools.C16524v;
import com.mbridge.msdk.foundation.tools.FastKV;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.c.h */
/* JADX INFO: loaded from: classes4.dex */
public class C16181h {

    /* JADX INFO: renamed from: a */
    public static final String f121887a = "h";

    /* JADX INFO: renamed from: b */
    private static volatile C16181h f121888b;

    /* JADX INFO: renamed from: c */
    private static volatile C16180g f121889c;

    /* JADX INFO: renamed from: d */
    private static HashMap<String, C16184k> f121890d = new HashMap<>();

    private C16181h() {
    }

    /* JADX INFO: renamed from: a */
    public static C16181h m111482a() {
        if (f121888b == null) {
            synchronized (C16181h.class) {
                try {
                    if (f121888b == null) {
                        f121888b = new C16181h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f121888b;
    }

    /* JADX INFO: renamed from: a */
    public static void m111483a(Context context, String str) {
        FastKV fastKVBuild;
        C16316d.m112031a();
        Map<String, Object> all = null;
        try {
            fastKVBuild = new FastKV.Builder(C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG), "mbridge").build();
        } catch (Exception unused) {
            fastKVBuild = null;
        }
        if (fastKVBuild == null) {
            try {
                Map<String, ?> all2 = context.getSharedPreferences("mbridge", 0).getAll();
                for (String str2 : all2.keySet()) {
                    if (str2.startsWith(str + "_")) {
                        f121890d.put(str2, C16184k.m111522g((String) all2.get(str2)));
                    }
                }
                return;
            } catch (Exception e3) {
                e3.printStackTrace();
                return;
            }
        }
        try {
            all = fastKVBuild.getAll();
        } catch (Exception unused2) {
        }
        if (all != null) {
            try {
                for (String str3 : all.keySet()) {
                    if (str3.startsWith(str + "_")) {
                        f121890d.put(str3, C16184k.m111522g((String) all.get(str3)));
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private C16184k m111484i(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = C16315c.m112030m().m111997k();
        }
        String str3 = str + "_" + str2;
        if (f121890d.containsKey(str3)) {
            return f121890d.get(str3);
        }
        C16184k c16184kM111522g = null;
        try {
            c16184kM111522g = C16184k.m111522g(C16303a.m111877a().m111880a(str3));
            f121890d.put(str3, c16184kM111522g);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return c16184kM111522g;
    }

    /* JADX INFO: renamed from: a */
    public final C16180g m111485a(String str) {
        C16180g c16180gM111490b;
        try {
            return (TextUtils.isEmpty(str) || (c16180gM111490b = m111490b(str)) == null) ? C16182i.m111503a() : c16180gM111490b;
        } catch (Exception unused) {
            return C16182i.m111503a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16184k m111486a(String str, String str2) {
        C16184k c16184kM111484i = m111484i(str, str2);
        return c16184kM111484i == null ? C16184k.m111523y() : c16184kM111484i;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m111487a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return jSONObject2;
        }
        if (jSONObject2 != null && jSONObject2.length() != 0) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    if ("unitSetting".equals(next) && jSONObject.has("unitSetting")) {
                        JSONArray jSONArray = jSONObject.getJSONArray("unitSetting");
                        jSONArray.put(0, m111487a((JSONObject) jSONArray.get(0), (JSONObject) jSONObject2.getJSONArray("unitSetting").get(0)));
                        jSONObject.put(next, jSONArray);
                    } else {
                        jSONObject.put(next, jSONObject2.opt(next));
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final void m111488a(String str, String str2, String str3) {
        String str4 = str + "_" + str2;
        C16303a.m111877a().m111882a(str4, str3);
        f121890d.put(str4, C16184k.m111522g(str3));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m111489a(String str, int i3, String str2) {
        try {
            Context contextM111984c = C16315c.m112030m().m111984c();
            String str3 = str + "_" + i3 + "_" + str2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j3 = 0;
            long jLongValue = ((Long) C16497an.m113093a(contextM111984c, str3, 0L)).longValue();
            C16180g c16180gM111490b = m111490b(str);
            if (c16180gM111490b == null) {
                m111482a();
                c16180gM111490b = C16182i.m111503a();
            } else {
                j3 = jLongValue;
            }
            if (j3 + (c16180gM111490b.m111318ao() * 1000) > jCurrentTimeMillis) {
                return false;
            }
            C16497an.m113094b(contextM111984c, str3, Long.valueOf(jCurrentTimeMillis));
            return true;
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C16180g m111490b(String str) {
        if (f121889c == null) {
            try {
                String strM111880a = C16303a.m111877a().m111880a(str);
                if (!TextUtils.isEmpty(strM111880a)) {
                    JSONObject jSONObject = new JSONObject(strM111880a);
                    if (jSONObject.has(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                        jSONObject.remove(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
                    }
                    if (jSONObject.has("c")) {
                        jSONObject.remove("c");
                    }
                    f121889c = C16180g.m111480e(jSONObject.toString());
                    if (f121889c != null) {
                        f121889c.m111303aL();
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return f121889c;
    }

    /* JADX INFO: renamed from: b */
    public final C16184k m111491b(String str, String str2) {
        return m111484i(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public final C16184k m111492c(String str, String str2) {
        C16184k c16184kM111494d = m111494d(str, str2);
        return c16184kM111494d == null ? C16184k.m111523y() : c16184kM111494d;
    }

    /* JADX INFO: renamed from: c */
    public final String m111493c(String str) {
        return C16303a.m111877a().m111880a("ivreward_" + str);
    }

    /* JADX INFO: renamed from: d */
    public final C16184k m111494d(String str, String str2) {
        C16184k c16184kM111484i = m111484i(str, str2);
        if (c16184kM111484i != null && c16184kM111484i.m111462v() == 0) {
            c16184kM111484i.m111421a(1);
        }
        return c16184kM111484i;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m111495d(String str) {
        C16180g c16180gM111490b = m111490b(str);
        if (c16180gM111490b != null) {
            long jM111268H = c16180gM111490b.m111268H() * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM111264D = c16180gM111490b.m111264D() + jM111268H;
            if (jM111264D > jCurrentTimeMillis) {
                C16489af.m112969c(f121887a, "app setting nexttime is not ready  [settingNextRequestTime= " + jM111264D + " currentTime = " + jCurrentTimeMillis + C14170v8.i.f104248e);
                return false;
            }
        }
        C16489af.m112969c(f121887a, "app setting timeout or not exists");
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m111496e(String str) {
        C16303a.m111877a().m111885c("ivreward_" + str);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m111497e(String str, String str2) {
        C16180g c16180gM111490b = m111490b(str2);
        if (m111495d(str2) && m111489a(str2, 1, str)) {
            new C16183j().m111515b(C16315c.m112030m().m111984c(), str2, C16315c.m112030m().m111980b());
        }
        C16184k c16184kM111494d = m111494d(str2, str);
        if (c16180gM111490b != null && c16184kM111494d != null) {
            long jM111323at = c16180gM111490b.m111323at() * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM111441i = c16184kM111494d.m111441i() + jM111323at;
            if (jM111441i > jCurrentTimeMillis) {
                C16489af.m112969c(f121887a, "unit setting  nexttime is not ready  [settingNextRequestTime= " + jM111441i + " currentTime = " + jCurrentTimeMillis + C14170v8.i.f104248e);
                return false;
            }
        }
        C16489af.m112969c(f121887a, "unit setting timeout or not exists");
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m111498f(String str) {
        try {
            String strM111500g = m111500g(str);
            if (TextUtils.isEmpty(strM111500g)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM111500g);
            jSONObject.put("current_time", System.currentTimeMillis());
            m111501g(str, jSONObject.toString());
        } catch (Throwable th) {
            C16489af.m112967b(f121887a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m111499f(String str, String str2) {
        C16303a.m111877a().m111882a("ivreward_" + str, str2);
    }

    /* JADX INFO: renamed from: g */
    public final String m111500g(String str) {
        if (str == null) {
            return "";
        }
        try {
            String strM111880a = C16303a.m111877a().m111880a(str);
            return strM111880a == null ? "" : strM111880a;
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m111501g(String str, String str2) {
        C16303a.m111877a().m111882a(str, str2);
        f121889c = C16180g.m111480e(str2);
        if (f121889c != null) {
            f121889c.m111303aL();
        }
        C16524v.m113174a().m113175a(f121889c.m111330b());
    }

    /* JADX INFO: renamed from: h */
    public final void m111502h(String str, String str2) {
        try {
            String strM111880a = C16303a.m111877a().m111880a(str + "_" + str2);
            if (TextUtils.isEmpty(strM111880a)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM111880a);
            jSONObject.put("current_time", System.currentTimeMillis());
            m111488a(str, str2, jSONObject.toString());
        } catch (Throwable th) {
            C16489af.m112967b(f121887a, th.getMessage());
        }
    }
}
