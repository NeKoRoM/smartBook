package io.appmetrica.analytics.impl;

import android.util.Base64;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24589y0 {
    /* JADX INFO: renamed from: a */
    public static C24563x0 m145969a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(str, 0), Charsets.UTF_8));
            return new C24563x0(jSONObject.getString("apiKey"), jSONObject.getString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME), CounterConfigurationReporterType.INSTANCE.fromStringValue(jSONObject.getString("reporterType")), jSONObject.getInt("processID"), jSONObject.getString("processSessionID"), JsonUtils.optStringOrNull(jSONObject, "errorEnvironment"));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m145970a(C24563x0 c24563x0) {
        try {
            return Base64.encodeToString(new JSONObject().put("apiKey", c24563x0.f165926a).put(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, c24563x0.f165927b).put("reporterType", c24563x0.f165928c.getStringValue()).put("processID", c24563x0.f165929d).put("processSessionID", c24563x0.f165930e).put("errorEnvironment", c24563x0.f165931f).toString().getBytes(Charsets.UTF_8), 0);
        } catch (Throwable unused) {
            return "";
        }
    }
}
