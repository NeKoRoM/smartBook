package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.yandex.metrica.EnumC19811e;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ym */
/* JADX INFO: loaded from: classes6.dex */
public class C21166ym {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ym$a */
    /* JADX INFO: loaded from: classes.dex */
    public static class a extends JSONObject {
        public a() {
        }

        public a(String str) throws JSONException {
            super(str);
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public Long m133507a(String str) {
            try {
                return Long.valueOf(getLong(str));
            } catch (Throwable unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public String m133508b(String str) {
            if (!has(str) || !has(str)) {
                return "";
            }
            try {
                return getString(str);
            } catch (Throwable unused) {
                return "";
            }
        }

        /* JADX INFO: renamed from: c */
        public String m133509c(String str) {
            if (has(str)) {
                try {
                    return getString(str);
                } catch (Throwable unused) {
                }
            }
            return "";
        }

        /* JADX INFO: renamed from: d */
        public boolean m133510d(String str) {
            try {
                return JSONObject.NULL != get(str);
            } catch (Throwable unused) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m133463a(@Nullable Long l2, @NonNull TimeUnit timeUnit, long j3) {
        return l2 == null ? j3 : timeUnit.toMillis(l2.longValue());
    }

    /* JADX INFO: renamed from: a */
    private static C20115Kl m133464a(@NonNull JSONObject jSONObject, @NonNull C20782kg.u uVar) {
        return new C20115Kl(jSONObject.optBoolean("tsc", uVar.f148050b), jSONObject.optBoolean("rtsc1", uVar.f148051c), jSONObject.optBoolean("tvc", uVar.f148052d), jSONObject.optBoolean("tsc1", uVar.f148053e), jSONObject.optBoolean("ic", uVar.f148058j), jSONObject.optBoolean("ncvc", uVar.f148059k), jSONObject.optBoolean("tlc", uVar.f148060l), jSONObject.optBoolean("vh", uVar.f148061m), jSONObject.optBoolean("if", uVar.f148063o), jSONObject.optBoolean("wvuc", uVar.f148064p), jSONObject.optInt("tltb", uVar.f148054f), jSONObject.optInt("ttb", uVar.f148055g), jSONObject.optInt("mec", uVar.f148056h), jSONObject.optInt("mfcl", uVar.f148057i), jSONObject.optInt("wvul", uVar.f148065q), m133472a(jSONObject.optJSONArray("f")));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static C20403Wa m133465a(@NonNull JSONObject jSONObject, @NonNull String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            return new C20403Wa(jSONObjectOptJSONObject.optLong("exp_t"), jSONObjectOptJSONObject.optInt("interval"));
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C20428Xa m133466a(@NonNull JSONObject jSONObject) {
        return new C20428Xa(m133465a(jSONObject, "activation"), m133465a(jSONObject, "satellite_clids"), m133465a(jSONObject, "preload_info"));
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public static Object m133467a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            if (!obj.getClass().isArray()) {
                if (obj instanceof Collection) {
                    return m133488b((Collection<?>) obj);
                }
                return obj instanceof Map ? m133505h((Map) obj) : obj;
            }
            int length = Array.getLength(obj);
            ArrayList arrayList = new ArrayList(length);
            for (int i3 = 0; i3 < length; i3++) {
                arrayList.add(m133467a(Array.get(obj, i3)));
            }
            return new JSONArray((Collection) arrayList);
        } catch (Throwable unused) {
            return null;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static <T> T m133468a(@Nullable T t2, @NonNull T t3) {
        return t2 == null ? t3 : t2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m133469a(@NonNull Context context, @NonNull String str) throws UnsupportedEncodingException {
        byte[] bArrM133482a = m133482a(context, Base64.decode(str.getBytes(C16907C.UTF8_NAME), 0));
        if (bArrM133482a == null) {
            return null;
        }
        try {
            return new String(C20368V0.m131472a(new String(bArrM133482a, C16907C.UTF8_NAME)), C16907C.UTF8_NAME);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m133470a(@Nullable C21092w2 c21092w2) {
        JSONObject jSONObject;
        if (c21092w2 == null) {
            jSONObject = null;
        } else {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("width", c21092w2.m133309e()).put("height", c21092w2.m133307c()).put("dpi", c21092w2.m133306b()).put("scaleFactor", c21092w2.m133308d()).putOpt("deviceType", c21092w2.m133305a() == null ? null : c21092w2.m133305a().m129979b());
            } catch (Throwable unused) {
            }
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m133471a(@Nullable Map<String, String> map) {
        if (map == null) {
            return null;
        }
        return map.isEmpty() ? "" : m133504g(map);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static List<C20626em> m133472a(@Nullable JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                    arrayList.add(new C20626em(C20626em.b.m132042a(jSONObject.getInt("ft")), jSONObject.optString("fv")));
                } catch (Throwable unused) {
                }
            }
        }
        return arrayList;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Map<String, String> m133473a(@Nullable String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(StringUtils.COMMA)) {
                int iIndexOf = str2.indexOf(StringUtils.PROCESS_POSTFIX_DELIMITER);
                if (iIndexOf != -1) {
                    map.put(str2.substring(0, iIndexOf), str2.substring(iIndexOf + 1));
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m133474a(Collection<C20387Vj> collection) {
        JSONArray jSONArray = new JSONArray();
        if (collection != null) {
            Iterator<C20387Vj> it = collection.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(m133478a(it.next()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static JSONArray m133475a(@NonNull List<C20626em> list) {
        JSONArray jSONArray = new JSONArray();
        for (C20626em c20626em : list) {
            try {
                jSONArray.put(new JSONObject().put("ft", c20626em.f147332a.f147339a).put("fv", c20626em.f147333b));
            } catch (Throwable unused) {
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m133476a(@NonNull C20065Il c20065Il) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("upe", c20065Il.f145406a).put("uece", c20065Il.f145407b).put("ruece", c20065Il.f145409d).put("ucfbe", c20065Il.f145408c);
        C20543bm c20543bm = c20065Il.f145410e;
        JSONObject jSONObjectPutOpt = jSONObjectPut.putOpt("upc", c20543bm == null ? null : new JSONObject().put("tltb", c20543bm.f147106a).put("ttb", c20543bm.f147107b).put("mvcl", c20543bm.f147108c).put("act", c20543bm.f147109d).put("rtsc", c20543bm.f147110e).put("er", c20543bm.f147111f).put("pabd", c20543bm.f147112g).put("f", m133475a(c20543bm.f147113h)));
        C20115Kl c20115Kl = c20065Il.f145411f;
        JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("uecc", c20115Kl == null ? null : m133477a(c20115Kl));
        C20115Kl c20115Kl2 = c20065Il.f145413h;
        JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("ruecc", c20115Kl2 == null ? null : m133477a(c20115Kl2));
        C20115Kl c20115Kl3 = c20065Il.f145412g;
        return jSONObjectPutOpt3.putOpt("ucfbc", c20115Kl3 != null ? m133477a(c20115Kl3) : null);
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m133477a(@NonNull C20115Kl c20115Kl) throws JSONException {
        return new JSONObject().put("tsc", c20115Kl.f145550a).put("rtsc1", c20115Kl.f145551b).put("tvc", c20115Kl.f145552c).put("tsc1", c20115Kl.f145553d).put("ic", c20115Kl.f145554e).put("ncvc", c20115Kl.f145555f).put("tlc", c20115Kl.f145556g).put("vh", c20115Kl.f145557h).put("if", c20115Kl.f145558i).put("wvuc", c20115Kl.f145559j).put("tltb", c20115Kl.f145560k).put("ttb", c20115Kl.f145561l).put("mec", c20115Kl.f145562m).put("mfcl", c20115Kl.f145563n).put("wvul", c20115Kl.f145564o).put("f", m133475a(c20115Kl.f145565p));
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m133478a(C20387Vj c20387Vj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cell_id", c20387Vj.m131503b());
        jSONObject.put("signal_strength", c20387Vj.m131517p());
        jSONObject.put("lac", c20387Vj.m131506e());
        jSONObject.put("country_code", c20387Vj.m131512k());
        jSONObject.put("operator_id", c20387Vj.m131513l());
        jSONObject.put("operator_name", c20387Vj.m131515n());
        jSONObject.put("is_connected", c20387Vj.m131518q());
        jSONObject.put("cell_type", c20387Vj.m131504c());
        jSONObject.put("pci", c20387Vj.m131516o());
        jSONObject.put("last_visible_time_offset", c20387Vj.m131505d());
        jSONObject.put("lte_rsrq", c20387Vj.m131509h());
        jSONObject.put("lte_rssnr", c20387Vj.m131511j());
        jSONObject.put("arfcn", c20387Vj.m131501a());
        jSONObject.put("lte_rssi", c20387Vj.m131510i());
        jSONObject.put("lte_bandwidth", c20387Vj.m131507f());
        jSONObject.put("lte_cqi", c20387Vj.m131508g());
        return jSONObject;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static JSONObject m133479a(@Nullable C20403Wa c20403Wa) {
        if (c20403Wa == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("exp_t", c20403Wa.f146639a).put("interval", c20403Wa.f146640b);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static JSONObject m133480a(@NonNull C20428Xa c20428Xa) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("activation", m133479a(c20428Xa.f146739a));
            jSONObject.putOpt("preload_info", m133479a(c20428Xa.f146741c));
            jSONObject.putOpt("satellite_clids", m133479a(c20428Xa.f146740b));
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m133481a(@Nullable JSONObject jSONObject, @NonNull String str, boolean z2) {
        Boolean boolM133483b = m133483b(jSONObject, str);
        return boolM133483b == null ? z2 : boolM133483b.booleanValue();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static byte[] m133482a(@NonNull Context context, @NonNull byte[] bArr) {
        try {
            byte[] bArrM133490b = m133490b(context.getPackageName());
            byte[] bArr2 = new byte[bArr.length];
            for (int i3 = 0; i3 < bArr.length; i3++) {
                bArr2[i3] = (byte) (bArr[i3] ^ bArrM133490b[i3 % bArrM133490b.length]);
            }
            return bArr2;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static Boolean m133483b(@Nullable JSONObject jSONObject, @NonNull String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return Boolean.valueOf(jSONObject.getBoolean(str));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static String m133484b(@NonNull Context context, @Nullable String str) throws UnsupportedEncodingException {
        String strM131467a;
        try {
            strM131467a = C20368V0.m131467a(str.getBytes(C16907C.UTF8_NAME));
        } catch (Throwable unused) {
            strM131467a = null;
        }
        return Base64.encodeToString(m133482a(context, strM131467a.getBytes(C16907C.UTF8_NAME)), 0);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static String m133485b(@Nullable Map<String, List<String>> map) {
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                JSONArray jSONArrayM133489b = m133489b((List<?>) entry.getValue());
                if (jSONArrayM133489b != null) {
                    jSONObject.put(entry.getKey(), jSONArrayM133489b.toString());
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static HashMap<String, String> m133486b(JSONObject jSONObject) {
        if (JSONObject.NULL.equals(jSONObject)) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString != null) {
                map.put(next, strOptString);
            }
        }
        return map;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static List<String> m133487b(@Nullable JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            arrayList.add(jSONArray.getString(i3));
        }
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private static JSONArray m133488b(@Nullable Collection<?> collection) {
        if (collection == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(m133467a(it.next()));
            }
            return new JSONArray((Collection) arrayList);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static JSONArray m133489b(@Nullable List<?> list) {
        if (C20345U2.m131423b(list)) {
            return null;
        }
        return C20345U2.m131417a(19) ? new JSONArray((Collection) list) : m133488b((Collection<?>) list);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static byte[] m133490b(@NonNull String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
        messageDigest.reset();
        messageDigest.update(str.getBytes(C16907C.UTF8_NAME));
        return messageDigest.digest();
    }

    /* JADX INFO: renamed from: c */
    public static C20065Il m133491c(@NonNull JSONObject jSONObject) throws JSONException {
        C20543bm c20543bm;
        C20782kg.i iVar = new C20782kg.i();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("upc");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("uecc");
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("ucfbc");
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("ruecc");
        boolean zOptBoolean = jSONObject.optBoolean("upe", iVar.f147971q);
        boolean zOptBoolean2 = jSONObject.optBoolean("uece", iVar.f147972r);
        boolean zOptBoolean3 = jSONObject.optBoolean("ucfbe", iVar.f147973s);
        boolean zOptBoolean4 = jSONObject.optBoolean("ruece", iVar.f147977w);
        if (jSONObjectOptJSONObject == null) {
            c20543bm = null;
        } else {
            C20782kg.v vVar = new C20782kg.v();
            c20543bm = new C20543bm(jSONObjectOptJSONObject.optInt("tltb", vVar.f148066b), jSONObjectOptJSONObject.optInt("ttb", vVar.f148067c), jSONObjectOptJSONObject.optInt("mvcl", vVar.f148068d), jSONObjectOptJSONObject.optLong("act", vVar.f148069e), jSONObjectOptJSONObject.optBoolean("rtsc", vVar.f148070f), jSONObjectOptJSONObject.optBoolean("er", vVar.f148071g), jSONObjectOptJSONObject.optBoolean("pabd", vVar.f148072h), m133472a(jSONObjectOptJSONObject.optJSONArray("f")));
        }
        return new C20065Il(zOptBoolean, zOptBoolean2, zOptBoolean3, zOptBoolean4, c20543bm, jSONObjectOptJSONObject2 == null ? null : m133464a(jSONObjectOptJSONObject2, C21090w0.m133304b()), jSONObjectOptJSONObject3 == null ? null : m133464a(jSONObjectOptJSONObject3, C21090w0.m133303a()), jSONObjectOptJSONObject4 != null ? m133464a(jSONObjectOptJSONObject4, C21090w0.m133304b()) : null);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static Integer m133492c(@Nullable JSONObject jSONObject, @NonNull String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return Integer.valueOf(jSONObject.getInt(str));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static String m133493c(@Nullable List<String> list) {
        if (C20345U2.m131423b(list)) {
            return null;
        }
        return C20345U2.m131417a(19) ? new JSONArray((Collection) list).toString() : m133467a((Object) list).toString();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static String m133494c(Map<String, String> map) {
        if (C20345U2.m131424b(map)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(entry.getValue());
            sb.append(StringUtils.COMMA);
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static List<String> m133495c(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList(jSONArray.length());
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    try {
                        arrayList.add(jSONArray.getString(i3));
                    } catch (Throwable unused) {
                        return arrayList;
                    }
                }
                return arrayList;
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static Long m133496d(@Nullable JSONObject jSONObject, @NonNull String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return Long.valueOf(jSONObject.getLong(str));
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public static HashMap<String, String> m133497d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m133486b(new JSONObject(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m133498d(@Nullable Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            try {
                Integer.parseInt(it.next().getValue());
            } catch (Throwable unused) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public static String m133499e(@Nullable JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.has(str)) {
            try {
                return jSONObject.getString(str);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static HashMap<String, String> m133500e(@NonNull String str) throws JSONException {
        return m133486b(new JSONObject(str));
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public static JSONObject m133501e(@Nullable Map map) {
        if (C20345U2.m131424b(map)) {
            return null;
        }
        return C20345U2.m131417a(19) ? new JSONObject(map) : m133505h(map);
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public static C21092w2 m133502f(@Nullable String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C21092w2(jSONObject.optInt("width"), jSONObject.optInt("height"), jSONObject.optInt("dpi"), (float) jSONObject.optDouble("scaleFactor", 0.0d), EnumC19811e.m129978a(jSONObject.optString("deviceType")));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public static JSONObject m133503f(@Nullable Map map) {
        if (map == null) {
            return null;
        }
        return map.isEmpty() ? new JSONObject() : m133501e(map);
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public static String m133504g(@Nullable Map map) {
        if (C20345U2.m131424b(map)) {
            return null;
        }
        return C20345U2.m131417a(19) ? new JSONObject(map).toString() : m133467a((Object) map).toString();
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    private static JSONObject m133505h(@NonNull Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String string = entry.getKey().toString();
            if (string != null) {
                linkedHashMap.put(string, m133467a(entry.getValue()));
            }
        }
        return new JSONObject(linkedHashMap);
    }

    /* JADX INFO: renamed from: i */
    public static Map<String, String> m133506i(Map<String, String> map) {
        long j3;
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key) && !key.contains(StringUtils.PROCESS_POSTFIX_DELIMITER) && !key.contains(StringUtils.COMMA) && !key.contains(C14170v8.i.f104244c)) {
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(value)) {
                        try {
                            j3 = Long.parseLong(value);
                        } catch (NumberFormatException unused) {
                            j3 = -1;
                        }
                        if (j3 != -1) {
                            map2.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
        }
        return map2;
    }
}
