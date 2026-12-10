package com.google.firebase.remoteconfig.internal;

import android.os.Bundle;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class Personalization {

    /* JADX INFO: renamed from: a */
    private final Provider f92014a;

    /* JADX INFO: renamed from: b */
    private final Map f92015b = Collections.synchronizedMap(new HashMap());

    public Personalization(Provider provider) {
        this.f92014a = provider;
    }

    /* JADX INFO: renamed from: a */
    public void m86631a(String str, ConfigContainer configContainer) {
        JSONObject jSONObjectOptJSONObject;
        AnalyticsConnector analyticsConnector = (AnalyticsConnector) this.f92014a.get();
        if (analyticsConnector == null) {
            return;
        }
        JSONObject jSONObjectM86488i = configContainer.m86488i();
        if (jSONObjectM86488i.length() < 1) {
            return;
        }
        JSONObject jSONObjectM86486g = configContainer.m86486g();
        if (jSONObjectM86486g.length() >= 1 && (jSONObjectOptJSONObject = jSONObjectM86488i.optJSONObject(str)) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("choiceId");
            if (strOptString.isEmpty()) {
                return;
            }
            synchronized (this.f92015b) {
                try {
                    if (strOptString.equals(this.f92015b.get(str))) {
                        return;
                    }
                    this.f92015b.put(str, strOptString);
                    Bundle bundle = new Bundle();
                    bundle.putString("arm_key", str);
                    bundle.putString("arm_value", jSONObjectM86486g.optString(str));
                    bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                    bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                    bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                    analyticsConnector.mo82350a("fp", "personalization_assignment", bundle);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_fpid", strOptString);
                    analyticsConnector.mo82350a("fp", "_fpc", bundle2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
