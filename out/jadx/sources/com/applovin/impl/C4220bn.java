package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.bn */
/* JADX INFO: loaded from: classes9.dex */
public class C4220bn extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final JSONObject f53441h;

    /* JADX INFO: renamed from: i */
    private final JSONObject f53442i;

    /* JADX INFO: renamed from: j */
    private final AppLovinAdLoadListener f53443j;

    public C4220bn(JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        super("TaskRenderAppLovinAd", c5018j);
        this.f53441h = jSONObject;
        this.f53442i = jSONObject2;
        this.f53443j = appLovinAdLoadListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Rendering ad...");
        }
        C4961a c4961a = new C4961a(this.f53441h, this.f53442i, this.f60696a);
        boolean zBooleanValue = JsonUtils.getBoolean(this.f53441h, "gs_load_immediately", Boolean.FALSE).booleanValue();
        boolean zBooleanValue2 = JsonUtils.getBoolean(this.f53441h, "vs_load_immediately", Boolean.TRUE).booleanValue();
        C4255cm c4255cm = new C4255cm(c4961a, this.f60696a, this.f53443j);
        c4255cm.m46978c(zBooleanValue2);
        c4255cm.m46977b(zBooleanValue);
        this.f60696a.m52066i0().m52699a((AbstractRunnableC5321yl) c4255cm, C5137tm.b.CACHING);
    }
}
