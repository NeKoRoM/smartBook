package com.json.sdk.controller;

import android.webkit.JavascriptInterface;
import com.json.C13582i9;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.Logger;
import com.json.sdk.utils.SDKUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.g */
/* JADX INFO: loaded from: classes12.dex */
final class C14042g {

    /* JADX INFO: renamed from: c */
    private static final String f103181c = "com.ironsource.sdk.controller.g";

    /* JADX INFO: renamed from: d */
    private static final String f103182d = "functionName";

    /* JADX INFO: renamed from: e */
    private static final String f103183e = "params";

    /* JADX INFO: renamed from: f */
    private static final String f103184f = "hash";

    /* JADX INFO: renamed from: a */
    private final C14032b f103185a;

    /* JADX INFO: renamed from: b */
    private final C14054s f103186b;

    C14042g(C14032b c14032b, C14054s c14054s) {
        this.f103185a = c14032b;
        this.f103186b = c14054s;
    }

    /* JADX INFO: renamed from: a */
    private String m97986a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("functionName", SDKUtils.encodeString(str));
            jSONObject.put("params", SDKUtils.encodeString(str2));
            jSONObject.put(f103184f, SDKUtils.encodeString(str3));
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m97987a(Exception exc) {
        IronLog.INTERNAL.error(exc.toString());
        Logger.m98226i(f103181c, "messageHandler failed with exception " + exc.getMessage());
    }

    /* JADX INFO: renamed from: a */
    private void m97988a(String str, String str2) throws Exception {
        this.f103185a.m97888a(str, str2);
    }

    /* JADX INFO: renamed from: b */
    private void m97989b(String str, String str2, String str3) {
        this.f103185a.m97887a(m97986a(str, str2, str3));
    }

    @JavascriptInterface
    public void messageHandler(String str, String str2, String str3) {
        try {
            Logger.m98226i(f103181c, "messageHandler(" + str + " " + str3 + ")");
            if (this.f103186b.m98026a(str, str2, str3)) {
                m97988a(str, str2);
            } else {
                m97989b(str, str2, str3);
            }
        } catch (Exception e3) {
            m97987a(e3);
        }
    }
}
