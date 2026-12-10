package com.bytedance.sdk.openadsdk.core.model;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.wN */
/* JADX INFO: loaded from: classes5.dex */
public class C6736wN {
    private int AlY;
    private int DSW;

    /* JADX INFO: renamed from: Sg */
    private int f66813Sg;
    private int YFl;

    /* JADX INFO: renamed from: tN */
    private List<Integer> f66814tN;

    /* JADX INFO: renamed from: vc */
    private int f66815vc;

    /* JADX INFO: renamed from: wN */
    private List<String> f66816wN;

    public int AlY() {
        return this.YFl;
    }

    public void AlY(int i3) {
        this.f66813Sg = i3;
    }

    public int DSW() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public int m59509Sg() {
        int i3 = this.DSW;
        if (i3 >= 2) {
            return i3;
        }
        return 0;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59510Sg(int i3) {
        this.DSW = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59511Sg(List<Integer> list) {
        this.f66814tN = list;
    }

    public void YFl(int i3) {
        this.f66815vc = i3;
    }

    public void YFl(List<String> list) {
        this.f66816wN = list;
    }

    public boolean YFl() {
        return this.f66815vc == 1;
    }

    public JSONObject qsH() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interceptor_x", this.YFl);
            jSONObject.put("interceptor_y", this.f66813Sg);
            if (this.f66814tN != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Integer> it = this.f66814tN.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().intValue());
                }
                jSONObject.put("interceptor_page", jSONArray);
            }
            jSONObject.put("interceptor_interval_time", this.AlY);
            if (this.f66816wN != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it2 = this.f66816wN.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.put("url_regular", jSONArray2);
            }
            jSONObject.put("is_act", this.f66815vc);
            jSONObject.put("boc_index", this.DSW);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: tN */
    public List<String> m59512tN() {
        return this.f66816wN;
    }

    /* JADX INFO: renamed from: tN */
    public void m59513tN(int i3) {
        this.YFl = i3;
    }

    /* JADX INFO: renamed from: vc */
    public List<Integer> m59514vc() {
        return this.f66814tN;
    }

    /* JADX INFO: renamed from: wN */
    public int m59515wN() {
        return this.f66813Sg;
    }

    /* JADX INFO: renamed from: wN */
    public void m59516wN(int i3) {
        this.AlY = i3;
    }
}
