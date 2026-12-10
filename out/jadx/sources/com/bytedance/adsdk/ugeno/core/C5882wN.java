package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.DSW.C5842Sg;
import com.bytedance.adsdk.ugeno.p106tN.C5888Sg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.wN */
/* JADX INFO: loaded from: classes4.dex */
public class C5882wN {
    private JSONObject AlY;
    private boolean DSW;

    /* JADX INFO: renamed from: Sg */
    private JSONObject f63671Sg;
    private JSONObject YFl;

    /* JADX INFO: renamed from: tN */
    private String f63672tN;

    /* JADX INFO: renamed from: vc */
    private JSONObject f63673vc;

    /* JADX INFO: renamed from: wN */
    private String f63674wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.wN$YFl */
    /* JADX INFO: loaded from: classes11.dex */
    public static class YFl {
        private List<YFl> AlY;
        private String DSW;

        /* JADX INFO: renamed from: Sg */
        private String f63675Sg;
        private String YFl;

        /* JADX INFO: renamed from: tN */
        private JSONObject f63676tN;

        /* JADX INFO: renamed from: vc */
        private String f63677vc;

        /* JADX INFO: renamed from: wN */
        private YFl f63678wN;

        public JSONObject AlY() {
            return this.f63676tN;
        }

        /* JADX INFO: renamed from: Sg */
        public String m56606Sg() {
            return this.f63677vc;
        }

        public String YFl() {
            return this.YFl;
        }

        public void YFl(YFl yFl) {
            if (this.AlY == null) {
                this.AlY = new ArrayList();
            }
            this.AlY.add(yFl);
        }

        /* JADX INFO: renamed from: tN */
        public String m56607tN() {
            return this.f63675Sg;
        }

        public String toString() {
            return "UGNode{id='" + this.YFl + "', name='" + this.f63675Sg + "'}";
        }

        /* JADX INFO: renamed from: wN */
        public List<YFl> m56608wN() {
            return this.AlY;
        }
    }

    public C5882wN(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    public C5882wN(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (jSONObject != null) {
            if (jSONObject.has("body")) {
                this.YFl = jSONObject.optJSONObject("body");
            } else {
                this.YFl = jSONObject.optJSONObject("main_template");
            }
            this.f63671Sg = jSONObject.optJSONObject("sub_templates");
            JSONObject jSONObjectOptJSONObject = jSONObject.has("meta") ? jSONObject.optJSONObject("meta") : jSONObject.optJSONObject("template_info");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObject.has("body")) {
                    this.DSW = true;
                    String strOptString = jSONObjectOptJSONObject.optString("version");
                    this.f63672tN = strOptString;
                    if (TextUtils.isEmpty(strOptString)) {
                        this.f63672tN = "3.0";
                    }
                } else {
                    this.f63672tN = jSONObjectOptJSONObject.optString("sdk_version");
                }
                if (jSONObjectOptJSONObject.has("adType")) {
                    this.f63674wN = jSONObjectOptJSONObject.optString("adType");
                }
            } else if (jSONObject.has("body")) {
                this.f63672tN = "3.0";
                this.DSW = true;
            }
            this.AlY = jSONObject2;
            this.f63673vc = jSONObject3;
        }
    }

    private YFl YFl(JSONObject jSONObject, YFl yFl) {
        YFl YFl2;
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.has("type") ? jSONObject.optString("type") : jSONObject.optString("name");
        String strOptString2 = jSONObject.optString("id");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.equals(next, "children")) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
        YFl yFl2 = new YFl();
        yFl2.YFl = strOptString2;
        if (this.DSW && TextUtils.equals("Video", strOptString)) {
            yFl2.f63675Sg = strOptString + "V3";
        } else {
            yFl2.f63675Sg = strOptString;
        }
        yFl2.f63676tN = jSONObject2;
        yFl2.f63678wN = yFl;
        yFl2.f63677vc = this.f63672tN;
        yFl2.DSW = this.f63674wN;
        if (TextUtils.equals(strOptString, "CustomComponent")) {
            YFl(jSONObject, yFl2.f63676tN);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                String strOptString3 = jSONObject.has("type") ? jSONObject.optString("type") : jSONObject.optString("name");
                String strYFl = C5888Sg.YFl(jSONObjectOptJSONObject.optString("id"), this.AlY);
                if (TextUtils.equals(strOptString3, "Template")) {
                    JSONObject jSONObject3 = this.f63671Sg;
                    if (jSONObject3 != null) {
                        jSONObjectOptJSONObject = jSONObject3.optJSONObject(strYFl);
                        YFl2 = YFl(jSONObjectOptJSONObject, yFl2);
                    } else {
                        YFl2 = null;
                    }
                } else {
                    YFl2 = YFl(jSONObjectOptJSONObject, yFl2);
                }
                if (YFl2 != null) {
                    yFl2.YFl(YFl2);
                }
            }
        }
        return yFl2;
    }

    private void YFl(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.f63673vc == null || jSONObject2 == null) {
            return;
        }
        try {
            String strOptString = this.f63673vc.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(strOptString);
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("targetProps");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectOptJSONObject.opt(next);
                    if (!TextUtils.equals(next, "events") || !jSONObject3.has("events")) {
                        jSONObject3.put(next, objOpt);
                    } else if (objOpt instanceof JSONArray) {
                        C5842Sg.YFl(jSONObject3.optJSONArray("events"), (JSONArray) objOpt);
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                jSONArrayOptJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", jSONArrayOptJSONArray);
            }
        } catch (JSONException unused) {
        }
    }

    public static boolean YFl(YFl yFl) {
        return (yFl == null || yFl.f63676tN == null) ? false : true;
    }

    public boolean AlY() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: Sg */
    public String m56601Sg() {
        return this.f63672tN;
    }

    public YFl YFl() {
        return YFl(this.YFl, (YFl) null);
    }

    /* JADX INFO: renamed from: tN */
    public List<YFl> m56602tN() {
        if (this.f63671Sg == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = this.f63671Sg.keys();
        while (itKeys.hasNext()) {
            YFl YFl2 = YFl(this.f63671Sg.optJSONObject(itKeys.next()), (YFl) null);
            if (YFl2 != null) {
                arrayList.add(YFl2);
            }
        }
        return arrayList;
    }
}
