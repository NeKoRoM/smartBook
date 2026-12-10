package com.bytedance.sdk.component.YFl;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.component.YFl.EH */
/* JADX INFO: loaded from: classes2.dex */
public final class C5960EH {
    private final Map<String, Object> YFl = new ConcurrentHashMap();

    private C5960EH() {
    }

    public static C5960EH YFl() {
        return new C5960EH();
    }

    /* JADX INFO: renamed from: Sg */
    public String m56868Sg() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : this.YFl.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return "";
        }
    }

    public C5960EH YFl(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            this.YFl.put(str, obj);
        }
        return this;
    }
}
