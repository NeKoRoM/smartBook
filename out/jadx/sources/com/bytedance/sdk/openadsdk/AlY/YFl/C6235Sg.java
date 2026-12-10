package com.bytedance.sdk.openadsdk.AlY.YFl;

import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YFl.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C6235Sg {
    public int AlY;
    public AtomicInteger YFl = new AtomicInteger(0);

    /* JADX INFO: renamed from: Sg */
    public AtomicInteger f64971Sg = new AtomicInteger(0);

    /* JADX INFO: renamed from: tN */
    public AtomicLong f64972tN = new AtomicLong(0);

    /* JADX INFO: renamed from: wN */
    public AtomicInteger f64974wN = new AtomicInteger(0);

    /* JADX INFO: renamed from: vc */
    public Map<Integer, Integer> f64973vc = new HashMap();
    public AtomicBoolean DSW = new AtomicBoolean(false);

    public C6235Sg(int i3) {
        this.AlY = i3;
    }

    /* JADX INFO: renamed from: Sg */
    JSONObject m57862Sg() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.YFl.get());
            jSONObject.put(C14170v8.f.f104067e, this.f64971Sg.get());
            jSONObject.put("type", this.AlY);
            jSONObject.put("time", this.f64974wN.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    JSONObject YFl() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.YFl.get());
            jSONObject.put(C14170v8.f.f104067e, this.f64971Sg.get());
            jSONObject.put("type", this.AlY);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.f64972tN.get() / ((long) this.YFl.get()));
            JSONObject jSONObject2 = new JSONObject();
            if (this.f64973vc.size() > 0) {
                for (Map.Entry<Integer, Integer> entry : this.f64973vc.entrySet()) {
                    jSONObject2.put(String.valueOf(entry.getKey()), entry.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
