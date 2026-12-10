package com.bytedance.sdk.openadsdk.core.YoT;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public class YFl {
    private String AlY;
    private String DSW;

    /* JADX INFO: renamed from: EH */
    private String f66373EH;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    C6647Sg f66375Sg;

    /* JADX INFO: renamed from: eT */
    private String f66376eT;

    /* JADX INFO: renamed from: nc */
    private int f66377nc;
    private double qsH;

    /* JADX INFO: renamed from: tN */
    C6655tN f66378tN;

    /* JADX INFO: renamed from: vc */
    private String f66379vc;

    /* JADX INFO: renamed from: wN */
    private String f66380wN;
    AlY YFl = new AlY(this);
    private final Set<C6654nc> YoT = new HashSet();

    /* JADX INFO: renamed from: GA */
    private String f66374GA = "VAST_ACTION_BUTTON";
    private boolean pDU = false;

    public static YFl YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        YFl yFl = new YFl();
        yFl.YFl.YFl(jSONObject.optJSONObject("videoTrackers"));
        yFl.f66375Sg = C6647Sg.YFl(jSONObject.optJSONObject("vastIcon"));
        yFl.f66378tN = C6655tN.m59031Sg(jSONObject.optJSONObject("endCard"));
        yFl.AlY = jSONObject.optString("title");
        yFl.f66380wN = jSONObject.optString("description");
        yFl.f66379vc = jSONObject.optString("clickThroughUrl");
        yFl.DSW = jSONObject.optString("videoUrl");
        yFl.qsH = jSONObject.optDouble("videDuration");
        yFl.f66376eT = jSONObject.optString("tag");
        yFl.NjR = jSONObject.optInt("videoWidth");
        yFl.NjR = jSONObject.optInt("videoHeight");
        yFl.YoT.addAll(C6654nc.YFl(jSONObject.optJSONArray("viewabilityVendor")));
        return yFl;
    }

    private JSONArray rkt() {
        JSONArray jSONArray = new JSONArray();
        for (C6654nc c6654nc : this.YoT) {
            if (c6654nc != null) {
                jSONArray.put(c6654nc.AlY());
            }
        }
        return jSONArray;
    }

    public String AlY() {
        return this.AlY;
    }

    public void AlY(String str) {
        this.DSW = str;
    }

    public String DSW() {
        return this.DSW;
    }

    public void DSW(String str) {
        this.f66373EH = str;
    }

    /* JADX INFO: renamed from: EH */
    public void m59008EH() {
        this.pDU = true;
    }

    /* JADX INFO: renamed from: GA */
    public int m59009GA() {
        return this.f66377nc;
    }

    public String NjR() {
        C6655tN c6655tN;
        String str = this.f66379vc;
        if (!TextUtils.isEmpty(this.f66373EH)) {
            String str2 = this.f66373EH;
            this.f66373EH = null;
            return str2;
        }
        String str3 = this.f66374GA;
        str3.hashCode();
        if (str3.equals("VAST_ICON")) {
            C6647Sg c6647Sg = this.f66375Sg;
            if (c6647Sg != null && !TextUtils.isEmpty(c6647Sg.qsH)) {
                str = this.f66375Sg.qsH;
            }
        } else if (str3.equals("VAST_END_CARD") && (c6655tN = this.f66378tN) != null && !TextUtils.isEmpty(c6655tN.qsH)) {
            str = this.f66378tN.qsH;
        }
        this.f66374GA = "VAST_ACTION_BUTTON";
        return str;
    }

    /* JADX INFO: renamed from: Sg */
    public C6647Sg m59010Sg() {
        return this.f66375Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59011Sg(int i3) {
        this.f66377nc = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59012Sg(String str) {
        this.f66380wN = str;
    }

    public AlY YFl() {
        return this.YFl;
    }

    public void YFl(double d3) {
        this.qsH = d3;
    }

    public void YFl(int i3) {
        this.NjR = i3;
    }

    public void YFl(C6647Sg c6647Sg) {
        if (c6647Sg != null) {
            c6647Sg.YFl(this.DSW);
        }
        this.f66375Sg = c6647Sg;
    }

    public void YFl(C6655tN c6655tN) {
        if (c6655tN != null) {
            c6655tN.YFl(this.DSW);
        }
        this.f66378tN = c6655tN;
    }

    public void YFl(Wwa wwa) {
        this.YFl.YFl(wwa);
        C6647Sg c6647Sg = this.f66375Sg;
        if (c6647Sg != null) {
            c6647Sg.YFl(wwa);
        }
        C6655tN c6655tN = this.f66378tN;
        if (c6655tN != null) {
            c6655tN.YFl(wwa);
        }
    }

    public void YFl(String str) {
        this.AlY = str;
    }

    public void YFl(Set<C6654nc> set) {
        if (set == null || set.size() <= 0) {
            return;
        }
        this.YoT.addAll(set);
    }

    public int YoT() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: eT */
    public String m59013eT() {
        return this.f66376eT;
    }

    /* JADX INFO: renamed from: nc */
    public JSONObject m59014nc() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("videoTrackers", this.YFl.YFl());
        C6647Sg c6647Sg = this.f66375Sg;
        if (c6647Sg != null) {
            jSONObject.put("vastIcon", c6647Sg.YFl());
        }
        C6655tN c6655tN = this.f66378tN;
        if (c6655tN != null) {
            jSONObject.put("endCard", c6655tN.YFl());
        }
        jSONObject.put("title", this.AlY);
        jSONObject.put("description", this.f66380wN);
        jSONObject.put("clickThroughUrl", this.f66379vc);
        jSONObject.put("videoUrl", this.DSW);
        jSONObject.put("videDuration", this.qsH);
        jSONObject.put("tag", this.f66376eT);
        jSONObject.put("videoWidth", this.NjR);
        jSONObject.put("videoHeight", this.f66377nc);
        jSONObject.put("viewabilityVendor", rkt());
        return jSONObject;
    }

    public Set<C6654nc> pDU() {
        return this.YoT;
    }

    public double qsH() {
        return this.qsH;
    }

    /* JADX INFO: renamed from: tN */
    public C6655tN m59015tN() {
        return this.f66378tN;
    }

    /* JADX INFO: renamed from: tN */
    public void m59016tN(String str) {
        this.f66379vc = str;
    }

    /* JADX INFO: renamed from: vc */
    public String m59017vc() {
        return this.f66379vc;
    }

    /* JADX INFO: renamed from: vc */
    public void m59018vc(String str) {
        this.f66376eT = str;
        this.YFl.YFl(str);
    }

    /* JADX INFO: renamed from: wN */
    public String m59019wN() {
        return this.f66380wN;
    }

    /* JADX INFO: renamed from: wN */
    public void m59020wN(String str) {
        this.f66374GA = str;
    }
}
