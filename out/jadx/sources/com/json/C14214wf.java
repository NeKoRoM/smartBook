package com.json;

import android.util.Base64;
import com.json.mediationsdk.logger.IronLog;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.wf */
/* JADX INFO: loaded from: classes9.dex */
public class C14214wf implements InterfaceC13660ke {
    @Override // com.json.InterfaceC13660ke
    /* JADX INFO: renamed from: a */
    public String mo95702a(Map<String, Object> map) {
        try {
            return String.format("%s=%s", "data", Base64.encodeToString(new JSONObject().put(C13832nb.f102275Q, C13832nb.f102276R).put("data", new JSONObject(map)).toString().getBytes(), 2));
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return "";
        }
    }
}
