package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.C5043b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.ym */
/* JADX INFO: loaded from: classes13.dex */
public class C5322ym extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final JSONObject f60702h;

    /* JADX INFO: renamed from: i */
    private final AppLovinNativeAdLoadListener f60703i;

    public C5322ym(JSONObject jSONObject, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C5018j c5018j) {
        super("TaskProcessNativeAdResponse", c5018j);
        this.f60702h = jSONObject;
        this.f60703i = appLovinNativeAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray = JsonUtils.getJSONArray(this.f60702h, AbstractC16378b.JSON_KEY_ADS, new JSONArray());
        if (jSONArray.length() > 0) {
            if (C5030n.m52216a()) {
                this.f60698c.m52227a(this.f60697b, "Processing ad...");
            }
            this.f60696a.m52066i0().m52697a(new C5043b(JsonUtils.getJSONObject(jSONArray, 0, new JSONObject()), this.f60702h, this.f60703i, this.f60696a));
            return;
        }
        if (C5030n.m52216a()) {
            this.f60698c.m52234k(this.f60697b, "No ads were returned from the server");
        }
        AbstractC5325yp.m54228a("native_native", MaxAdFormat.NATIVE, this.f60702h, this.f60696a);
        this.f60703i.onNativeAdLoadFailed(AppLovinError.NO_FILL);
    }
}
