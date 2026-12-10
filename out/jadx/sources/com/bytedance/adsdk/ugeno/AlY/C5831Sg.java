package com.bytedance.adsdk.ugeno.AlY;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.AlY.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C5831Sg {

    /* JADX INFO: renamed from: Sg */
    private List<YFl> f63424Sg;
    private YFl YFl;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.AlY.Sg$YFl */
    /* JADX INFO: loaded from: classes3.dex */
    public static class YFl {

        /* JADX INFO: renamed from: Sg */
        private String f63425Sg;
        private String YFl = "global";

        /* JADX INFO: renamed from: tN */
        private Map<String, String> f63426tN;

        /* JADX INFO: renamed from: Sg */
        public String m56472Sg() {
            return this.f63425Sg;
        }

        /* JADX INFO: renamed from: Sg */
        public void m56473Sg(String str) {
            this.f63425Sg = str;
        }

        public String YFl() {
            return this.YFl;
        }

        public void YFl(String str) {
            this.YFl = str;
        }

        public void YFl(Map<String, String> map) {
            this.f63426tN = map;
        }

        /* JADX INFO: renamed from: tN */
        public Map<String, String> m56474tN() {
            return this.f63426tN;
        }

        public String toString() {
            return "Action{scheme='" + this.YFl + "', name='" + this.f63425Sg + "', params=" + this.f63426tN + '}';
        }
    }

    public static C5831Sg YFl(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        C5831Sg c5831Sg = new C5831Sg();
        String strOptString = jSONObject.optString("on");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("handlers");
        c5831Sg.YFl = qsH.YFl(strOptString, jSONObject2);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            YFl YFl2 = qsH.YFl(jSONArrayOptJSONArray.optString(i3), jSONObject2);
            if (YFl2 != null) {
                arrayList.add(YFl2);
            }
        }
        c5831Sg.f63424Sg = arrayList;
        return c5831Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public List<YFl> m56471Sg() {
        return this.f63424Sg;
    }

    public YFl YFl() {
        return this.YFl;
    }
}
