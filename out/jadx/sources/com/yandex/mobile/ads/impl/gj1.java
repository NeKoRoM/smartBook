package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.impressionData.ImpressionData;
import com.monetization.ads.common.AdImpressionData;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class gj1 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static C22237pc m136720a(@NotNull dj1.EnumC21483b reportType, @NotNull Map reportData, @Nullable String str, @Nullable AdImpressionData adImpressionData) {
        C22237pc c22237pc;
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        try {
            int iOrdinal = reportType.ordinal();
            if (iOrdinal == 0) {
                c22237pc = new C22237pc(EnumC22309qc.f157242e, m136725c(str, reportData));
            } else if (iOrdinal == 4) {
                c22237pc = new C22237pc(EnumC22309qc.f157241d, m136721a(str, reportData));
            } else if (iOrdinal == 8) {
                c22237pc = new C22237pc(EnumC22309qc.f157240c, m136722a(reportData));
            } else if (iOrdinal == 21) {
                c22237pc = new C22237pc(EnumC22309qc.f157243f, m136723a(reportData, adImpressionData, str));
            } else if (iOrdinal == 26) {
                c22237pc = new C22237pc(EnumC22309qc.f157244g, m136724b(str, reportData));
            } else {
                if (iOrdinal != 37) {
                    return null;
                }
                c22237pc = new C22237pc(EnumC22309qc.f157245h, m136726d(str, reportData));
            }
            return c22237pc;
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX INFO: renamed from: a */
    private static JSONObject m136721a(String str, Map map) throws JSONException {
        Object lowerCase;
        JSONObject jSONObject = new JSONObject();
        Object obj = map.get("ad_type");
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("ad_type", obj);
        Object obj2 = map.get("block_id");
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("block_id", obj2);
        Object obj3 = map.get("sdk_version");
        if (obj3 == null) {
            obj3 = JSONObject.NULL;
        }
        jSONObject.put("sdk_version", obj3);
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = JSONObject.NULL;
            }
        } else {
            lowerCase = JSONObject.NULL;
        }
        jSONObject.put("ad_network", lowerCase);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m136722a(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Object obj = map.get("ad_type");
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("ad_type", obj);
        Object obj2 = map.get("block_id");
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("block_id", obj2);
        Object obj3 = map.get("sdk_version");
        if (obj3 == null) {
            obj3 = JSONObject.NULL;
        }
        jSONObject.put("sdk_version", obj3);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX INFO: renamed from: a */
    private static JSONObject m136723a(Map map, AdImpressionData adImpressionData, String str) throws JSONException {
        Object lowerCase;
        Object objOptString;
        Object objOptString2;
        Object objOptString3;
        JSONObject jSONObject = new JSONObject();
        Object obj = map.get("ad_type");
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("ad_type", obj);
        Object obj2 = map.get("block_id");
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("block_id", obj2);
        Object obj3 = map.get("sdk_version");
        if (obj3 == null) {
            obj3 = JSONObject.NULL;
        }
        jSONObject.put("sdk_version", obj3);
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = JSONObject.NULL;
            }
        } else {
            lowerCase = JSONObject.NULL;
        }
        jSONObject.put("ad_network", lowerCase);
        Object obj4 = map.get("ad_id");
        if (obj4 != null) {
            jSONObject.put("banner_id", obj4);
        }
        JSONObject jSONObject2 = null;
        String rawData = adImpressionData != null ? adImpressionData.getRawData() : null;
        if (rawData != null) {
            try {
                jSONObject2 = new JSONObject(rawData);
            } catch (Throwable unused) {
                Object[] args = new Object[0];
                int i3 = dl0.f151601b;
                Intrinsics.m151744j(args, "args");
            }
        }
        if (jSONObject2 == null || (objOptString = jSONObject2.optString(ImpressionData.IMPRESSION_DATA_KEY_REVENUE)) == null) {
            objOptString = JSONObject.NULL;
        }
        jSONObject.put("ad_revenue", objOptString);
        if (jSONObject2 == null || (objOptString2 = jSONObject2.optString("currency")) == null) {
            objOptString2 = JSONObject.NULL;
        }
        jSONObject.put("currency", objOptString2);
        if (jSONObject2 == null || (objOptString3 = jSONObject2.optString(ImpressionData.IMPRESSION_DATA_KEY_PRECISION)) == null) {
            objOptString3 = JSONObject.NULL;
        }
        jSONObject.put(ImpressionData.IMPRESSION_DATA_KEY_PRECISION, objOptString3);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX INFO: renamed from: b */
    private static JSONObject m136724b(String str, Map map) throws JSONException {
        Object lowerCase;
        JSONObject jSONObject = new JSONObject();
        Object obj = map.get("ad_type");
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("ad_type", obj);
        Object obj2 = map.get("block_id");
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("block_id", obj2);
        Object obj3 = map.get("sdk_version");
        if (obj3 == null) {
            obj3 = JSONObject.NULL;
        }
        jSONObject.put("sdk_version", obj3);
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = JSONObject.NULL;
            }
        } else {
            lowerCase = JSONObject.NULL;
        }
        jSONObject.put("ad_network", lowerCase);
        Object obj4 = map.get("ad_id");
        if (obj4 != null) {
            jSONObject.put("banner_id", obj4);
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX INFO: renamed from: c */
    private static JSONObject m136725c(String str, Map map) throws JSONException {
        Object lowerCase;
        JSONObject jSONObject = new JSONObject();
        Object obj = map.get("ad_type");
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("ad_type", obj);
        Object obj2 = map.get("block_id");
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("block_id", obj2);
        Object obj3 = map.get("sdk_version");
        if (obj3 == null) {
            obj3 = JSONObject.NULL;
        }
        jSONObject.put("sdk_version", obj3);
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = JSONObject.NULL;
            }
        } else {
            lowerCase = JSONObject.NULL;
        }
        jSONObject.put("ad_network", lowerCase);
        Object obj4 = map.get("ad_id");
        if (obj4 != null) {
            jSONObject.put("banner_id", obj4);
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX INFO: renamed from: d */
    private static JSONObject m136726d(String str, Map map) throws JSONException {
        Object lowerCase;
        JSONObject jSONObject = new JSONObject();
        Object obj = map.get("ad_type");
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("ad_type", obj);
        Object obj2 = map.get("block_id");
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("block_id", obj2);
        Object obj3 = map.get("sdk_version");
        if (obj3 == null) {
            obj3 = JSONObject.NULL;
        }
        jSONObject.put("sdk_version", obj3);
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = JSONObject.NULL;
            }
        } else {
            lowerCase = JSONObject.NULL;
        }
        jSONObject.put("ad_network", lowerCase);
        return jSONObject;
    }
}
