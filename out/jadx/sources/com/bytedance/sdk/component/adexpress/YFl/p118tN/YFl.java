package com.bytedance.sdk.component.adexpress.YFl.p118tN;

import android.text.TextUtils;
import android.util.Pair;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {
    private List<C28277YFl> AlY;

    /* JADX INFO: renamed from: Sg */
    private String f64160Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private String f64161tN;

    /* JADX INFO: renamed from: vc */
    private Map<String, YFl> f64162vc = new ConcurrentHashMap();

    /* JADX INFO: renamed from: wN */
    private C5999Sg f64163wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.YFl.tN.YFl$Sg */
    public static class C5999Sg {

        /* JADX INFO: renamed from: Sg */
        private String f64164Sg;
        private String YFl;

        /* JADX INFO: renamed from: tN */
        private List<Pair<String, String>> f64165tN;

        /* JADX INFO: renamed from: Sg */
        public List<Pair<String, String>> m57078Sg() {
            return this.f64165tN;
        }

        /* JADX INFO: renamed from: Sg */
        public void m57079Sg(String str) {
            this.f64164Sg = str;
        }

        public String YFl() {
            return this.YFl;
        }

        public void YFl(String str) {
            this.YFl = str;
        }

        public void YFl(List<Pair<String, String>> list) {
            this.f64165tN = list;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.YFl.tN.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes5.dex */
    public static class C28277YFl {

        /* JADX INFO: renamed from: Sg */
        private String f64166Sg;
        private String YFl;

        /* JADX INFO: renamed from: tN */
        private int f64167tN;

        /* JADX INFO: renamed from: Sg */
        public String m57080Sg() {
            return this.f64166Sg;
        }

        /* JADX INFO: renamed from: Sg */
        public void m57081Sg(String str) {
            this.f64166Sg = str;
        }

        public String YFl() {
            return this.YFl;
        }

        public void YFl(int i3) {
            this.f64167tN = i3;
        }

        public void YFl(String str) {
            this.YFl = str;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C28277YFl)) {
                return super.equals(obj);
            }
            String str2 = this.YFl;
            if (str2 != null) {
                C28277YFl c28277YFl = (C28277YFl) obj;
                if (str2.equals(c28277YFl.YFl()) && (str = this.f64166Sg) != null && str.equals(c28277YFl.m57080Sg())) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: tN */
        public int m57082tN() {
            return this.f64167tN;
        }
    }

    public static YFl AlY(String str) {
        if (str == null) {
            return null;
        }
        try {
            return YFl(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public static YFl YFl(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return null;
        }
        YFl yFl = new YFl();
        yFl.YFl(jSONObject.optString("name"));
        yFl.m57072Sg(jSONObject.optString("version"));
        yFl.m57074tN(jSONObject.optString(C14170v8.h.f104162Z));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                C28277YFl c28277YFl = new C28277YFl();
                c28277YFl.YFl(jSONObjectOptJSONObject2.optString("url"));
                c28277YFl.m57081Sg(jSONObjectOptJSONObject2.optString("md5"));
                c28277YFl.YFl(jSONObjectOptJSONObject2.optInt(AppLovinEventTypes.USER_COMPLETED_LEVEL));
                arrayList.add(c28277YFl);
            }
        }
        yFl.YFl(arrayList);
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("engines");
            if (jSONObjectOptJSONObject3 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    YFl YFl = YFl(jSONObjectOptJSONObject3.optJSONObject(next));
                    if (YFl != null) {
                        yFl.YFl().put(next, YFl);
                    }
                }
            }
        } catch (Exception e3) {
            e3.getMessage();
        }
        if (jSONObject.has("resources_archive") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            C5999Sg c5999Sg = new C5999Sg();
            c5999Sg.YFl(jSONObjectOptJSONObject.optString("url"));
            c5999Sg.m57079Sg(jSONObjectOptJSONObject.optString("md5"));
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("map");
            if (jSONObjectOptJSONObject4 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    arrayList2.add(new Pair<>(next2, jSONObjectOptJSONObject4.optString(next2)));
                }
                c5999Sg.YFl(arrayList2);
            }
            yFl.YFl(c5999Sg);
        }
        if (yFl.DSW()) {
            return yFl;
        }
        return null;
    }

    public String AlY() {
        return this.f64161tN;
    }

    public boolean DSW() {
        return (TextUtils.isEmpty(AlY()) || TextUtils.isEmpty(m57073tN()) || TextUtils.isEmpty(m57071Sg())) ? false : true;
    }

    public String NjR() {
        JSONObject jSONObjectQsH;
        if (!DSW() || (jSONObjectQsH = qsH()) == null) {
            return null;
        }
        return jSONObjectQsH.toString();
    }

    /* JADX INFO: renamed from: Sg */
    public String m57071Sg() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57072Sg(String str) {
        this.f64160Sg = str;
    }

    public Map<String, YFl> YFl() {
        return this.f64162vc;
    }

    public void YFl(C5999Sg c5999Sg) {
        this.f64163wN = c5999Sg;
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    public void YFl(List<C28277YFl> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.AlY = list;
    }

    public JSONObject qsH() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", m57071Sg());
            jSONObject.putOpt("version", m57073tN());
            jSONObject.putOpt(C14170v8.h.f104162Z, AlY());
            JSONArray jSONArray = new JSONArray();
            if (m57075vc() != null) {
                for (C28277YFl c28277YFl : m57075vc()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c28277YFl.YFl());
                    jSONObject2.putOpt("md5", c28277YFl.m57080Sg());
                    jSONObject2.putOpt(AppLovinEventTypes.USER_COMPLETED_LEVEL, Integer.valueOf(c28277YFl.m57082tN()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.f64162vc.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z2 = false;
                for (String str : this.f64162vc.keySet()) {
                    YFl yFl = this.f64162vc.get(str);
                    if (yFl != null) {
                        jSONObject3.put(str, yFl.qsH());
                        z2 = true;
                    }
                }
                if (z2) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            C5999Sg c5999SgM57076wN = m57076wN();
            if (c5999SgM57076wN != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", c5999SgM57076wN.YFl);
                jSONObject4.put("md5", c5999SgM57076wN.f64164Sg);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> listM57078Sg = c5999SgM57076wN.m57078Sg();
                if (listM57078Sg != null) {
                    for (Pair<String, String> pair : listM57078Sg) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: tN */
    public String m57073tN() {
        return this.f64160Sg;
    }

    /* JADX INFO: renamed from: tN */
    public void m57074tN(String str) {
        this.f64161tN = str;
    }

    /* JADX INFO: renamed from: vc */
    public List<C28277YFl> m57075vc() {
        if (this.AlY == null) {
            this.AlY = new ArrayList();
        }
        return this.AlY;
    }

    /* JADX INFO: renamed from: wN */
    public C5999Sg m57076wN() {
        return this.f64163wN;
    }
}
