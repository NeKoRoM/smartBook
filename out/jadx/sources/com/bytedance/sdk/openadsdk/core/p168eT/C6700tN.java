package com.bytedance.sdk.openadsdk.core.p168eT;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.YoT;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p168eT.YFl.C6697Sg;
import com.bytedance.sdk.openadsdk.core.p168eT.p172wN.InterfaceC6705tN;
import com.json.C12918ad;
import com.json.C14170v8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.tN */
/* JADX INFO: loaded from: classes2.dex */
public class C6700tN {
    private static String YFl = "";

    /* JADX INFO: renamed from: Sg */
    public static boolean m59135Sg(Wwa wwa) {
        return wwa != null && wwa.UZM() == 10;
    }

    public static String YFl() {
        return YFl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public static JSONObject YFl(Wwa wwa, InterfaceC6705tN interfaceC6705tN) {
        interfaceC6705tN.YFl("ad");
        String strM59392lG = "";
        YFl = "";
        ?? r4 = 0;
        try {
            Wwa.YFl yFlMo59327lu = wwa.mo59327lu();
            if (yFlMo59327lu != null) {
                strM59392lG = yFlMo59327lu.m59392lG();
                if (TextUtils.isEmpty(strM59392lG) && !TextUtils.isEmpty(yFlMo59327lu.rkt()) && !TextUtils.isEmpty(yFlMo59327lu.m59397vc())) {
                    strM59392lG = C6697Sg.YFl().YFl("ad", yFlMo59327lu.m59397vc(), yFlMo59327lu.rkt());
                }
            }
            try {
                if (TextUtils.isEmpty(strM59392lG)) {
                    String str = "local data is null id is " + yFlMo59327lu.m59397vc() + " md5 is " + yFlMo59327lu.rkt();
                    YFl = str;
                    interfaceC6705tN.YFl(3, str, "net");
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(strM59392lG);
                    try {
                        YFl = "getTemplate success";
                        interfaceC6705tN.mo58371Sg("local");
                        return jSONObject;
                    } catch (JSONException unused) {
                        String strConcat = "parse json exception data is ".concat(String.valueOf(strM59392lG));
                        YFl = strConcat;
                        interfaceC6705tN.YFl(2, strConcat, "local");
                        return null;
                    }
                } catch (JSONException unused2) {
                }
            } catch (Throwable th) {
                r4 = yFlMo59327lu;
                th = th;
                String str2 = "get template error " + th.getMessage();
                YFl = str2;
                interfaceC6705tN.YFl(2, str2, "local");
                return r4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static JSONObject YFl(Wwa wwa, String str) {
        JSONObject jSONObjectMo59336ni = wwa.mo59336ni();
        try {
            jSONObjectMo59336ni.put("show_dislike", wwa.Gnp());
            jSONObjectMo59336ni.put("language", YoT.YFl());
            if ("open_ad".equals(str)) {
                JSONObject jSONObject = new JSONObject();
                String strM58923vc = NjR.m58904Sg().m58923vc();
                int iDSW = NjR.m58904Sg().DSW();
                jSONObject.put("app_name", strM58923vc);
                jSONObject.put("app_icon_id", "@".concat(String.valueOf(iDSW)));
                jSONObjectMo59336ni.put("open_app_info", jSONObject);
            }
            jSONObjectMo59336ni.put(C12918ad.f95495y, C14170v8.f103965d);
            JSONArray jSONArrayM59136tN = m59136tN(wwa);
            if (jSONArrayM59136tN != null) {
                jSONObjectMo59336ni.put("dpa_data", jSONArrayM59136tN);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("UgenUtils", "parseUGenDataInfo exception", th.getMessage());
        }
        return jSONObjectMo59336ni;
    }

    public static boolean YFl(int i3) {
        return i3 == 10 || i3 == 9;
    }

    public static boolean YFl(Wwa wwa) {
        return wwa != null && wwa.UZM() == 7;
    }

    /* JADX INFO: renamed from: tN */
    private static JSONArray m59136tN(Wwa wwa) {
        try {
            Wwa.YFl yFlMo59327lu = wwa.mo59327lu();
            if (yFlMo59327lu == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(yFlMo59327lu.m59390eT());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("original_price", Double.valueOf(jSONObject.optDouble("original_price", 0.0d)));
            jSONObject2.putOpt("price_unit", jSONObject.optString("price_unit"));
            jSONObject2.putOpt("discount", Double.valueOf(jSONObject.optDouble("discount", 0.0d)));
            jSONObject2.putOpt("product_name", jSONObject.optString("dpa_product_name"));
            jSONObject2.putOpt("description", jSONObject.optString("dpa_description"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dpa_images");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                jSONObject2.putOpt("image", jSONArrayOptJSONArray.get(0));
            }
            jSONObject2.putOpt("brand_name", jSONObject.optString("dpa_brand_name"));
            jSONObject2.putOpt("sale_price_i18n", Integer.valueOf(jSONObject.optInt("sale_price_i18n")));
            jSONObject2.putOpt("real_price", Double.valueOf(jSONObject.optDouble("real_price", 0.0d)));
            jSONObject2.put("button_text", wwa.mo59325lL());
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("dpa_related_products");
            if (jSONArrayOptJSONArray2 != null) {
                jSONArray.put(jSONObject2);
                for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                    try {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i3);
                        jSONObject3.put("button_text", wwa.mo59325lL());
                        jSONArray.put(jSONObject3);
                    } catch (Throwable unused) {
                    }
                }
            }
            return jSONArray;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
