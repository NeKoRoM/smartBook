package com.json.mediationsdk.logger;

import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13582i9;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.logger.c */
/* JADX INFO: loaded from: classes11.dex */
class C13778c {

    /* JADX INFO: renamed from: a */
    private IronSourceLogger.IronSourceTag f101778a;

    /* JADX INFO: renamed from: b */
    private String f101779b;

    /* JADX INFO: renamed from: c */
    private String f101780c;

    /* JADX INFO: renamed from: d */
    private int f101781d;

    public C13778c(IronSourceLogger.IronSourceTag ironSourceTag, String str, String str2, int i3) {
        this.f101778a = ironSourceTag;
        this.f101779b = str;
        this.f101780c = str2;
        this.f101781d = i3;
    }

    /* JADX INFO: renamed from: a */
    public int m96495a() {
        return this.f101781d;
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m96496b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", this.f101779b);
            jSONObject.put("tag", this.f101778a);
            jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, this.f101781d);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, this.f101780c);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject;
    }
}
