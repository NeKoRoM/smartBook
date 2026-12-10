package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.adexpress.YFl.p117Sg.C5991Sg;
import com.bytedance.sdk.openadsdk.core.C6638Sg;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class YFl {
    private C28309YFl AlY;
    private long NjR;

    /* JADX INFO: renamed from: Sg */
    private int f66708Sg;
    private String YFl;
    private int YoT;

    /* JADX INFO: renamed from: nc */
    private boolean f66710nc;
    private String qsH;

    /* JADX INFO: renamed from: tN */
    private String f66711tN;

    /* JADX INFO: renamed from: wN */
    private boolean f66713wN;

    /* JADX INFO: renamed from: vc */
    private List<Wwa> f66712vc = new ArrayList();
    private List<qsH> DSW = new ArrayList();

    /* JADX INFO: renamed from: eT */
    private volatile boolean f66709eT = false;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes10.dex */
    public static class C28309YFl extends Wwa.YFl {
        private int YFl;

        public static C28309YFl YFl(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C28309YFl c28309YFl = new C28309YFl();
            c28309YFl.m59396tN(jSONObject.optString("id"));
            c28309YFl.AlY(jSONObject.optString("md5"));
            c28309YFl.m59400wN(jSONObject.optString("url"));
            c28309YFl.m59398vc(jSONObject.optString("data"));
            c28309YFl.DSW(jSONObject.optString("diff_data"));
            c28309YFl.m59389Sg(jSONObject.optString("version"));
            c28309YFl.qsH(jSONObject.optString("dynamic_creative"));
            c28309YFl.YFl(jSONObject.optInt("count_down_time"));
            if (YFl(c28309YFl)) {
                return c28309YFl;
            }
            return null;
        }

        private static boolean YFl(C28309YFl c28309YFl) {
            return (c28309YFl == null || TextUtils.isEmpty(c28309YFl.m59397vc()) || TextUtils.isEmpty(c28309YFl.qsH())) ? false : true;
        }

        /* JADX INFO: renamed from: Sg */
        public JSONObject m59411Sg() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", m59397vc());
                jSONObject.put("md5", DSW());
                jSONObject.put("url", qsH());
                jSONObject.put("data", NjR());
                jSONObject.put("diff_data", m59393nc());
                jSONObject.put("version", m59399wN());
                jSONObject.put("dynamic_creative", m59390eT());
                jSONObject.put("count_down_time", YFl());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        public int YFl() {
            return this.YFl;
        }

        public void YFl(int i3) {
            this.YFl = i3;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static YFl m59401Sg(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            YFl yFl = new YFl();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("choose_ui_data");
            if (jSONObjectOptJSONObject != null) {
                yFl.YFl(jSONObjectOptJSONObject);
            }
            yFl.m59403Sg(jSONObject.optInt("multi_ad_style", 0));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    Wwa wwaYFl = C6638Sg.YFl(jSONArrayOptJSONArray.optJSONObject(i3));
                    if (wwaYFl != null) {
                        wwaYFl.NjR(yFl.m59405eT());
                        arrayList.add(wwaYFl);
                    }
                }
                yFl.YFl(arrayList);
            }
            yFl.YFl(jSONObject.optBoolean("is_choose_ad_original", false));
            yFl.YFl(jSONObject.optString(CommonUrlParts.REQUEST_ID, ""));
            return yFl;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("AdInfo", "fromJson: ", th);
            return null;
        }
    }

    public static Map<String, Wwa> YFl(YFl yFl) {
        if (yFl == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (Wwa wwa : yFl.m59407tN()) {
            if (!TextUtils.isEmpty(wwa.DjU())) {
                map.put(wwa.DjU(), wwa);
            }
        }
        if (map.size() != 0) {
            return map;
        }
        return null;
    }

    public boolean AlY() {
        List<Wwa> list = this.f66712vc;
        return list != null && list.size() > 0;
    }

    public boolean DSW() {
        return this.f66710nc;
    }

    public boolean NjR() {
        return this.f66709eT;
    }

    /* JADX INFO: renamed from: Sg */
    public int m59402Sg() {
        return this.f66708Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59403Sg(int i3) {
        this.YoT = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59404Sg(String str) {
        this.f66711tN = str;
    }

    public String YFl() {
        Wwa wwaM59410wN = m59410wN();
        return wwaM59410wN != null ? wwaM59410wN.ivp() : "";
    }

    public void YFl(int i3) {
        this.f66708Sg = i3;
    }

    public void YFl(long j3) {
        this.NjR = j3;
    }

    public void YFl(Wwa wwa) {
        this.f66712vc.add(wwa);
    }

    public void YFl(C28309YFl c28309YFl) {
        this.AlY = c28309YFl;
        if (c28309YFl == null) {
            return;
        }
        C5991Sg.YFl(Wwa.YFl.YFl(c28309YFl, ""));
    }

    public void YFl(qsH qsh) {
        this.DSW.add(qsh);
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    public void YFl(List<Wwa> list) {
        this.f66712vc = list;
    }

    public void YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        YFl(C28309YFl.YFl(jSONObject.optJSONObject("tpl_info")));
    }

    public void YFl(boolean z2) {
        this.f66710nc = z2;
    }

    @Nullable
    public JSONObject YoT() {
        try {
            JSONObject jSONObject = new JSONObject();
            C28309YFl c28309YFlQsH = qsH();
            if (c28309YFlQsH != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObjectM59411Sg = c28309YFlQsH.m59411Sg();
                if (jSONObjectM59411Sg != null) {
                    jSONObject2.put("tpl_info", jSONObjectM59411Sg);
                    jSONObject.put("choose_ui_data", jSONObject2);
                }
            }
            List<Wwa> list = this.f66712vc;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i3 = 0; i3 < this.f66712vc.size(); i3++) {
                    jSONArray.put(this.f66712vc.get(i3).mo59336ni());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("is_choose_ad_original", this.f66710nc);
            jSONObject.put("multi_ad_style", this.YoT);
            jSONObject.put(CommonUrlParts.REQUEST_ID, this.YFl);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("AdInfo", "toJsonObj: ", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: eT */
    public boolean m59405eT() {
        return this.YoT == 1;
    }

    /* JADX INFO: renamed from: nc */
    public void m59406nc() {
        this.f66709eT = false;
    }

    public C28309YFl qsH() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: tN */
    public List<Wwa> m59407tN() {
        return this.f66712vc;
    }

    /* JADX INFO: renamed from: tN */
    public void m59408tN(String str) {
        this.qsH = str;
    }

    /* JADX INFO: renamed from: vc */
    public boolean m59409vc() {
        if (qsH() == null || m59407tN() == null || m59407tN().size() <= 1) {
            this.f66713wN = false;
            YFl((C28309YFl) null);
        } else {
            this.f66713wN = true;
        }
        return this.f66713wN;
    }

    /* JADX INFO: renamed from: wN */
    public Wwa m59410wN() {
        if (this.f66712vc.size() > 0) {
            return this.f66712vc.get(0);
        }
        return null;
    }
}
