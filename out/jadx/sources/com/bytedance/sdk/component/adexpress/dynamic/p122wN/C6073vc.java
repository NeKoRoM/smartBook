package com.bytedance.sdk.component.adexpress.dynamic.p122wN;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6001Sg;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6003tN;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6004vc;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.C6005wN;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.vc */
/* JADX INFO: loaded from: classes8.dex */
public class C6073vc {
    private static HashMap<String, String> DSW;
    private YFl AlY;

    /* JADX INFO: renamed from: Sg */
    private JSONObject f64430Sg;
    private JSONObject YFl;

    /* JADX INFO: renamed from: tN */
    private C6003tN f64431tN;

    /* JADX INFO: renamed from: vc */
    private AlY f64432vc;

    /* JADX INFO: renamed from: wN */
    private C6072tN f64433wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.wN.vc$YFl */
    /* JADX INFO: loaded from: classes5.dex */
    static class YFl {

        /* JADX INFO: renamed from: Sg */
        float f64434Sg;
        float YFl;

        /* JADX INFO: renamed from: tN */
        boolean f64435tN;

        public static YFl YFl(JSONObject jSONObject) {
            YFl yFl = new YFl();
            if (jSONObject != null) {
                yFl.YFl = (float) jSONObject.optDouble("width");
                yFl.f64434Sg = (float) jSONObject.optDouble("height");
                yFl.f64435tN = jSONObject.optBoolean("isLandscape");
            }
            return yFl;
        }
    }

    static {
        HashMap<String, String> map = new HashMap<>();
        DSW = map;
        map.put("subtitle", "description");
        DSW.put("source", "source|app.app_name");
        DSW.put("screenshot", "dynamic_creative.screenshot");
    }

    public C6073vc(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        this.YFl = jSONObject;
        this.f64430Sg = jSONObject2;
        this.f64431tN = new C6003tN(jSONObject2);
        this.AlY = YFl.YFl(jSONObject3);
        this.f64432vc = AlY.YFl(jSONObject4);
    }

    /* JADX INFO: renamed from: Sg */
    private void m57345Sg(qsH qsh) {
        C6003tN c6003tN;
        Object objYFl;
        Object objYFl2;
        Object objYFl3;
        Object objYFl4;
        if (qsh == null || (c6003tN = this.f64431tN) == null || (objYFl = c6003tN.YFl("image.0.url")) == null) {
            return;
        }
        String strValueOf = String.valueOf(objYFl);
        if (TextUtils.isEmpty(strValueOf) || (objYFl2 = this.f64431tN.YFl("title")) == null) {
            return;
        }
        String strValueOf2 = String.valueOf(objYFl2);
        if (TextUtils.isEmpty(strValueOf2) || (objYFl3 = this.f64431tN.YFl("description")) == null) {
            return;
        }
        String strValueOf3 = String.valueOf(objYFl3);
        if (TextUtils.isEmpty(strValueOf3) || (objYFl4 = this.f64431tN.YFl("icon")) == null) {
            return;
        }
        String strValueOf4 = String.valueOf(objYFl4);
        if (TextUtils.isEmpty(strValueOf4)) {
            return;
        }
        Object objYFl5 = this.f64431tN.YFl("app.app_name");
        Object objYFl6 = this.f64431tN.YFl("source");
        if (objYFl5 == null && objYFl6 == null) {
            return;
        }
        if (objYFl5 == null) {
            objYFl5 = objYFl6;
        }
        String strValueOf5 = String.valueOf(objYFl5);
        if (TextUtils.isEmpty(strValueOf5)) {
            return;
        }
        qsh.YFl("imageUrl", strValueOf);
        qsh.YFl("title", strValueOf2);
        qsh.YFl("description", strValueOf3);
        qsh.YFl("icon", strValueOf4);
        qsh.YFl("app_name", strValueOf5);
        qsh.YFl(true);
    }

    private String YFl() {
        C6003tN c6003tN = this.f64431tN;
        return c6003tN == null ? "" : String.valueOf(c6003tN.YFl("adx_name"));
    }

    private String YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (String str2 : str.split("\\|")) {
            if (this.f64431tN.m57176Sg(str2)) {
                String strValueOf = String.valueOf(this.f64431tN.YFl(str2));
                if (!TextUtils.isEmpty(strValueOf)) {
                    return strValueOf;
                }
            }
        }
        return "";
    }

    private void YFl(qsH qsh) {
        if (qsh == null) {
            return;
        }
        int iM56895Sg = com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(com.bytedance.sdk.component.adexpress.AlY.YFl(), com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN() != null ? com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN().mo57051EH() : com.bytedance.sdk.component.adexpress.AlY.qsH.YFl(com.bytedance.sdk.component.adexpress.AlY.YFl()));
        YFl yFl = this.AlY;
        float fMin = yFl.f64435tN ? yFl.YFl : Math.min(yFl.YFl, iM56895Sg);
        if (this.AlY.f64434Sg == 0.0f) {
            qsh.m57175wN(fMin);
            qsh.m57167nc().m57294wN().m57249nc("auto");
            qsh.m57173vc(0.0f);
        } else {
            qsh.m57175wN(fMin);
            int iM56895Sg2 = com.bytedance.sdk.component.adexpress.AlY.qsH.m56895Sg(com.bytedance.sdk.component.adexpress.AlY.YFl(), com.bytedance.sdk.component.adexpress.AlY.qsH.m56894Sg(com.bytedance.sdk.component.adexpress.AlY.YFl()));
            YFl yFl2 = this.AlY;
            qsh.m57173vc(yFl2.f64435tN ? yFl2.f64434Sg : Math.min(yFl2.f64434Sg, iM56895Sg2));
            qsh.m57167nc().m57294wN().m57249nc("fixed");
        }
    }

    private void YFl(C6004vc c6004vc) {
        if (c6004vc == null) {
            return;
        }
        String strCfr = c6004vc.Cfr();
        if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
            String strM56897tN = com.bytedance.sdk.component.adexpress.AlY.qsH.m56897tN(com.bytedance.sdk.component.adexpress.AlY.YFl());
            if ("zh".equals(strM56897tN)) {
                strM56897tN = "cn";
            }
            if (!TextUtils.isEmpty(strM56897tN) && c6004vc.m57268vc() != null) {
                String strOptString = c6004vc.m57268vc().optString(strM56897tN);
                if (!TextUtils.isEmpty(strOptString)) {
                    strCfr = strOptString;
                }
            }
        }
        if (TextUtils.isEmpty(strCfr)) {
            return;
        }
        int iIndexOf = strCfr.indexOf("{{");
        int iIndexOf2 = strCfr.indexOf("}}");
        if (iIndexOf < 0 || iIndexOf2 < 0 || iIndexOf2 < iIndexOf) {
            c6004vc.YoT(strCfr);
            return;
        }
        String strYFl = YFl(strCfr.substring(iIndexOf + 2, iIndexOf2));
        StringBuilder sb = new StringBuilder(strCfr.substring(0, iIndexOf));
        if (!TextUtils.isEmpty(strYFl)) {
            sb.append(strYFl);
        }
        sb.append(strCfr.substring(iIndexOf2 + 2));
        c6004vc.YoT(sb.toString());
    }

    private void YFl(C6005wN c6005wN, int i3) {
        int iLastIndexOf;
        if (i3 == 5 || i3 == 15 || i3 == 50 || i3 == 154) {
            c6005wN.YFl("video");
            String strYFl = NjR.YFl("video");
            c6005wN.m57294wN().aIu(strYFl);
            String strYFl2 = NjR.YFl("video", "clickArea");
            if (!TextUtils.isEmpty(strYFl2)) {
                c6005wN.m57294wN().m57183EH(strYFl2);
                c6005wN.DSW().m57183EH(strYFl2);
            }
            c6005wN.DSW().aIu(strYFl);
            c6005wN.m57290Sg(strYFl);
            c6005wN.m57294wN().m57286zl();
            return;
        }
        c6005wN.YFl("image");
        String strYFl3 = NjR.YFl("image");
        C6004vc c6004vcM57294wN = c6005wN.m57294wN();
        c6004vcM57294wN.aIu(strYFl3);
        c6005wN.DSW().aIu(strYFl3);
        String strYFl4 = NjR.YFl("image", "clickArea");
        if (!TextUtils.isEmpty(strYFl4)) {
            c6004vcM57294wN.m57183EH(strYFl4);
            c6005wN.DSW().m57183EH(strYFl4);
        }
        JSONObject jSONObjectDBO = c6004vcM57294wN.dBO();
        if (jSONObjectDBO != null) {
            c6004vcM57294wN.VOe(jSONObjectDBO.optString("imageLottieTosPath"));
            c6004vcM57294wN.YoT(jSONObjectDBO.optBoolean("animationsLoop"));
            c6004vcM57294wN.m57214YI(jSONObjectDBO.optInt("lottieAppNameMaxLength"));
            c6004vcM57294wN.dXO(jSONObjectDBO.optInt("lottieAdDescMaxLength"));
            c6004vcM57294wN.m57192Ga(jSONObjectDBO.optInt("lottieAdTitleMaxLength"));
        }
        c6005wN.m57290Sg(strYFl3);
        if (strYFl3 != null && (iLastIndexOf = strYFl3.lastIndexOf(".")) > 0) {
            String strSubstring = strYFl3.substring(0, iLastIndexOf);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("width", YFl(strSubstring + ".width"));
                jSONObject.put("height", YFl(strSubstring + ".height"));
            } catch (JSONException unused) {
            }
            c6005wN.m57292tN(jSONObject.toString());
        }
        c6004vcM57294wN.m57223dc();
    }

    public qsH YFl(double d3, int i3, double d4, String str, C5982GA c5982ga) {
        JSONObject jSONObject;
        this.f64431tN.YFl();
        try {
            jSONObject = new JSONObject(this.f64432vc.f64170Sg);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        qsH qshYFl = YFl(AlY.YFl(this.YFl, jSONObject), (qsH) null);
        YFl(qshYFl);
        C6074wN c6074wN = new C6074wN(d3, i3, d4, str, c5982ga);
        C6074wN.YFl yFl = new C6074wN.YFl();
        YFl yFl2 = this.AlY;
        yFl.YFl = yFl2.YFl;
        yFl.f64438Sg = yFl2.f64434Sg;
        yFl.f64439tN = 0.0f;
        c6074wN.YFl(yFl);
        c6074wN.YFl(qshYFl, 0.0f, 0.0f);
        c6074wN.YFl();
        C6001Sg c6001Sg = c6074wN.YFl;
        if (c6001Sg.AlY == 65536.0f) {
            return null;
        }
        return c6001Sg.f64181vc;
    }

    public qsH YFl(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("values");
        NjR.YFl(strOptString, jSONObjectOptJSONObject);
        JSONObject jSONObjectYFl = NjR.YFl(strOptString, NjR.YFl(jSONObject.optJSONArray("sceneValues")), jSONObjectOptJSONObject);
        qsH qsh = new qsH();
        if (TextUtils.isEmpty(strOptString2)) {
            qsh.m57162Sg(String.valueOf(qsh.hashCode()));
        } else {
            qsh.m57162Sg(strOptString2);
        }
        if (jSONObjectOptJSONObject != null) {
            m57345Sg(qsh);
            qsh.m57170tN((float) jSONObjectOptJSONObject.optDouble("x"));
            qsh.AlY((float) jSONObjectOptJSONObject.optDouble("y"));
            qsh.m57175wN((float) jSONObjectOptJSONObject.optDouble("width"));
            qsh.m57173vc((float) jSONObjectOptJSONObject.optDouble("height"));
            qsh.DSW(jSONObjectOptJSONObject.optInt("remainWidth"));
            C6005wN c6005wN = new C6005wN();
            c6005wN.YFl(strOptString);
            c6005wN.m57290Sg(jSONObjectOptJSONObject.optString("data"));
            c6005wN.m57292tN(jSONObjectOptJSONObject.optString("dataExtraInfo"));
            C6004vc c6004vcYFl = C6004vc.YFl(jSONObjectOptJSONObject);
            c6005wN.YFl(c6004vcYFl);
            C6004vc c6004vcYFl2 = C6004vc.YFl(jSONObjectYFl);
            if (c6004vcYFl2 == null) {
                c6005wN.m57289Sg(c6004vcYFl);
            } else {
                c6005wN.m57289Sg(c6004vcYFl2);
            }
            YFl(c6004vcYFl);
            YFl(c6004vcYFl2);
            if (TextUtils.equals(strOptString, "video-image-budget") && (jSONObject2 = this.f64430Sg) != null) {
                YFl(c6005wN, jSONObject2.optInt("image_mode"));
            }
            String strM57288Sg = c6005wN.m57288Sg();
            C6004vc c6004vcM57294wN = c6005wN.m57294wN();
            if (DSW.containsKey(strM57288Sg) && !c6004vcM57294wN.m57212VB()) {
                c6004vcM57294wN.aIu(DSW.get(strM57288Sg));
            }
            String strM57291tN = c6004vcM57294wN.m57212VB() ? c6005wN.m57291tN() : YFl(c6005wN.m57291tN());
            if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg()) {
                if (TextUtils.equals(strM57288Sg, "star") || TextUtils.equals(strM57288Sg, "text_star")) {
                    strM57291tN = YFl("dynamic_creative.score_exact_i18n|");
                }
                if (TextUtils.equals(strM57288Sg, "score-count") || TextUtils.equals(strM57288Sg, "score-count-type-1") || TextUtils.equals(strM57288Sg, "score-count-type-2")) {
                    strM57291tN = YFl("dynamic_creative.comment_num_i18n|");
                }
                if ("root".equals(strM57288Sg) && c6004vcYFl.m57258qf()) {
                    strM57291tN = YFl("image.0.url");
                }
            }
            if (TextUtils.isEmpty(YFl()) || !(TextUtils.equals("logo-union", strOptString) || TextUtils.equals("logo", strOptString))) {
                c6005wN.m57290Sg(strM57291tN);
            } else {
                c6005wN.m57290Sg(strM57291tN + "adx:" + YFl());
            }
            qsh.YFl(c6005wN);
        }
        return qsh;
    }

    public qsH YFl(JSONObject jSONObject, qsH qsh) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("type");
        if (TextUtils.equals(strOptString, "custom-component-vessel")) {
            int iOptInt = jSONObject.optInt("componentId");
            if (this.f64432vc != null) {
                C6072tN c6072tN = new C6072tN();
                this.f64433wN = c6072tN;
                JSONObject jSONObjectYFl = c6072tN.YFl(this.f64432vc.YFl, iOptInt, jSONObject);
                if (jSONObjectYFl != null) {
                    jSONObject = jSONObjectYFl;
                }
            }
        }
        qsH qshYFl = YFl(jSONObject);
        qshYFl.YFl(qsh);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray == null) {
            qshYFl.YFl((List<qsH>) null);
            return qshYFl;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i3);
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList3 = new ArrayList();
                int iM57180Bn = TextUtils.equals(strOptString, "tag-group") ? qshYFl.m57167nc().m57294wN().m57180Bn() : jSONArrayOptJSONArray2.length();
                for (int i4 = 0; i4 < iM57180Bn; i4++) {
                    qsH qshYFl2 = YFl(jSONArrayOptJSONArray2.optJSONObject(i4), qshYFl);
                    if (com.bytedance.sdk.component.adexpress.AlY.m56889Sg() && "skip-with-time".equals(qshYFl.m57167nc().m57288Sg()) && !C14170v8.h.f104156T.equals(qshYFl.VOe()) && !TextUtils.isEmpty(qshYFl.VOe())) {
                        qshYFl2.m57171tN(qshYFl.VOe());
                    }
                    arrayList.add(qshYFl2);
                    arrayList3.add(qshYFl2);
                }
                arrayList2.add(arrayList3);
            }
        }
        if (arrayList.size() > 0) {
            qshYFl.YFl(arrayList);
        }
        if (arrayList2.size() > 0) {
            qshYFl.m57163Sg(arrayList2);
        }
        return qshYFl;
    }
}
