package com.mbridge.msdk.mbbid.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16484aa;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16492ai;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16496am;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.foundation.tools.C16524v;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbid.out.BidConstants;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.p244e.C16300c;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbid.common.b */
/* JADX INFO: loaded from: classes14.dex */
public final class C16580b extends C16577a {

    /* JADX INFO: renamed from: a */
    public static Map<String, String> f123999a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static JSONArray f124000b;

    /* JADX INFO: renamed from: a */
    public static String m113428a(Context context, String str) {
        HashMap map = new HashMap();
        map.put(BidConstants.BID_FILTER_KEY_UNIT_ID, str);
        return m113430a(context, map);
    }

    /* JADX INFO: renamed from: a */
    private static String m113429a(Context context, String str, String str2) {
        long jM112884a;
        StringBuffer stringBuffer = new StringBuffer();
        if (context != null) {
            try {
                if (C16315c.m112030m().m111984c() == null) {
                    C16315c.m112030m().m111982b(context);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b("BidCommon", e3.getMessage());
                }
            }
        }
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            c16180gM111490b = C16182i.m111503a();
        }
        stringBuffer.append(C16508f.m113135c());
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112936x());
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112915m());
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112914m(context));
        stringBuffer.append("|");
        stringBuffer.append(MBConfiguration.SDK_VERSION);
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112908j(context));
        stringBuffer.append("x");
        stringBuffer.append(C16485ab.m112904h(context));
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112902g());
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(C16494ak.m113046b(20));
        stringBuffer.append("|");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("|");
        stringBuffer.append(C16393a.f123080d);
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112918o());
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112900f());
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(C16492ai.m112994b());
        stringBuffer.append("|");
        stringBuffer.append(C16492ai.m112991a());
        stringBuffer.append("|");
        try {
            jM112884a = C16484aa.m112884a();
        } catch (Exception unused) {
            jM112884a = 0;
        }
        if (jM112884a > 0) {
            stringBuffer.append(jM112884a);
            stringBuffer.append("|");
        } else {
            stringBuffer.append("");
            stringBuffer.append("|");
        }
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(C16303a.m111877a().m111880a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
        stringBuffer.append("|");
        stringBuffer.append(C16303a.m111877a().m111880a("c"));
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112906i());
        String strM111340d = c16180gM111490b != null ? c16180gM111490b.m111340d() : "";
        stringBuffer.append("|");
        stringBuffer.append(strM111340d);
        stringBuffer.append("|");
        stringBuffer.append(C16494ak.m113017a());
        stringBuffer.append("|");
        String strM113054c = C16494ak.m113054c();
        if (TextUtils.isEmpty(strM113054c)) {
            strM113054c = "";
        }
        stringBuffer.append(strM113054c);
        stringBuffer.append("|");
        stringBuffer.append(C16494ak.m113055c(str));
        stringBuffer.append("|");
        if (c16180gM111490b != null && c16180gM111490b.m111325av() == 1 && C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            stringBuffer.append("");
        }
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112940z());
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112933v(context));
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112930u() + "");
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112894c(C16315c.m112030m().m111994h()) + "");
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112932v());
        stringBuffer.append("|");
        stringBuffer.append(AbstractC16312b.m112004a() ? "1" : "2");
        stringBuffer.append("|");
        if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            stringBuffer.append("");
        }
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("1");
        stringBuffer.append("|");
        stringBuffer.append(C16313c.m112025j().m112019f());
        stringBuffer.append("|");
        if (C16485ab.m112922q() != 0) {
            stringBuffer.append(C16485ab.m112922q() + "");
        }
        if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
            stringBuffer.append("|");
            stringBuffer.append(1);
        } else {
            stringBuffer.append("|");
            stringBuffer.append("");
        }
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(str2);
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112913l(context));
        stringBuffer.append("|");
        stringBuffer.append(C16485ab.m112911k(context));
        stringBuffer.append("|");
        stringBuffer.append(C16508f.m113137d());
        stringBuffer.append("|");
        stringBuffer.append(C16508f.m113128a());
        stringBuffer.append("|");
        stringBuffer.append(C16300c.f122653a);
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(C16524v.m113174a().m113176b());
        return C16528z.m113185b(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: a */
    public static String m113430a(Context context, Map<String, String> map) {
        String md5;
        f123999a = map;
        try {
            if (C16315c.m112030m().m111984c() == null) {
                C16315c.m112030m().m111982b(context);
            }
            if (f124000b == null) {
                f124000b = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k()).m111315al();
            }
            md5 = SameMD5.getMD5(C16494ak.m113061d());
            try {
                if (m113434b(context, md5)) {
                    return "";
                }
                Map<String, String> map2 = f123999a;
                return m113429a(context, (map2 == null || !map2.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) ? "" : f123999a.get(BidConstants.BID_FILTER_KEY_UNIT_ID), md5);
            } catch (Exception unused) {
                return m113429a(context, "", md5);
            }
        } catch (Exception unused2) {
            md5 = "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m113431a(Context context, String str, long j3) {
        C16496am.m113092a(context, str, Long.valueOf(j3));
    }

    /* JADX INFO: renamed from: a */
    private static void m113432a(String str, int i3) {
        C16458e c16458e = new C16458e();
        c16458e.m112758a("filter", Integer.valueOf(i3));
        c16458e.m112758a("lrid", str);
        C16457d.m112733a().m112752b("2000124", c16458e);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m113433a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        for (String str3 : str.split("-")) {
            if (!TextUtils.isEmpty(str3) && str3.length() > 2 && str3.startsWith("{") && str3.endsWith("}")) {
                String strSubstring = str3.substring(1, str3.length() - 1);
                Map<String, String> map = f123999a;
                if (map != null && map.containsKey(strSubstring)) {
                    String strValueOf = String.valueOf(f123999a.get(strSubstring));
                    if (!TextUtils.isEmpty(strValueOf)) {
                        str = str.replace(str3, strValueOf + "");
                    }
                } else if (BidConstants.BID_FILTER_KEY_NETWORK.equals(str3)) {
                    str = str.replace(str3, C16485ab.m112914m(C16315c.m112030m().m111984c()) + "");
                }
            }
        }
        return str.equals(str2);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:67:0x0143 A[Catch: all -> 0x016e, TryCatch #4 {all -> 0x016e, blocks: (B:65:0x0139, B:67:0x0143, B:69:0x0168, B:72:0x0170, B:74:0x0179, B:76:0x0181, B:77:0x018e, B:79:0x0198, B:80:0x01a5, B:82:0x01af, B:83:0x01bc), top: B:100:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0168 A[Catch: all -> 0x016e, TryCatch #4 {all -> 0x016e, blocks: (B:65:0x0139, B:67:0x0143, B:69:0x0168, B:72:0x0170, B:74:0x0179, B:76:0x0181, B:77:0x018e, B:79:0x0198, B:80:0x01a5, B:82:0x01af, B:83:0x01bc), top: B:100:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0179 A[Catch: all -> 0x016e, TryCatch #4 {all -> 0x016e, blocks: (B:65:0x0139, B:67:0x0143, B:69:0x0168, B:72:0x0170, B:74:0x0179, B:76:0x0181, B:77:0x018e, B:79:0x0198, B:80:0x01a5, B:82:0x01af, B:83:0x01bc), top: B:100:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0181 A[Catch: all -> 0x016e, TryCatch #4 {all -> 0x016e, blocks: (B:65:0x0139, B:67:0x0143, B:69:0x0168, B:72:0x0170, B:74:0x0179, B:76:0x0181, B:77:0x018e, B:79:0x0198, B:80:0x01a5, B:82:0x01af, B:83:0x01bc), top: B:100:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0198 A[Catch: all -> 0x016e, TryCatch #4 {all -> 0x016e, blocks: (B:65:0x0139, B:67:0x0143, B:69:0x0168, B:72:0x0170, B:74:0x0179, B:76:0x0181, B:77:0x018e, B:79:0x0198, B:80:0x01a5, B:82:0x01af, B:83:0x01bc), top: B:100:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01af A[Catch: all -> 0x016e, TryCatch #4 {all -> 0x016e, blocks: (B:65:0x0139, B:67:0x0143, B:69:0x0168, B:72:0x0170, B:74:0x0179, B:76:0x0181, B:77:0x018e, B:79:0x0198, B:80:0x01a5, B:82:0x01af, B:83:0x01bc), top: B:100:0x0139 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d0 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01d2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private static boolean m113434b(Context context, String str) {
        Exception exc;
        int i3;
        int i4;
        Context contextM111984c;
        JSONObject jSONObject;
        Map<String, String> map;
        Object objValueOf;
        int i5;
        int i6;
        JSONArray jSONArray = f124000b;
        int i7 = 0;
        int i8 = 2;
        if (jSONArray == null || jSONArray.length() == 0) {
            m113432a(str, 2);
            return false;
        }
        JSONObject jSONObject2 = new JSONObject();
        int i9 = 0;
        while (true) {
            try {
                if (i9 < f124000b.length()) {
                    JSONObject jSONObjectOptJSONObject = f124000b.optJSONObject(i9);
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("key_tpl");
                        String strOptString2 = jSONObjectOptJSONObject.optString("key_value");
                        Long l2 = 0L;
                        if (context == null) {
                            objValueOf = l2;
                        } else {
                            String simpleName = l2.getClass().getSimpleName();
                            SharedPreferences sharedPreferences = context.getSharedPreferences("share_date_setting_filter", i7);
                            if ("String".equals(simpleName)) {
                                objValueOf = sharedPreferences.getString(strOptString2, (String) l2);
                            } else if ("Integer".equals(simpleName)) {
                                objValueOf = Integer.valueOf(sharedPreferences.getInt(strOptString2, ((Integer) l2).intValue()));
                            } else if ("Boolean".equals(simpleName)) {
                                objValueOf = Boolean.valueOf(sharedPreferences.getBoolean(strOptString2, ((Boolean) l2).booleanValue()));
                            } else if ("Float".equals(simpleName)) {
                                objValueOf = Float.valueOf(sharedPreferences.getFloat(strOptString2, ((Float) l2).floatValue()));
                            } else {
                                objValueOf = l2;
                                if ("Long".equals(simpleName)) {
                                    objValueOf = Long.valueOf(sharedPreferences.getLong(strOptString2, l2.longValue()));
                                }
                            }
                        }
                        long jLongValue = ((Long) objValueOf).longValue();
                        if (m113433a(strOptString, strOptString2)) {
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                try {
                                    if (jLongValue > 0) {
                                        if (jCurrentTimeMillis - jLongValue < ((long) jSONObjectOptJSONObject.optInt("ttl")) * 1000) {
                                            try {
                                                double dOptDouble = jSONObjectOptJSONObject.optDouble("rate");
                                                int iNextInt = new Random().nextInt(100);
                                                if (dOptDouble == 0.0d || dOptDouble * 100.0d < iNextInt) {
                                                    i5 = 2;
                                                    i6 = 2;
                                                } else {
                                                    i5 = 1;
                                                    i6 = 1;
                                                }
                                                i8 = i5;
                                                i3 = 2;
                                            } catch (Exception e3) {
                                                exc = e3;
                                                jSONObject2 = jSONObjectOptJSONObject;
                                                i3 = 2;
                                                if (MBridgeConstans.DEBUG) {
                                                    C16489af.m112967b("BidCommon", exc.getMessage());
                                                }
                                                i4 = 0;
                                                break;
                                            }
                                        } else {
                                            m113431a(context, strOptString2, jCurrentTimeMillis);
                                            i3 = 1;
                                            i6 = 0;
                                        }
                                        i4 = i6;
                                        jSONObject2 = jSONObjectOptJSONObject;
                                        break;
                                    }
                                    m113431a(context, strOptString2, jCurrentTimeMillis);
                                    jSONObject2 = jSONObjectOptJSONObject;
                                    i3 = 1;
                                } catch (Exception e4) {
                                    exc = e4;
                                    jSONObject2 = jSONObjectOptJSONObject;
                                    i3 = 1;
                                }
                            } catch (Exception e5) {
                                exc = e5;
                                jSONObject2 = jSONObjectOptJSONObject;
                                i3 = 0;
                                if (MBridgeConstans.DEBUG) {
                                    C16489af.m112967b("BidCommon", exc.getMessage());
                                }
                                i4 = 0;
                                contextM111984c = C16315c.m112030m().m111984c();
                                if (contextM111984c != null) {
                                    jSONObject = new JSONObject();
                                    jSONObject.put(C14170v8.h.f104159W, "2000122");
                                    jSONObject.put("filter", i8);
                                    jSONObject.put("network_type", C16485ab.m112914m(contextM111984c));
                                    jSONObject.put("timeout", i3);
                                    if (jSONObject2.length() > 0) {
                                        jSONObject.put("hitNode", jSONObject2);
                                    }
                                    jSONObject.put("hitRate", i4);
                                    map = f123999a;
                                    if (map != null) {
                                        if (map.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) {
                                            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, f123999a.get(BidConstants.BID_FILTER_KEY_UNIT_ID));
                                        }
                                        if (f123999a.containsKey(BidConstants.BID_FILTER_KEY_PLACEMENT_ID)) {
                                            jSONObject.put(C14170v8.f103971j, f123999a.get(BidConstants.BID_FILTER_KEY_PLACEMENT_ID));
                                        }
                                        if (f123999a.containsKey(BidConstants.BID_FILTER_KEY_AD_TYPE)) {
                                            jSONObject.put("adType", f123999a.get(BidConstants.BID_FILTER_KEY_AD_TYPE));
                                        }
                                    }
                                    C16457d.m112733a().m112748a(jSONObject);
                                }
                                m113432a(str, i8);
                                if (i8 == 1) {
                                    return true;
                                }
                                return false;
                            }
                        }
                    }
                    i9++;
                    i7 = 0;
                } else {
                    i3 = 0;
                }
            } catch (Exception e6) {
                exc = e6;
            }
            i4 = 0;
            break;
        }
        try {
            contextM111984c = C16315c.m112030m().m111984c();
            if (contextM111984c != null) {
                jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, "2000122");
                jSONObject.put("filter", i8);
                jSONObject.put("network_type", C16485ab.m112914m(contextM111984c));
                jSONObject.put("timeout", i3);
                if (jSONObject2.length() > 0) {
                    jSONObject.put("hitNode", jSONObject2);
                }
                jSONObject.put("hitRate", i4);
                map = f123999a;
                if (map != null) {
                    if (map.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) {
                        jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, f123999a.get(BidConstants.BID_FILTER_KEY_UNIT_ID));
                    }
                    if (f123999a.containsKey(BidConstants.BID_FILTER_KEY_PLACEMENT_ID)) {
                        jSONObject.put(C14170v8.f103971j, f123999a.get(BidConstants.BID_FILTER_KEY_PLACEMENT_ID));
                    }
                    if (f123999a.containsKey(BidConstants.BID_FILTER_KEY_AD_TYPE)) {
                        jSONObject.put("adType", f123999a.get(BidConstants.BID_FILTER_KEY_AD_TYPE));
                    }
                }
                C16457d.m112733a().m112748a(jSONObject);
            }
        } catch (Throwable th) {
            C16489af.m112967b("BidCommon", th.getMessage());
        }
        m113432a(str, i8);
        if (i8 == 1) {
            return true;
        }
        return false;
    }
}
