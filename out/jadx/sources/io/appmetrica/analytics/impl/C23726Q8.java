package io.appmetrica.analytics.impl;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Q8 */
/* JADX INFO: loaded from: classes5.dex */
public final class C23726Q8 {

    /* JADX INFO: renamed from: a */
    public final C24482tn f163754a;

    public C23726Q8(C24482tn c24482tn) {
        this.f163754a = c24482tn;
    }

    /* JADX INFO: renamed from: a */
    public final void m144491a(int i3, long j3) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        C24482tn c24482tn = this.f163754a;
        synchronized (c24482tn) {
            jSONObjectOptJSONObject = c24482tn.f165794a.m145906a().optJSONObject("numbers_of_type");
        }
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put(String.valueOf(i3), j3);
        this.f163754a.m145853a(jSONObjectOptJSONObject);
    }
}
