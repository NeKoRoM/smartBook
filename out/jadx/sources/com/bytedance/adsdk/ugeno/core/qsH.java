package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class qsH {
    private Map<String, Object> AlY;

    /* JADX INFO: renamed from: Sg */
    private JSONObject f63669Sg;
    private Context YFl;

    /* JADX INFO: renamed from: tN */
    private JSONObject f63670tN;

    /* JADX INFO: renamed from: Sg */
    public Map<String, Object> m56599Sg() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56600Sg(JSONObject jSONObject) {
        this.f63670tN = jSONObject;
    }

    public JSONObject YFl() {
        return this.f63670tN;
    }

    public void YFl(Context context) {
        this.YFl = context;
    }

    public void YFl(Map<String, Object> map) {
        this.AlY = map;
    }

    public void YFl(JSONObject jSONObject) {
        this.f63669Sg = jSONObject;
    }
}
